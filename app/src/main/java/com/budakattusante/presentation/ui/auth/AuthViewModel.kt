package com.budakattusante.presentation.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull
import javax.inject.Inject

enum class UserRole { BUYER, LEADER }

data class AuthUiState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val userRole: UserRole? = null,
    val userName: String = "",
    val error: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()

    init {
        val currentUser = auth.currentUser
        if (currentUser != null) {
            _uiState.update {
                it.copy(isLoggedIn = true, userRole = UserRole.BUYER)
            }
            fetchUserRole(currentUser.uid)
        }
    }

    fun login(email: String, password: String) = viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true, error = null) }
        try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val uid = result.user?.uid ?: throw Exception("Login failed")
            _uiState.update {
                it.copy(isLoading = false, isLoggedIn = true, userRole = UserRole.BUYER)
            }
            fetchUserRole(uid)
        } catch (e: Exception) {
            _uiState.update { it.copy(isLoading = false, error = friendlyError(e.message)) }
        }
    }

    fun signup(
        name: String,
        email: String,
        password: String,
        role: UserRole,
        cooperative: String = ""
    ) = viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true, error = null) }
        try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val uid = result.user?.uid ?: throw Exception("Signup failed")

            // Navigate immediately with selected role
            _uiState.update {
                it.copy(isLoading = false, isLoggedIn = true, userRole = role, userName = name)
            }

            // Save to Firestore in background
            viewModelScope.launch {
                try {
                    val userDoc = mapOf(
                        "uid"         to uid,
                        "name"        to name,
                        "email"       to email,
                        "role"        to role.name,
                        "cooperative" to cooperative,
                        "createdAt"   to System.currentTimeMillis()
                    )
                    firestore.collection("users").document(uid).set(userDoc).await()
                } catch (e: Exception) {
                    android.util.Log.e("AUTH", "Firestore save failed: ${e.message}")
                }
            }
        } catch (e: Exception) {
            _uiState.update { it.copy(isLoading = false, error = friendlyError(e.message)) }
        }
    }

    fun logout() {
        auth.signOut()
        _uiState.update { AuthUiState() }
    }

    fun clearError() { _uiState.update { it.copy(error = null) } }

    private fun fetchUserRole(uid: String) = viewModelScope.launch {
        val result = withTimeoutOrNull(5000) {
            try {
                firestore.collection("users").document(uid).get().await()
            } catch (e: Exception) { null }
        }
        result?.let { doc ->
            val role = when (doc.getString("role")) {
                "LEADER" -> UserRole.LEADER
                else -> UserRole.BUYER
            }
            val name = doc.getString("name") ?: ""
            _uiState.update { it.copy(userRole = role, userName = name) }
        }
    }

    private fun friendlyError(msg: String?): String = when {
        msg == null -> "Something went wrong"
        "no user record" in msg.lowercase() -> "No account found with this email"
        "password is invalid" in msg.lowercase() -> "Incorrect password"
        "email address is already" in msg.lowercase() -> "Email already registered. Please login."
        "badly formatted" in msg.lowercase() -> "Please enter a valid email address"
        "at least 6 characters" in msg.lowercase() -> "Password must be at least 6 characters"
        "network" in msg.lowercase() -> "No internet connection. Check your network."
        else -> msg
    }
}