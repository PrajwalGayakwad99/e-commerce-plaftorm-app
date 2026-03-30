package com.example.labsheet10.ui.screens.checkout

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.labsheet10.ui.components.AnimatedTextField
import com.example.labsheet10.ui.components.GlassCard
import com.example.labsheet10.ui.components.GradientButton
import com.example.labsheet10.ui.theme.AppColors
import com.example.labsheet10.ui.theme.AppTypography
import kotlinx.coroutines.delay

@Composable
fun CheckoutScreen(onBackToHome: () -> Unit) {
    var currentStep by remember { mutableIntStateOf(1) }

    Scaffold(
        containerColor = AppColors.Background,
        topBar = {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Checkout", style = AppTypography.Heading)
                Spacer(modifier = Modifier.height(24.dp))
                CheckoutStepper(currentStep)
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            AnimatedContent(
                targetState = currentStep,
                transitionSpec = {
                    if (targetState > initialState) {
                        (slideInHorizontally { it } + fadeIn()).togetherWith(slideOutHorizontally { -it } + fadeOut())
                    } else {
                        (slideInHorizontally { -it } + fadeIn()).togetherWith(slideOutHorizontally { it } + fadeOut())
                    }
                },
                label = "stepTransition"
            ) { step ->
                when (step) {
                    1 -> AddressStep(onNext = { currentStep = 2 })
                    2 -> PaymentStep(onNext = { currentStep = 3 })
                    3 -> SuccessStep(onFinish = onBackToHome)
                }
            }
        }
    }
}

@Composable
fun CheckoutStepper(currentStep: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        StepIndicator(1, "Address", currentStep)
        HorizontalDivider(modifier = Modifier.weight(1f).padding(horizontal = 8.dp), color = AppColors.CardBorder)
        StepIndicator(2, "Payment", currentStep)
        HorizontalDivider(modifier = Modifier.weight(1f).padding(horizontal = 8.dp), color = AppColors.CardBorder)
        StepIndicator(3, "Confirm", currentStep)
    }
}

@Composable
fun StepIndicator(step: Int, label: String, currentStep: Int) {
    val isActive = currentStep >= step
    val color = if (isActive) AppColors.Accent else AppColors.TextSecondary
    
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(if (isActive) AppColors.Accent else AppColors.Surface)
                .border(1.dp, if (isActive) Color.Transparent else AppColors.CardBorder, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            if (currentStep > step) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            } else {
                Text(step.toString(), color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, style = AppTypography.Caption, color = color)
    }
}

@Composable
fun AddressStep(onNext: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Text("Shipping Address", style = AppTypography.Title)
            Spacer(modifier = Modifier.height(16.dp))
            AnimatedTextField(value = "", onValueChange = {}, label = "Full Name")
            Spacer(modifier = Modifier.height(12.dp))
            AnimatedTextField(value = "", onValueChange = {}, label = "Phone Number")
            Spacer(modifier = Modifier.height(12.dp))
            AnimatedTextField(value = "", onValueChange = {}, label = "Address Lane")
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AnimatedTextField(value = "", onValueChange = {}, label = "City", modifier = Modifier.weight(1f))
                AnimatedTextField(value = "", onValueChange = {}, label = "PIN", modifier = Modifier.weight(1f))
            }
        }
        
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppColors.Surface)
        ) {
            Icon(Icons.Default.LocationOn, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Use Current Location", style = AppTypography.Body)
        }

        Spacer(modifier = Modifier.weight(1f))
        GradientButton(text = "Next: Payment", modifier = Modifier.fillMaxWidth(), onClick = onNext)
    }
}

