package com.example.myapp2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val edtName = findViewById<EditText>(R.id.edtName)
        val edtNumber = findViewById<EditText>(R.id.edtNumber)
        val btnDetail = findViewById<Button>(R.id.btnSendDetail)
        val btnList = findViewById<Button>(R.id.btnSendList)

        btnDetail.setOnClickListener {
            val number = edtNumber.text.toString()
            if (number.length == 10) {
                val i = Intent(this, ProductDetailActivity::class.java)
                i.putExtra("name", edtName.text.toString())
                i.putExtra("number", number)
                startActivity(i)
            }
        }

        btnList.setOnClickListener {
            val product = Product(edtName.text.toString(), edtNumber.text.toString())
            val i = Intent(this, ProductListActivity::class.java)
            i.putExtra("product", product)
            startActivity(i)
        }
    }
}
