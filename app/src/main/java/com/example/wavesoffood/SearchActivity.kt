package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class SearchActivity : AppCompatActivity() {

    private lateinit var searchAdapter: MenuAdapter
    private val fullMenuList = mutableListOf<MenuItem>()
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        database = FirebaseDatabase.getInstance()
        val sessionManager = SessionManager(this)
        val edtSearchPage: EditText = findViewById(R.id.edtSearchPage)
        val searchRecyclerView: RecyclerView = findViewById(R.id.searchRecyclerView)
        val txtSearchNotFound: TextView = findViewById(R.id.txtSearchNotFound)

        // Initialize adapter with empty list
        searchAdapter = MenuAdapter(fullMenuList) { menuItem ->
            if (sessionManager.isLoggedIn()) {
                val imageRes = if (menuItem.image != 0) menuItem.image else R.drawable.logo
                CartManager.addItem(menuItem.name, menuItem.price, imageRes)
                Toast.makeText(this, "${menuItem.name} added to cart", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please Login First", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MainActivity2::class.java))
            }
        }
        searchRecyclerView.adapter = searchAdapter

        // Fetch all items from Firebase for searching
        fetchMenuData()

        edtSearchPage.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterMenu(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun fetchMenuData() {
        val menuRef = database.reference.child("menu")
        menuRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                fullMenuList.clear()
                for (foodSnapshot in snapshot.children) {
                    val menuItem = foodSnapshot.getValue(MenuItem::class.java)
                    menuItem?.let { fullMenuList.add(it) }
                }
                searchAdapter.updateList(fullMenuList)
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@SearchActivity, "Failed to load data", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun filterMenu(query: String) {
        val filteredList = fullMenuList.filter { 
            it.name.lowercase().contains(query.lowercase().trim()) 
        }
        searchAdapter.updateList(filteredList)
        
        val txtSearchNotFound: TextView = findViewById(R.id.txtSearchNotFound)
        if (filteredList.isEmpty()) {
            txtSearchNotFound.visibility = View.VISIBLE
        } else {
            txtSearchNotFound.visibility = View.GONE
        }
    }
}
