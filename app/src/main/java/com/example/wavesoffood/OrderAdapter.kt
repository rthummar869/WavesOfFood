package com.example.wavesoffood

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.FirebaseDatabase
import java.text.SimpleDateFormat
import java.util.*

class OrderAdapter(
    private val orders: List<Map<String, Any>>,
    private val isAdmin: Boolean = false
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtDate: TextView = itemView.findViewById(R.id.txtOrderDate)
        val txtStatus: TextView = itemView.findViewById(R.id.txtOrderStatus)
        val txtItems: TextView = itemView.findViewById(R.id.txtOrderItems)
        val txtAddress: TextView = itemView.findViewById(R.id.txtOrderAddress)
        val txtPhone: TextView = itemView.findViewById(R.id.txtOrderPhone)
        val txtTotal: TextView = itemView.findViewById(R.id.txtOrderTotal)
        val layoutAdminActions: LinearLayout = itemView.findViewById(R.id.layoutAdminActions)
        val btnApprove: Button = itemView.findViewById(R.id.btnApprove)
        val btnReject: Button = itemView.findViewById(R.id.btnReject)

        // Tracking Views
        val imgPlaced: ImageView = itemView.findViewById(R.id.imgTrackPlaced)
        val imgPreparing: ImageView = itemView.findViewById(R.id.imgTrackPreparing)
        val imgDelivered: ImageView = itemView.findViewById(R.id.imgTrackDelivered)
        val txtTrackPlaced: TextView = itemView.findViewById(R.id.txtTrackPlaced)
        val txtTrackPreparing: TextView = itemView.findViewById(R.id.txtTrackPreparing)
        val txtTrackDelivered: TextView = itemView.findViewById(R.id.txtTrackDelivered)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orders[position]
        val orderId = order["orderId"]?.toString() ?: ""
        val userId = order["userId"]?.toString() ?: ""
        
        val timestamp = order["timestamp"] as? Long ?: 0L
        val date = Date(timestamp)
        val format = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        holder.txtDate.text = "Date: ${format.format(date)}"
        
        val status = order["status"]?.toString() ?: "Pending"
        holder.txtStatus.text = status
        
        // Reset tracking UI
        val grayColor = android.graphics.Color.parseColor("#BDBDBD")
        val greenColor = android.graphics.Color.parseColor("#2E7D32")
        
        holder.imgPlaced.imageTintList = android.content.res.ColorStateList.valueOf(grayColor)
        holder.imgPreparing.imageTintList = android.content.res.ColorStateList.valueOf(grayColor)
        holder.imgDelivered.imageTintList = android.content.res.ColorStateList.valueOf(grayColor)
        holder.txtTrackPlaced.setTextColor(grayColor)
        holder.txtTrackPreparing.setTextColor(grayColor)
        holder.txtTrackDelivered.setTextColor(grayColor)

        // Set tracking based on status
        when (status) {
            "Pending" -> {
                holder.txtStatus.setTextColor(android.graphics.Color.parseColor("#FFA500"))
                holder.txtStatus.setBackgroundColor(android.graphics.Color.parseColor("#FFF3E0"))
                
                holder.imgPlaced.imageTintList = android.content.res.ColorStateList.valueOf(greenColor)
                holder.txtTrackPlaced.setTextColor(greenColor)
            }
            "Approved", "Preparing" -> {
                holder.txtStatus.setTextColor(greenColor)
                holder.txtStatus.setBackgroundColor(android.graphics.Color.parseColor("#E8F5E9"))
                
                holder.imgPlaced.imageTintList = android.content.res.ColorStateList.valueOf(greenColor)
                holder.txtTrackPlaced.setTextColor(greenColor)
                holder.imgPreparing.imageTintList = android.content.res.ColorStateList.valueOf(greenColor)
                holder.txtTrackPreparing.setTextColor(greenColor)
            }
            "Delivered" -> {
                holder.txtStatus.setTextColor(greenColor)
                holder.txtStatus.setBackgroundColor(android.graphics.Color.parseColor("#E8F5E9"))
                
                holder.imgPlaced.imageTintList = android.content.res.ColorStateList.valueOf(greenColor)
                holder.txtTrackPlaced.setTextColor(greenColor)
                holder.imgPreparing.imageTintList = android.content.res.ColorStateList.valueOf(greenColor)
                holder.txtTrackPreparing.setTextColor(greenColor)
                holder.imgDelivered.imageTintList = android.content.res.ColorStateList.valueOf(greenColor)
                holder.txtTrackDelivered.setTextColor(greenColor)
            }
            "Rejected" -> {
                holder.txtStatus.setTextColor(android.graphics.Color.parseColor("#FF4444"))
                holder.txtStatus.setBackgroundColor(android.graphics.Color.parseColor("#FFEBEE"))
            }
        }

        holder.txtAddress.text = "Address: ${order["address"]?.toString()}"
        holder.txtTotal.text = "Total: $${order["totalAmount"]?.toString()}"
        
        val phoneNumber = order["phone"]?.toString() ?: ""
        holder.txtPhone.text = "Phone: $phoneNumber"

        holder.txtPhone.setOnClickListener {
            if (phoneNumber.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.data = Uri.parse("tel:$phoneNumber")
                holder.itemView.context.startActivity(intent)
            }
        }
        
        val itemsList = order["items"] as? List<Map<String, Any>>
        val itemNames = itemsList?.joinToString(", ") { it["name"]?.toString() ?: "" }
        holder.txtItems.text = "Items: $itemNames"

        if (isAdmin && status == "Pending") {
            holder.layoutAdminActions.visibility = View.VISIBLE
            
            holder.btnApprove.setOnClickListener {
                updateOrderStatus(orderId, userId, "Approved", holder.itemView)
            }
            
            holder.btnReject.setOnClickListener {
                updateOrderStatus(orderId, userId, "Rejected", holder.itemView)
            }
        } else {
            holder.layoutAdminActions.visibility = View.GONE
        }
    }

    private fun updateOrderStatus(orderId: String, userId: String, newStatus: String, view: View) {
        if (orderId.isEmpty()) return
        
        val database = FirebaseDatabase.getInstance()
        val orderRef = database.reference.child("orders").child(orderId)

        if (newStatus == "Rejected") {
            orderRef.get().addOnSuccessListener { snapshot ->
                if (snapshot.exists()) {
                    val orderData = snapshot.value
                    database.reference.child("trash").child(orderId).setValue(orderData)
                        .addOnSuccessListener {
                            orderRef.removeValue().addOnSuccessListener {
                                if (userId.isNotEmpty()) {
                                    val notificationMsg = "Sorry, your order #$orderId has been Rejected."
                                    database.reference.child("notifications").child(userId).push().setValue(notificationMsg)
                                }
                                Toast.makeText(view.context, "Order Rejected", Toast.LENGTH_SHORT).show()
                            }
                        }
                }
            }
        } else {
            orderRef.child("status").setValue(newStatus)
                .addOnSuccessListener {
                    if (userId.isNotEmpty()) {
                        val msg = if(newStatus == "Approved") "Your order #$orderId is Approved!" else "Order status updated!"
                        database.reference.child("notifications").child(userId).push().setValue(msg)
                    }
                    Toast.makeText(view.context, "Status Updated", Toast.LENGTH_SHORT).show()
                }
        }
    }

    override fun getItemCount(): Int = orders.size
}
