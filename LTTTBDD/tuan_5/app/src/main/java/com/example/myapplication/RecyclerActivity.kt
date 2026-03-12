package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecyclerActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var adapter: ProductAdapter
    lateinit var list: ArrayList<Product>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recycler)

        recyclerView = findViewById(R.id.recyclerView)

        list = ArrayList()

        list.add(Product("iPhone", 1000, R.mipmap.ic_launcher))
        list.add(Product("Samsung", 900, R.mipmap.ic_launcher))
        list.add(Product("Oppo", 800, R.mipmap.ic_launcher))
        list.add(Product("Xiaomi", 700, R.mipmap.ic_launcher))

        adapter = ProductAdapter(list)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}