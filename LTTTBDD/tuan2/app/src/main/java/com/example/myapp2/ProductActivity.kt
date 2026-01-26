package com.example.myapp2
import android.content.Intent
import android.os.Bundle
import android.widget.*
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
            val number = edtNumber.text.toString()
            if (number.length == 10) {
                val intent = Intent(this, ProductDetailActivity::class.java)
                intent.putExtra("name", edtName.text.toString())
                intent.putExtra("number", number)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Number phải đủ 10 chữ số", Toast.LENGTH_SHORT).show()
            }
        }

        btnSendList.setOnClickListener {
            val number = edtNumber.text.toString()
            if (number.length <= 10) {
                val product = Product(edtName.text.toString(), number)
                val intent = Intent(this, ProductListActivity::class.java)
                intent.putExtra("product", product)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Number không được quá 10 chữ số", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
