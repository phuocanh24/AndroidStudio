package com.example.myapplication

import java.io.Serializable

data class Product(
    var name: String,
    var number: String
) : Serializable