@Composable
fun PaymentStep(onNext: () -> Unit) {
    var selectedMethod by remember { mutableStateOf("Card") }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Select Payment Method", style = AppTypography.Title)
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            PaymentMethodCard(
                icon = Icons.Default.CreditCard,
                label = "Card",
                isSelected = selectedMethod == "Card",
                onClick = { selectedMethod = "Card" },
                modifier = Modifier.weight(1f)
            )
            PaymentMethodCard(
                icon = Icons.Default.Payments,
                label = "UPI",
                isSelected = selectedMethod == "UPI",
                onClick = { selectedMethod = "UPI" },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (selectedMethod == "Card") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(AppColors.PrimaryGradient)
                    .padding(24.dp)
            ) {
                Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                    Icon(Icons.Default.CreditCard, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
                    Text("**** **** **** 1234", style = AppTypography.Heading, fontSize = 24.sp, letterSpacing = 2.sp)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("CARD HOLDER", style = AppTypography.Caption, color = Color.White.copy(0.7f))
                            Text("JOHN DOE", style = AppTypography.Body, fontWeight = FontWeight.Bold)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("EXPIRES", style = AppTypography.Caption, color = Color.White.copy(0.7f))
                            Text("12/28", style = AppTypography.Body, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            AnimatedTextField(value = "", onValueChange = {}, label = "Card Number")
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AnimatedTextField(value = "", onValueChange = {}, label = "Expiry", modifier = Modifier.weight(1f))
                AnimatedTextField(value = "", onValueChange = {}, label = "CVV", modifier = Modifier.weight(1f))
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        GradientButton(text = "Place Order", modifier = Modifier.fillMaxWidth(), onClick = onNext)
    }
}

@Composable
fun PaymentMethodCard(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier) {
    val scale by animateFloatAsState(if (isSelected) 1.05f else 1f, label = "methodScale")
    Box(
        modifier = modifier
            .graphicsLayer { 
                scaleX = scale
                scaleY = scale 
            }
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) AppColors.Accent.copy(0.1f) else AppColors.Surface)
            .border(1.dp, if (isSelected) AppColors.Accent else AppColors.CardBorder, RoundedCornerShape(20.dp))
            .clickable { onClick() }
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = null, tint = if (isSelected) AppColors.Accent else Color.White)
            Spacer(modifier = Modifier.height(8.dp))
            Text(label, style = AppTypography.Body, color = if (isSelected) AppColors.Accent else Color.White)
        }
    }
}

@Composable
fun SuccessStep(onFinish: () -> Unit) {
    var showConfetti by remember { mutableStateOf(false) }
    val checkProgress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        checkProgress.animateTo(1f, tween(1000, easing = LinearEasing))
        showConfetti = true
        delay(3000)
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        if (showConfetti) {
            ConfettiEffect()
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Canvas(modifier = Modifier.size(100.dp)) {
                val path = Path().apply {
                    moveTo(size.width * 0.2f, size.height * 0.5f)
                    lineTo(size.width * 0.45f, size.height * 0.75f)
                    lineTo(size.width * 0.8f, size.height * 0.3f)
                }
                drawPath(
                    path = path,
                    color = AppColors.Success,
                    style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round),
                    alpha = checkProgress.value
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("Order Placed Successfully!", style = AppTypography.Heading)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Your order ID is #LUX-99821", style = AppTypography.Body, color = AppColors.TextSecondary)
            
            Spacer(modifier = Modifier.height(48.dp))
            GradientButton(text = "Continue Shopping", onClick = onFinish, modifier = Modifier.padding(horizontal = 48.dp))
        }
    }
}

@Composable
fun ConfettiEffect() {
    val particles = remember { List(30) { ConfettiParticle() } }

    Canvas(modifier = Modifier.fillMaxSize()) {
        particles.forEach { particle ->
            drawRect(
                color = particle.color,
                topLeft = androidx.compose.ui.geometry.Offset(
                    x = (particle.x * size.width),
                    y = (particle.y * size.height)
                ),
                size = androidx.compose.ui.geometry.Size(10.dp.toPx(), 10.dp.toPx())
            )
        }
    }
}

private data class ConfettiParticle(
    val x: Float = (0..100).random() / 100f,
    val y: Float = (0..100).random() / 100f,
    val color: Color = listOf(AppColors.Accent, AppColors.AccentSecondary, AppColors.Success, Color.Yellow).random()
)
