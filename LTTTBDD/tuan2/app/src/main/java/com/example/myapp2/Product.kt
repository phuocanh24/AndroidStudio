package com.example.myapp2

import java.io.Serializable

data class Product(
    val name: String,
    val number: String
) : Serializable
