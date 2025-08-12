package com.tanveer.shoppingapp.ui.theme

data class Product( val name: String,
                    val price: String,
                    val rating: String,
                    val image: Int,
                    var isFavorite: Boolean = false
)
