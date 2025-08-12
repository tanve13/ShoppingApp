package com.tanveer.shoppingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tanveer.shoppingapp.productListingUi.getSampleProducts
import com.tanveer.shoppingapp.ui.theme.ShoppingAppTheme
import com.tanveer.shoppingapp.userProfileui.ProductList

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShoppingAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ProductScreen()

                }
            }
        }
    }
}
@Composable
fun FloatingCartIcon(
    cartItems: Map<String, Int>,
    onClick: () -> Unit
) {
    val totalCount = cartItems.values.sum()

    Box(
        modifier = Modifier
            .fillMaxSize()  // or match parent constraints
    ) {
        FloatingActionButton(
            onClick = onClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Box(contentAlignment = Alignment.TopEnd) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Cart"
                )

                if (totalCount > 0) {
                    Text(
                        text = totalCount.toString(),
                        color = Color.White,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .offset(x = 8.dp, y = (-6).dp)
                            .background(Color.Red, shape = RoundedCornerShape(8.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen() {
    val allProducts = rememberSaveable { getSampleProducts() }
    var searchQuery by remember { mutableStateOf("") }
    val cartItems = remember { mutableStateMapOf<String, Int>() }

    val filteredProducts = allProducts.filter {
        it.name.contains(searchQuery, ignoreCase = true)
    }
    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(16.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search products") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            ProductList(
                products = filteredProducts,
                onAddToCart = { name, qty ->
                    cartItems[name] = qty
                }
            )
        }

        // Floating Cart Icon aligned top-end
        FloatingCartIcon(cartItems = cartItems) {
            // Handle FAB click (e.g., navigate to cart screen)
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ShoppingAppTheme {
       ProductScreen()
    }
}