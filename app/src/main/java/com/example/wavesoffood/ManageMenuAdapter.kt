package com.example.wavesoffood

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ManageMenuAdapter(
    private var menuList: MutableList<MenuItem>,
    private val onDeleteClickListener: (MenuItem, Int) -> Unit
) : RecyclerView.Adapter<ManageMenuAdapter.ManageMenuViewHolder>() {

    class ManageMenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProduct: ImageView = itemView.findViewById(R.id.imgMenuProduct)
        val txtName: TextView = itemView.findViewById(R.id.txtMenuProductName)
        val txtPrice: TextView = itemView.findViewById(R.id.txtMenuProductPrice)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDeleteProduct)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ManageMenuViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_manage_menu, parent, false)
        return ManageMenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: ManageMenuViewHolder, position: Int) {
        val item = menuList[position]
        holder.txtName.text = item.name
        holder.txtPrice.text = item.price
        
        // Handle both local resource and remote URL
        if (item.imageUrl != null && item.imageUrl.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(item.imageUrl)
                .placeholder(R.drawable.logo)
                .into(holder.imgProduct)
        } else if (item.image != 0) {
            holder.imgProduct.setImageResource(item.image)
        }
        
        holder.btnDelete.setOnClickListener {
            onDeleteClickListener(item, position)
        }
    }

    override fun getItemCount(): Int = menuList.size

    fun removeItem(position: Int) {
        menuList.removeAt(position)
        notifyItemRemoved(position)
    }
}
