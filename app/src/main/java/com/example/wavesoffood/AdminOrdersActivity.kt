package com.example.wavesoffood

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class AdminOrdersActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase
    private lateinit var orderAdapter: OrderAdapter
    private val ordersList = mutableListOf<Map<String, Any>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_orders)

        database = FirebaseDatabase.getInstance()

        val toolbar: Toolbar = findViewById(R.id.ordersToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val recyclerView: RecyclerView = findViewById(R.id.rvAdminOrders)
        // Set isAdmin = true so buttons are visible
        orderAdapter = OrderAdapter(ordersList, isAdmin = true)
        recyclerView.adapter = orderAdapter

        fetchOrders()
    }

    private fun fetchOrders() {
        val ordersRef = database.reference.child("orders")
        ordersRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                ordersList.clear()
                for (orderSnapshot in snapshot.children) {
                    val orderData = orderSnapshot.value as? Map<String, Any>
                    if (orderData != null) {
                        val status = orderData["status"]?.toString() ?: "Pending"
                        
                        // Fakt 'Pending' orders j Admin ne dekhadva (Approve thaya pachi screen parthi remove thai jashe)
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
                Toast.makeText(this@AdminOrdersActivity, "Error fetching orders", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
