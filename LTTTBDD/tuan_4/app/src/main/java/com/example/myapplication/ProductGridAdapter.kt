package com.example.myapplication

import android.content.Context
import android.view.*
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductGridAdapter(
    var list:ArrayList<Product>,
    var context: Context
):RecyclerView.Adapter<ProductGridAdapter.ViewHolder>() {

    class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){

        var img:ImageView = itemView.findViewById(R.id.imgProduct)
        var name:TextView = itemView.findViewById(R.id.txtName)
        var price:TextView = itemView.findViewById(R.id.txtPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        var view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product_grid,parent,false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        var product = list[position]

        holder.img.setImageResource(product.image)
        holder.name.text = product.name
        holder.price.text = product.price

        holder.itemView.setOnLongClickListener {

            MainActivity.selectedPosition = position
            it.showContextMenu()

            true
        }
    }
}