package com.tanveer.shoppingapp.userProfileui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.tanveer.shoppingapp.R
import com.tanveer.shoppingapp.productListingUi.ProductCard
import com.tanveer.shoppingapp.ui.theme.Product
import kotlinx.coroutines.delay


@Composable
fun ProductList(
    products: List<Product>,
    onAddToCart: (String, Int) -> Unit
) {
    LazyColumn {
//        items(products) { product ->
//            ProductCard(
//                productName = product.name,
//                price = product.price,
//                rating = product.rating,
//                imageId = product.image,
//                onAddToCart = onAddToCart
//            )
//        }
        itemsIndexed(products){index,product->
        var isVisible by remember { mutableStateOf(false) }
            LaunchedEffect(Unit){
                delay(index*100L)
                isVisible  = true
            }
            AnimatedVisibility(visible = isVisible,
            enter = fadeIn()+ slideInVertically { (it/4) },
            exit = fadeOut()){
                ProductCard(productName = product.name, price = product.price, rating = product.rating, imageId = product.image, onAddToCart = onAddToCart)
            }



        }
    }
}

