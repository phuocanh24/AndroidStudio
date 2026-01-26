package com.example.myapp2

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        val txtProduct = findViewById<TextView>(R.id.txtProduct)

        val product = intent.getSerializableExtra("product") as Product
        txtProduct.text = "${product.name} - ${product.number}"
    }
}
