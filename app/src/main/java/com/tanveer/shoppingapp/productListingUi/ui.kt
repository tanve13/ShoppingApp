package com.tanveer.shoppingapp.productListingUi

import android.util.Log
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tanveer.shoppingapp.R
import com.tanveer.shoppingapp.ui.theme.Product

@Composable
fun ProductCard(
    productName: String,
    price: String,
    rating: String,
    imageId: Int,
    onAddToCart: (String, Int) -> Unit
) {
    var quantity by remember { mutableStateOf(0) }
    var isFavorite by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // ROW: Heart Icon at Top Right
            Row(modifier = Modifier.fillMaxWidth()) {
                Spacer(modifier = Modifier.weight(1f)) // Push the icon to the end
                val iconSize by animateDpAsState(targetValue = if (isFavorite) 28.dp else 24.dp,
                animationSpec = tween(durationMillis = 300),label = "heartSize"
                )


                IconButton(onClick = { isFavorite = !isFavorite }) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Color.Red else Color.Gray,
                    modifier = Modifier.size(iconSize)
                    )
                }
            }


            //Product Details
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = imageId),
                    contentDescription = productName,
                    modifier = Modifier
                        .size(90.dp)
                        .padding(end = 16.dp)
                )

                Column(modifier = Modifier.weight(1f)) {
                    Text(text = productName, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(text = price, color = Color(0xFF388E3C), fontWeight = FontWeight.SemiBold)
                    Text(text = rating, fontSize = 12.sp, color = Color.Gray)

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Button(
                            onClick = { if (quantity > 0) quantity-- },
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier.size(32.dp)
                        ) {
                            Text("-", fontWeight = FontWeight.Bold)
                        }

                        Text(
                            text = quantity.toString(),
                            modifier = Modifier.padding(horizontal = 12.dp),
                            fontSize = 16.sp
                        )

                        Button(
                            onClick = { quantity++ },
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier.size(32.dp)
                        ) {
                            Text("+", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    onAddToCart(productName, quantity)
                    Log.d("AddToCart", "Added: $productName, Quantity: $quantity")
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Add to Cart")
            }
        }
    }
}
fun getSampleProducts(): List<Product> = listOf(
    Product("Nike Air Max", "₹6,999", "⭐ 4.5 (120 Reviews)", R.drawable.shoe1),
    Product("Adidas Runner", "₹5,499", "⭐ 4.2 (90 Reviews)", R.drawable.shoe2),
    Product("Puma Classic", "₹4,799", "⭐ 4.3 (110 Reviews)", R.drawable.shoe3),
    Product("Reebok Zoom", "₹6,199", "⭐ 4.6 (150 Reviews)", R.drawable.shoe4)
)