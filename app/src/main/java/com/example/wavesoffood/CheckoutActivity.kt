package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class CheckoutActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        val edtName: EditText = findViewById(R.id.edtCheckoutName)
        val edtPhone: EditText = findViewById(R.id.edtCheckoutPhone)
        val edtAddress: EditText = findViewById(R.id.edtCheckoutAddress)
        val txtTotal: TextView = findViewById(R.id.txtCheckoutTotal)
        val btnPlaceOrder: Button = findViewById(R.id.btnPlaceOrder)
        val rgPayment: RadioGroup = findViewById(R.id.rgPaymentMethod)

        val totalAmount = CartManager.getTotal()
        txtTotal.text = "$$totalAmount"

        // Pre-fill name from database
        val currentUser = auth.currentUser
        if (currentUser != null) {
            database.reference.child("users").child(currentUser.uid).child("name").get().addOnSuccessListener {
                if (it.exists()) {
                    edtName.setText(it.value.toString())
                }
            }
        }

        btnPlaceOrder.setOnClickListener {
            val name = edtName.text.toString()
            val phone = edtPhone.text.toString()
            val address = edtAddress.text.toString()
            
            // Get selected payment method
            val selectedId = rgPayment.checkedRadioButtonId
            val radioButton: RadioButton = findViewById(selectedId)
            val paymentMethod = radioButton.text.toString()

            if (name.isNotEmpty() && phone.isNotEmpty() && address.isNotEmpty()) {
                if (CartManager.cartItems.isNotEmpty()) {
                    
                    if (paymentMethod.contains("Online")) {
                        // Redirect to Dummy Payment Screen
                        val intent = Intent(this, DummyPaymentActivity::class.java)
                        intent.putExtra("amount", totalAmount)
                        intent.putExtra("name", name)
                        intent.putExtra("phone", phone)
                        intent.putExtra("address", address)
                        startActivity(intent)
                    } else {
                        // Direct Place Order for COD
                        placeOrder(name, phone, address, totalAmount, "Cash on Delivery")
                    }

                } else {
                    Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun placeOrder(name: String, phone: String, address: String, total: Int, payment: String) {
        val userId = auth.currentUser?.uid ?: "anonymous"
        val orderRef = database.reference.child("orders").push()
        val orderId = orderRef.key

        val orderData = mapOf(
            "orderId" to orderId,
            "userId" to userId,
            "userName" to name,
            "phone" to phone,
            "address" to address,
            "totalAmount" to total,
            "paymentMethod" to payment,
            "items" to CartManager.cartItems.map { mapOf("name" to it.name, "price" to it.price) },
            "status" to "Pending",
            "timestamp" to System.currentTimeMillis()
        )

        orderRef.setValue(orderData).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                CartManager.cartItems.clear()
                val intent = Intent(this, OrderSuccessActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Failed to place order", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
