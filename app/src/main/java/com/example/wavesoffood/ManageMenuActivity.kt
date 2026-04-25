package com.example.wavesoffood

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class ManageMenuActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase
    private lateinit var menuAdapter: ManageMenuAdapter
    private val menuList = mutableListOf<MenuItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manage_menu)

        database = FirebaseDatabase.getInstance()

        val toolbar: Toolbar = findViewById(R.id.manageMenuToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val recyclerView: RecyclerView = findViewById(R.id.rvManageMenu)
        menuAdapter = ManageMenuAdapter(menuList) { item, position ->
            deleteMenuItem(item, position)
        }
        recyclerView.adapter = menuAdapter

        fetchMenuItems()
    }

    private fun fetchMenuItems() {
        val menuRef = database.reference.child("menu")
        menuRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                menuList.clear()
                for (itemSnapshot in snapshot.children) {
                    val item = itemSnapshot.getValue(MenuItem::class.java)
                    if (item != null) {
                        menuList.add(item)
                    }
                }
                menuAdapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@ManageMenuActivity, "Failed to load menu", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun deleteMenuItem(item: MenuItem, position: Int) {
        val itemId = item.id
        if (itemId != null) {
            database.reference.child("menu").child(itemId).removeValue()
                .addOnSuccessListener {
                    Toast.makeText(this, "Item Deleted", Toast.LENGTH_SHORT).show()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed to delete item", Toast.LENGTH_SHORT).show()
                }
        }
    }
}
