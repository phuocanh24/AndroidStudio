package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val edtName = findViewById<EditText>(R.id.edtName)
        val edtNumber = findViewById<EditText>(R.id.edtNumber)
        val btnSendDetail = findViewById<Button>(R.id.btnSendDetail)
        val btnSendList = findViewById<Button>(R.id.btnSendList)

        btnSendDetail.setOnClickListener {
            val name = edtName.text.toString()
            val number = edtNumber.text.toString()

            if (number.length == 10) {
                val intent = Intent(this, ProductDetailActivity::class.java)
                intent.putExtra("name", name)
                intent.putExtra("number", number)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Number must be 10 digits", Toast.LENGTH_SHORT).show()
            }
        }

        btnSendList.setOnClickListener {
            val name = edtName.text.toString()
            val number = edtNumber.text.toString()

            if (number.length <= 10) {
                val product = Product(name, number)
                val intent = Intent(this, ProductListActivity::class.java)
                intent.putExtra("product", product)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Number must <= 10 digits", Toast.LENGTH_SHORT).show()
            }
        }
    }
}