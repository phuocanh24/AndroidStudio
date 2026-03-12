package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment

class ProductListFragment : Fragment() {

    lateinit var listView: ListView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_product_list, container, false)

        listView = view.findViewById(R.id.listViewProducts)

        val products = arrayOf("Nhẫn", "Dây chuyền", "Lắc tay")

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            products
        )

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->

            val fragment = ProductDetailFragment()

            val bundle = Bundle()
            bundle.putString("name", products[position])
            fragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}