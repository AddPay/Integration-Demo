package com.addpayafrica.productapp

data class ProductResponse(
    val data: List<Product>,
    val total: Int,
    val page: Int,
    val limit: Int
)