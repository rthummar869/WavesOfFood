package com.example.wavesoffood

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class MenuAdapter(
    private var menuItems: List<MenuItem>,
    private val onAddToCartClickListener: (MenuItem) -> Unit
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFood: ImageView = itemView.findViewById(R.id.imgFood)
        val txtFoodName: TextView = itemView.findViewById(R.id.txtFoodName)
        val txtFoodPrice: TextView = itemView.findViewById(R.id.txtFoodPrice)
        val btnAddToCart: Button = itemView.findViewById(R.id.btnAddToCart)
        val btnGoToCartText: Button = itemView.findViewById(R.id.btnGoToCartText)
        
        val layoutQuantity: LinearLayout = itemView.findViewById(R.id.layoutQuantity)
        val btnPlus: Button = itemView.findViewById(R.id.btnPlusMenu)
        val btnMinus: Button = itemView.findViewById(R.id.btnMinusMenu)
        val txtQuantity: TextView = itemView.findViewById(R.id.txtQuantityMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_menu, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = menuItems[position]
        holder.txtFoodName.text = item.name
        holder.txtFoodPrice.text = item.price
        
        if (item.imageUrl != null && item.imageUrl.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(item.imageUrl)
                .placeholder(R.drawable.logo)
                .error(android.R.drawable.stat_notify_error)
                .into(holder.imgFood)
        } else if (item.image != 0) {
            holder.imgFood.setImageResource(item.image)
        }

        val cartItem = CartManager.cartItems.find { it.name == item.name }
        if (cartItem != null) {
            holder.btnAddToCart.visibility = View.GONE
            holder.btnGoToCartText.visibility = View.VISIBLE
            holder.layoutQuantity.visibility = View.VISIBLE
            holder.txtQuantity.text = cartItem.quantity.toString()
        } else {
            holder.btnAddToCart.visibility = View.VISIBLE
            holder.btnGoToCartText.visibility = View.GONE
            holder.layoutQuantity.visibility = View.GONE
        }

        holder.btnAddToCart.setOnClickListener {
            onAddToCartClickListener(item)
            notifyItemChanged(position)
        }

        holder.btnGoToCartText.setOnClickListener {
            val intent = Intent(holder.itemView.context, SecondActivity::class.java)
            holder.itemView.context.startActivity(intent)
        }

        holder.btnPlus.setOnClickListener {
            CartManager.addItem(item.name, item.price, item.image, item.imageUrl)
            notifyItemChanged(position)
        }

        holder.btnMinus.setOnClickListener {
            val existing = CartManager.cartItems.find { it.name == item.name }
            if (existing != null) {
                if (existing.quantity > 1) {
                    existing.quantity--
                } else {
                    CartManager.cartItems.remove(existing)
                }
                notifyItemChanged(position)
            }
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailsActivity::class.java)
            intent.putExtra("MenuItemName", item.name)
            intent.putExtra("MenuItemPrice", item.price)
            intent.putExtra("MenuItemImage", item.imageUrl)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = menuItems.size

    fun updateList(newList: List<MenuItem>) {
        menuItems = newList
        notifyDataSetChanged()
    }
}
