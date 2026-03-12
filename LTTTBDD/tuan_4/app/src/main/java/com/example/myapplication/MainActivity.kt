package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var list: ArrayList<Product>

    companion object{
        var selectedPosition = -1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        list = ArrayList()

        list.add(Product("iPhone 11","500$",R.drawable.iphone11))
        list.add(Product("iPhone 12","600$",R.drawable.iphone12))
        list.add(Product("iPhone 13","700$",R.drawable.iphone13))
        list.add(Product("iPhone 14","800$",R.drawable.iphone14))
        list.add(Product("iPhone 15","900$",R.drawable.iphone15))
        list.add(Product("iPhone 15 Pro","1000$",R.drawable.iphone15pro))
        list.add(Product("iPhone 16","1200$",R.drawable.iphone16))
        list.add(Product("iPhone 17","400$",R.drawable.iphone17))

        recyclerView.layoutManager = GridLayoutManager(this,2)
        recyclerView.adapter = ProductGridAdapter(list,this)

        registerForContextMenu(recyclerView)
    }

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.menu_context,menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when(item.itemId){

            R.id.menu_search -> {
                Toast.makeText(this,"Search",Toast.LENGTH_SHORT).show()
                return true
            }

            R.id.menu_delete -> {
                Toast.makeText(this,"Delete",Toast.LENGTH_SHORT).show()
                return true
            }

        }

        return super.onOptionsItemSelected(item)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_option, menu)
        return true
    }
}