package com.example.labsheet10.ui.screens.auth

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.labsheet10.ui.components.AnimatedTextField
import com.example.labsheet10.ui.components.GlassCard
import com.example.labsheet10.ui.components.GradientButton
import com.example.labsheet10.ui.theme.AppColors
import com.example.labsheet10.ui.theme.AppTypography
import com.example.labsheet10.viewmodel.AuthViewModel

@Composable
fun SignupScreen(
    onNavigateToLogin: () -> Unit,
    onSignupSuccess: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val name by viewModel.signupName.collectAsState()
    val email by viewModel.signupEmail.collectAsState()
    val password by viewModel.signupPassword.collectAsState()
    val confirmPassword by viewModel.signupConfirmPassword.collectAsState()

    var passwordVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background),
        contentAlignment = Alignment.Center
    ) {
        // Background blurred orb
        Box(
            modifier = Modifier
                .size(300.dp)
                .offset(x = 100.dp, y = 200.dp)
                .background(AppColors.AccentSecondary.copy(alpha = 0.15f), CircleShape)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Create Account",
                        style = AppTypography.Heading,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    val fields = listOf(
                        "Full Name" to name,
                        "Email Address" to email,
                        "Password" to password,
                        "Confirm Password" to confirmPassword
                    )

                    fields.forEachIndexed { index, field ->
                        var visible by remember { mutableStateOf(false) }
                        LaunchedEffect(Unit) {
                            kotlinx.coroutines.delay(80L * index)
                            visible = true
                        }

                        AnimatedVisibility(
                            visible = visible,
                            enter = slideInVertically { it / 2 } + fadeIn()
                        ) {
                            Column {
                                AnimatedTextField(
                                    value = field.second,
                                    onValueChange = {
                                        when (index) {
                                            0 -> viewModel.onSignupNameChange(it)
                                            1 -> viewModel.onSignupEmailChange(it)
                                            2 -> viewModel.onSignupPasswordChange(it)
                                            3 -> viewModel.onSignupConfirmPasswordChange(it)
                                        }
                                    },
                                    label = field.first,
                                    visualTransformation = if ((index == 2 || index == 3) && !passwordVisible) 
                                        PasswordVisualTransformation() else VisualTransformation.None,
                                    trailingIcon = if (index >= 2) {
                                        {
                                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                                Icon(
                                                    if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                                    contentDescription = null,
                                                    tint = AppColors.TextSecondary
                                                )
                                            }
                                        }
                                    } else null
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    GradientButton(
                        text = "SIGN UP",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && password == confirmPassword) {
                                onSignupSuccess()
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                Row {
                    Text("Already have an account? ", style = AppTypography.Body, color = AppColors.TextSecondary)
                    Text(
                        "Login",
                        style = AppTypography.Body,
                        color = AppColors.Accent,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onNavigateToLogin() }
                    )
                }
            }
        }
    }
}
