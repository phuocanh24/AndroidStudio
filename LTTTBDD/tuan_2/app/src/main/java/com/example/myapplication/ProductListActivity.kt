package com.example.myapplication

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        val txtResult = findViewById<TextView>(R.id.txtResult)

        val product = intent.getSerializableExtra("product") as Product

        txtResult.text = "Name: ${product.name}\nNumber: ${product.number}"
    }
}