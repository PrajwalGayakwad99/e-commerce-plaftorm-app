package com.example.labsheet10.ui.screens.detail

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.labsheet10.ui.theme.AppColors
import com.example.labsheet10.ui.theme.AppTypography
import com.example.labsheet10.viewmodel.DetailViewModel

@Composable
fun ProductDetailScreen(
    productId: Int,
    onBackClick: () -> Unit,
    onCartClick: () -> Unit,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val product by viewModel.product.collectAsState()
    val selectedSize by viewModel.selectedSize.collectAsState()
    val quantity by viewModel.quantity.collectAsState()

    LaunchedEffect(productId) {
        viewModel.loadProduct(productId)
    }

    product?.let { item ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.Background)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // Top Section - Image
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                ) {
                    AsyncImage(
                        model = item.imageUrl,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    // Back Button
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .padding(24.dp)
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color.Black.copy(0.4f))
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                }

                // Bottom Content
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(y = (-32).dp)
                        .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                        .background(AppColors.Background)
                        .padding(24.dp)
                ) {
                    Text(item.brand.uppercase(), style = AppTypography.Caption, color = AppColors.Accent, fontWeight = FontWeight.Bold)
                    Text(item.name, style = AppTypography.Display.copy(fontSize = 28.sp))
                    
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(20.dp))
                        Text("  ${item.rating} (${item.reviewCount} Reviews)", style = AppTypography.Body, color = AppColors.TextSecondary)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text("$${item.price}", style = AppTypography.Heading.copy(fontSize = 32.sp, color = AppColors.Accent))
                            if (item.oldPrice != null) {
                                Spacer(modifier = Modifier.width(12.dp))
                                Text("$${item.oldPrice}", style = AppTypography.Title.copy(textDecoration = TextDecoration.LineThrough, color = AppColors.TextSecondary))
                            }
                        }
                        
                        // Quantity Selector
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(AppColors.Surface)
                                .padding(4.dp)
                        ) {
                            IconButton(onClick = { viewModel.updateQuantity(-1) }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Default.Remove, contentDescription = null, tint = Color.White)
                            }
                            Text(quantity.toString(), style = AppTypography.Title, modifier = Modifier.padding(horizontal = 12.dp))
                            IconButton(onClick = { viewModel.updateQuantity(1) }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Default.Add, contentDescription = null, tint = Color.White)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text("Select Size", style = AppTypography.Title)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        listOf("S", "M", "L", "XL").forEach { size ->
                            val isSelected = selectedSize == size
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) AppColors.Accent else AppColors.Surface)
                                    .border(1.dp, if (isSelected) Color.Transparent else AppColors.CardBorder, RoundedCornerShape(12.dp))
                                    .clickable { viewModel.onSizeSelect(size) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(size, style = AppTypography.Body, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text("Description", style = AppTypography.Title)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(item.description, style = AppTypography.Body, color = AppColors.TextSecondary, lineHeight = 20.sp)

                    Spacer(modifier = Modifier.height(100.dp))
                }
            }

            // Bottom Actions
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(AppColors.Background.copy(0.9f))
                    .padding(24.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(
                        onClick = { 
                            viewModel.addToCart()
                            onCartClick()
                        },
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AppColors.Surface)
                    ) {
                        Text("Add to Cart", style = AppTypography.Title)
                    }
                    
                    Button(
                        onClick = { },
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize().background(brush = AppColors.PrimaryGradient, shape = RoundedCornerShape(24.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Buy Now", style = AppTypography.Title, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
