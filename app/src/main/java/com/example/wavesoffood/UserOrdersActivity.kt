package com.example.wavesoffood

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class UserOrdersActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase
    private lateinit var auth: FirebaseAuth
    private lateinit var orderAdapter: OrderAdapter
    private val ordersList = mutableListOf<Map<String, Any>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_orders)

        database = FirebaseDatabase.getInstance()
        auth = FirebaseAuth.getInstance()

        val toolbar: Toolbar = findViewById(R.id.userOrdersToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val recyclerView: RecyclerView = findViewById(R.id.rvUserOrders)
        // isAdmin = false so user cannot see Approve/Reject buttons
        orderAdapter = OrderAdapter(ordersList, isAdmin = false)
        recyclerView.adapter = orderAdapter

        fetchUserOrders()
    }

    private fun fetchUserOrders() {
        val currentUserId = auth.currentUser?.uid ?: return
        val ordersRef = database.reference.child("orders")
        
        // Filter orders by current user's ID
        ordersRef.orderByChild("userId").equalTo(currentUserId)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    ordersList.clear()
                    for (orderSnapshot in snapshot.children) {
                        val orderData = orderSnapshot.value as? Map<String, Any>
                        if (orderData != null) {
                            val status = orderData["status"]?.toString() ?: "Pending"
                            
                            // Fakt 'Pending' orders j dekhadva (Approve thaya pachi remove thai jashe)
                            if (status == "Pending") {
                                val mutableOrderData = orderData.toMutableMap()
                                mutableOrderData["orderId"] = orderSnapshot.key ?: ""
                                ordersList.add(mutableOrderData)
                            }
                        }
                    }
                    ordersList.sortByDescending { it["timestamp"] as? Long ?: 0L }
                    orderAdapter.notifyDataSetChanged()
                }

                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(this@UserOrdersActivity, "Error fetching your orders", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
