package com.example.labsheet10.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.labsheet10.ui.components.AnimatedTextField
import com.example.labsheet10.ui.components.GlassCard
import com.example.labsheet10.ui.components.GradientButton
import com.example.labsheet10.ui.theme.AppColors
import com.example.labsheet10.ui.theme.AppTypography
import com.example.labsheet10.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    onNavigateToSignup: () -> Unit,
    onLoginSuccess: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val email by viewModel.loginEmail.collectAsState()
    val password by viewModel.loginPassword.collectAsState()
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
                .offset(x = (-100).dp, y = (-200).dp)
                .background(AppColors.Accent.copy(alpha = 0.15f), CircleShape)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GlassCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(brush = AppColors.PrimaryGradient)
                        .align(Alignment.CenterHorizontally),
                    contentAlignment = Alignment.Center
                ) {
                    Text("E", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Welcome Back",
                    style = AppTypography.Heading,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(32.dp))

                AnimatedTextField(
                    value = email,
                    onValueChange = { viewModel.onLoginEmailChange(it) },
                    label = "Email Address",
                    trailingIcon = {
                        Icon(Icons.Default.Email, contentDescription = null, tint = AppColors.TextSecondary)
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                AnimatedTextField(
                    value = password,
                    onValueChange = { viewModel.onLoginPasswordChange(it) },
                    label = "Password",
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = null,
                                tint = AppColors.TextSecondary
                            )
                        }
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Forgot Password?",
                    style = AppTypography.Caption,
                    color = AppColors.Accent,
                    modifier = Modifier.align(Alignment.End).clickable { }
                )

                Spacer(modifier = Modifier.height(32.dp))

                GradientButton(
                    text = "LOGIN",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        if (email.isNotEmpty() && password.isNotEmpty()) {
                            onLoginSuccess()
                        }
                    }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.weight(1f).height(1.dp).background(AppColors.CardBorder))
                    Text("  OR  ", style = AppTypography.Caption)
                    Box(Modifier.weight(1f).height(1.dp).background(AppColors.CardBorder))
                }

                Spacer(modifier = Modifier.height(24.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, AppColors.CardBorder, RoundedCornerShape(24.dp))
                        .padding(vertical = 12.dp)
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Text("Sign in with Google", style = AppTypography.Body, fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row {
                Text("Don't have an account? ", style = AppTypography.Body, color = AppColors.TextSecondary)
                Text(
                    "Sign Up",
                    style = AppTypography.Body,
                    color = AppColors.Accent,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToSignup() }
                )
            }
        }
    }
}
