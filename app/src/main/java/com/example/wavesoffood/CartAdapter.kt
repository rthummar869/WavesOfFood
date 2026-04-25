package com.example.wavesoffood

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CartAdapter(
    private val cartItems: MutableList<CartItem>,
    private val onQuantityChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgItem: ImageView = itemView.findViewById(R.id.imgCartItem)
        val txtName: TextView = itemView.findViewById(R.id.txtCartItemName)
        val txtPrice: TextView = itemView.findViewById(R.id.txtCartItemPrice)
        val txtQuantity: TextView = itemView.findViewById(R.id.txtQuantity)
        val btnPlus: Button = itemView.findViewById(R.id.btnPlus)
        val btnMinus: Button = itemView.findViewById(R.id.btnMinus)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDeleteCartItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.cart_item_layout, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]
        
        // Use Glide for imageUrl or fallback to resource ID
        if (item.imageUrl != null && item.imageUrl.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(item.imageUrl)
                .placeholder(R.drawable.logo)
                .into(holder.imgItem)
        } else {
            holder.imgItem.setImageResource(item.imageResId)
        }

        holder.txtName.text = item.name
        holder.txtPrice.text = item.price
        holder.txtQuantity.text = item.quantity.toString()

        holder.btnPlus.setOnClickListener {
            item.quantity++
            notifyItemChanged(position)
            onQuantityChanged()
        }

        holder.btnMinus.setOnClickListener {
            if (item.quantity > 1) {
                item.quantity--
                notifyItemChanged(position)
                onQuantityChanged()
            }
        }

        holder.btnDelete.setOnClickListener {
            val currentPosition = holder.adapterPosition
            if (currentPosition != RecyclerView.NO_POSITION) {
                CartManager.removeItem(cartItems[currentPosition])
                notifyItemRemoved(currentPosition)
                notifyItemRangeChanged(currentPosition, cartItems.size)
                onQuantityChanged()
            }
        }
    }

    override fun getItemCount(): Int = cartItems.size
}
