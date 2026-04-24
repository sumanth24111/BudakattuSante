package com.budakattusante.presentation.ui.profile

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.presentation.ui.auth.AuthViewModel
import com.budakattusante.presentation.ui.theme.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

data class ProfileUiState(
    val name: String = "",
    val email: String = "",
    val role: String = "",
    val cooperative: String = "",
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val successMessage: String? = null,
    val error: String? = null
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    init { loadProfile() }

    private fun loadProfile() = viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true) }
        try {
            val uid = auth.currentUser?.uid ?: return@launch
            val doc = firestore.collection("users").document(uid).get().await()
            _uiState.update {
                it.copy(
                    isLoading   = false,
                    name        = doc.getString("name") ?: "",
                    email       = doc.getString("email") ?: auth.currentUser?.email ?: "",
                    role        = doc.getString("role") ?: "BUYER",
                    cooperative = doc.getString("cooperative") ?: ""
                )
            }
        } catch (e: Exception) {
            _uiState.update { it.copy(isLoading = false, email = auth.currentUser?.email ?: "") }
        }
    }

    fun updateName(name: String) = viewModelScope.launch {
        _uiState.update { it.copy(isSaving = true, error = null) }
        try {
            val uid = auth.currentUser?.uid ?: return@launch
            firestore.collection("users").document(uid).update("name", name).await()
            _uiState.update { it.copy(isSaving = false, name = name, successMessage = "Name updated!") }
        } catch (e: Exception) {
            _uiState.update { it.copy(isSaving = false, error = "Failed to update. Check connection.") }
        }
    }

    fun clearMessages() { _uiState.update { it.copy(successMessage = null, error = null) } }
}

@Composable
fun ProfileScreen(
    onLogout: () -> Unit,
    authViewModel: AuthViewModel = hiltViewModel(),
    profileViewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by profileViewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    var editName by remember { mutableStateOf("") }
    var isEditing by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.name) { if (editName.isEmpty()) editName = uiState.name }
    LaunchedEffect(uiState.successMessage) {
        uiState.successMessage?.let { snackbarHostState.showSnackbar(it); profileViewModel.clearMessages() }
    }
    LaunchedEffect(uiState.error) {
        uiState.error?.let { snackbarHostState.showSnackbar(it); profileViewModel.clearMessages() }
    }

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())
        ) {
            // Header
            Box(
                modifier = Modifier.fillMaxWidth().height(200.dp)
                    .background(Brush.verticalGradient(listOf(ForestGreenDark, ForestGreen))),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier.size(80.dp).clip(CircleShape).background(BambooGold),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            uiState.name.firstOrNull()?.uppercase() ?: "?",
                            fontSize = 36.sp, color = Color.White, fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(uiState.name, style = MaterialTheme.typography.titleLarge, color = Color.White, fontWeight = FontWeight.Bold)
                    Text(uiState.email, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f))
                }
            }

            Spacer(Modifier.height(16.dp))

            // Role badge
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Surface(
                    color = if (uiState.role == "LEADER") BambooGold.copy(alpha = 0.15f) else ForestGreen.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, if (uiState.role == "LEADER") BambooGold else ForestGreen)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(if (uiState.role == "LEADER") "🌿" else "🛒", fontSize = 16.sp)
                        Text(
                            if (uiState.role == "LEADER") "Cooperative Leader" else "Buyer",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (uiState.role == "LEADER") BambooGold else ForestGreen,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            if (uiState.cooperative.isNotBlank()) {
                Spacer(Modifier.height(6.dp))
                Text("🏘️ ${uiState.cooperative}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(24.dp))

            // Edit name card
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Profile Info", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        IconButton(onClick = { isEditing = isEditing.not() }) {
                            Icon(if (isEditing) Icons.Default.Close else Icons.Default.Edit, contentDescription = null, tint = ForestGreen)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    if (isEditing) {
                        OutlinedTextField(
                            value = editName,
                            onValueChange = { editName = it },
                            label = { Text("Display Name") },
                            leadingIcon = { Icon(Icons.Default.Person, null) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen, focusedLabelColor = ForestGreen)
                        )
                        Spacer(Modifier.height(12.dp))
                        Button(
                            onClick = { profileViewModel.updateName(editName); isEditing = false },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = editName.isNotBlank() && uiState.isSaving.not(),
                            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.Save, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Save Changes")
                        }
                    } else {
                        ProfileInfoRow(Icons.Default.Person, "Name", uiState.name)
                        Spacer(Modifier.height(8.dp))
                        ProfileInfoRow(Icons.Default.Email, "Email", uiState.email)
                        if (uiState.cooperative.isNotBlank()) {
                            Spacer(Modifier.height(8.dp))
                            ProfileInfoRow(Icons.Default.Groups, "Cooperative", uiState.cooperative)
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Logout
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                TextButton(
                    onClick = { showLogoutDialog = true },
                    modifier = Modifier.fillMaxWidth().padding(8.dp)
                ) {
                    Icon(Icons.Default.Logout, null, tint = TerracottaRed)
                    Spacer(Modifier.width(8.dp))
                    Text("Logout", color = TerracottaRed, style = MaterialTheme.typography.titleMedium)
                }
            }

            Spacer(Modifier.height(32.dp))
        }
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            icon = { Icon(Icons.Default.Logout, null, tint = TerracottaRed) },
            title = { Text("Logout?") },
            text = { Text("Are you sure you want to logout from Budakattu Sante?") },
            confirmButton = {
                TextButton(onClick = {
                    showLogoutDialog = false
                    onLogout()
                }) {
                    Text("Logout", color = TerracottaRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = { TextButton(onClick = { showLogoutDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun ProfileInfoRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Icon(icon, null, tint = ForestGreen, modifier = Modifier.size(20.dp))
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        }
    }
}
