package com.example.myapp2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        val txt = findViewById<TextView>(R.id.txtInfo)
        val btnCall = findViewById<Button>(R.id.btnCall)

        val name = intent.getStringExtra("name")
        val number = intent.getStringExtra("number")

        txt.text = "$name - $number"

        btnCall.setOnClickListener {
            val i = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
            startActivity(i)
        }
    }
}
