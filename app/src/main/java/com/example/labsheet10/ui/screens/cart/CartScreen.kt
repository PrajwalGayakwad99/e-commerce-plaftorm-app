package com.example.labsheet10.ui.screens.cart

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.labsheet10.data.model.CartItem
import com.example.labsheet10.ui.components.GlassCard
import com.example.labsheet10.ui.components.GradientButton
import com.example.labsheet10.ui.theme.AppColors
import com.example.labsheet10.ui.theme.AppTypography
import com.example.labsheet10.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onBackClick: () -> Unit,
    onCheckoutClick: () -> Unit,
    viewModel: CartViewModel = hiltViewModel()
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val total by viewModel.total.collectAsState()

    Scaffold(
        containerColor = AppColors.Background,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(AppColors.Surface)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text("My Cart", style = AppTypography.Heading)
                Spacer(modifier = Modifier.weight(1f))
                if (cartItems.isNotEmpty()) {
                    Text("${cartItems.sumOf { it.quantity }} items", style = AppTypography.Caption)
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            if (cartItems.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Your cart is empty", style = AppTypography.Title, color = AppColors.TextSecondary)
                    Spacer(modifier = Modifier.height(16.dp))
                    GradientButton(text = "Go Shopping", onClick = onBackClick, modifier = Modifier.padding(horizontal = 48.dp))
                }
            } else {
                Column {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(cartItems, key = { it.id }) { item ->
                            CartItemRow(
                                item = item,
                                onUpdateQuantity = { delta -> viewModel.updateQuantity(item, delta) },
                                onRemove = { viewModel.removeFromCart(item) }
                            )
                        }
                    }

                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Subtotal", style = AppTypography.Body, color = AppColors.TextSecondary)
                            Text("$${String.format("%.2f", total)}", style = AppTypography.Body)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Shipping", style = AppTypography.Body, color = AppColors.TextSecondary)
                            Text("FREE", style = AppTypography.Body, color = AppColors.Success)
                        }
                        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = AppColors.CardBorder)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total", style = AppTypography.Title)
                            val animatedTotal by animateFloatAsState(total.toFloat(), label = "totalAnimation")
                            Text("$${String.format("%.2f", animatedTotal)}", style = AppTypography.Heading, color = AppColors.Accent)
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        GradientButton(text = "Checkout", modifier = Modifier.fillMaxWidth(), onClick = onCheckoutClick)
                    }
                }
            }
        }
    }
}

@Composable
fun CartItemRow(
    item: CartItem,
    onUpdateQuantity: (Int) -> Unit,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(AppColors.Surface)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = item.imageUrl,
            contentDescription = null,
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(item.name, style = AppTypography.Body, fontWeight = FontWeight.Bold, maxLines = 1)
            Text("Size: ${item.size}", style = AppTypography.Caption)
            Spacer(modifier = Modifier.height(8.dp))
            Text("$${item.price}", style = AppTypography.Title, color = AppColors.Accent)
        }

        Column(horizontalAlignment = Alignment.End) {
            IconButton(onClick = onRemove, modifier = Modifier.size(24.dp)) {
                Icon(Icons.Default.DeleteOutline, contentDescription = null, tint = AppColors.Error, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.Background)
                    .padding(2.dp)
            ) {
                IconButton(onClick = { onUpdateQuantity(-1) }, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.Remove, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
                Text(item.quantity.toString(), style = AppTypography.Body, modifier = Modifier.padding(horizontal = 8.dp))
                IconButton(onClick = { onUpdateQuantity(1) }, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}
