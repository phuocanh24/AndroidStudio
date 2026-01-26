package com.example.myapp2

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ProductListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        val product = intent.getSerializableExtra("product") as Product
        val listView = findViewById<ListView>(R.id.listView)

        val data = listOf(product.name, product.number)
        listView.adapter =
            ArrayAdapter(this, android.R.layout.simple_list_item_1, data)
    }
}
