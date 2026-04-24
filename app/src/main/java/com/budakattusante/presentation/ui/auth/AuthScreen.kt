package com.budakattusante.presentation.ui.auth

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.budakattusante.presentation.ui.theme.*
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.text.KeyboardActions

@Composable
fun AuthScreen(
onAuthSuccess: () -> Unit,
viewModel: AuthViewModel
){
    val uiState by viewModel.uiState.collectAsState()

    // Navigate when logged in
    LaunchedEffect(uiState.isLoggedIn) {
        if (uiState.isLoggedIn) onAuthSuccess()
    }

    var isLoginMode by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(ForestGreenDark, ForestGreen, ForestGreenLight))
            )
    ) {
        // Decorative background text
        Text(
            "🌿", fontSize = 200.sp,
            modifier = Modifier.align(Alignment.TopEnd).offset(x = 40.dp, y = (-20).dp),
            color = Color.White.copy(alpha = 0.07f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(48.dp))

            // App branding
            Text("🌿", fontSize = 56.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                "ಬುಡಕಟ್ಟು-ಸಂತೆ",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Budakattu Sante",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White.copy(alpha = 0.8f)
            )
            Text(
                "Forest-to-Home Marketplace",
                style = MaterialTheme.typography.bodyMedium,
                color = MossGreen
            )

            Spacer(Modifier.height(36.dp))

            // Auth Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = ParchmentBg),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {

                    // Login / Signup toggle
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(4.dp)
                    ) {
                        TabButton(
                            text = "Login",
                            selected = isLoginMode,
                            onClick = { isLoginMode = true },
                            modifier = Modifier.weight(1f)
                        )
                        TabButton(
                            text = "Sign Up",
                            selected = isLoginMode.not(),
                            onClick = { isLoginMode = false },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(Modifier.height(24.dp))

                    AnimatedContent(
                        targetState = isLoginMode,
                        transitionSpec = {
                            fadeIn() togetherWith fadeOut()
                        },
                        label = "auth_form"
                    ) { loginMode ->
                        if (loginMode) {
                            LoginForm(
                                isLoading = uiState.isLoading,
                                onLogin = { email, password ->
                                    viewModel.login(email, password)
                                }
                            )
                        } else {
                            SignupForm(
                                isLoading = uiState.isLoading,
                                onSignup = { name, email, password, role, coop ->
                                    viewModel.signup(name, email, password, role, coop)
                                }
                            )
                        }
                    }

                    // Error message
                    uiState.error?.let { error ->
                        Spacer(Modifier.height(12.dp))
                        Surface(
                            color = TerracottaRed.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.ErrorOutline,
                                    contentDescription = null,
                                    tint = TerracottaRed,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    error,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TerracottaRed
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "Empowering tribal artisans of the Western Ghats",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(32.dp))
        }
    }
}

// ── Login Form ────────────────────────────────────────────────────────────
@Composable
private fun LoginForm(
    isLoading: Boolean,
    onLogin: (String, String) -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            "Welcome Back 👋",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = ForestGreenDark
        )
        Text(
            "Login to your account",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(4.dp))

        AuthTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email Address",
            icon = Icons.Default.Email,
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next
        )

        AuthTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            icon = Icons.Default.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true,
            passwordVisible = passwordVisible,
            onTogglePassword = { passwordVisible = passwordVisible.not() },
            imeAction = ImeAction.Done,
            onDone = { if (email.isNotBlank() && password.isNotBlank()) onLogin(email.trim(), password) }
        )

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = { onLogin(email.trim(), password) },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            enabled = email.isNotBlank() && password.isNotBlank() && isLoading.not(),
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
            shape = RoundedCornerShape(14.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
            } else {
                Icon(Icons.Default.Login, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Login", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

// ── Signup Form ───────────────────────────────────────────────────────────
@Composable
private fun SignupForm(
    isLoading: Boolean,
    onSignup: (String, String, String, UserRole, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var selectedRole by remember { mutableStateOf(UserRole.BUYER) }
    var cooperative by remember { mutableStateOf("") }

    val passwordsMatch = password == confirmPassword || confirmPassword.isEmpty()

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            "Create Account 🌱",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = ForestGreenDark
        )
        Text(
            "Join the tribal marketplace",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(4.dp))

        // Role selector
        Text(
            "I am a...",
            style = MaterialTheme.typography.labelLarge,
            color = ForestGreenDark
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            RoleCard(
                emoji = "🛒",
                title = "Buyer",
                subtitle = "I want to buy forest products",
                selected = selectedRole == UserRole.BUYER,
                onClick = { selectedRole = UserRole.BUYER },
                modifier = Modifier.weight(1f)
            )
            RoleCard(
                emoji = "🌿",
                title = "Leader",
                subtitle = "I manage a tribal cooperative",
                selected = selectedRole == UserRole.LEADER,
                onClick = { selectedRole = UserRole.LEADER },
                modifier = Modifier.weight(1f)
            )
        }

        AuthTextField(
            value = name,
            onValueChange = { name = it },
            label = "Full Name",
            icon = Icons.Default.Person
        )

        AuthTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email Address",
            icon = Icons.Default.Email,
            keyboardType = KeyboardType.Email
        )

        AuthTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password (min 6 characters)",
            icon = Icons.Default.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true,
            passwordVisible = passwordVisible,
            onTogglePassword = { passwordVisible = passwordVisible.not() }
        )

        AuthTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = "Confirm Password",
            icon = Icons.Default.LockOpen,
            keyboardType = KeyboardType.Password,
            isPassword = true,
            passwordVisible = passwordVisible,
            onTogglePassword = { passwordVisible = passwordVisible.not() },
            isError = confirmPassword.isNotEmpty() && passwordsMatch.not(),
            errorText = "Passwords do not match"
        )

        // Cooperative name — only for Leaders
        AnimatedVisibility(visible = selectedRole == UserRole.LEADER) {
            AuthTextField(
                value = cooperative,
                onValueChange = { cooperative = it },
                label = "Cooperative Name",
                icon = Icons.Default.Groups
            )
        }

        Spacer(Modifier.height(8.dp))

        val isValid = name.isNotBlank() && email.isNotBlank()
                && password.length >= 6 && passwordsMatch
                && confirmPassword.isNotBlank()
                && (selectedRole == UserRole.BUYER || cooperative.isNotBlank())

        Button(
            onClick = { onSignup(name.trim(), email.trim(), password, selectedRole, cooperative.trim()) },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            enabled = isValid && isLoading.not(),
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
            shape = RoundedCornerShape(14.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
            } else {
                Icon(Icons.Default.HowToReg, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Create Account", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

// ── Reusable components ───────────────────────────────────────────────────
@Composable
private fun TabButton(text: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) ForestGreen else Color.Transparent,
            contentColor   = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = if (selected) 2.dp else 0.dp)
    ) {
        Text(text, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun RoleCard(
    emoji: String,
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) ForestGreen.copy(alpha = 0.1f)
                             else MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) ForestGreen else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(emoji, fontSize = 28.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = if (selected) ForestGreen else MaterialTheme.colorScheme.onSurface
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}


@Composable
private fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePassword: () -> Unit = {},
    isError: Boolean = false,
    errorText: String = "",
    imeAction: ImeAction = ImeAction.Next,
    onDone: () -> Unit = {}
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(icon, contentDescription = null) },
        trailingIcon = {
            if (isPassword) {
                IconButton(onClick = onTogglePassword) {
                    Icon(
                        if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = if (passwordVisible) "Hide" else "Show"
                    )
                }
            }
        },
        visualTransformation = if (isPassword && passwordVisible.not()) PasswordVisualTransformation()
                               else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
        keyboardActions = KeyboardActions(onDone = { onDone() }, onNext = {}),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        singleLine = true,
        isError = isError,
        supportingText = if (isError) { { Text(errorText, color = TerracottaRed) } } else null,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = ForestGreen,
            focusedLabelColor  = ForestGreen,
            focusedLeadingIconColor = ForestGreen,
            errorBorderColor = TerracottaRed
        )
    )
}
