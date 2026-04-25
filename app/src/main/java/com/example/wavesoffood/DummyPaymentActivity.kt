package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class DummyPaymentActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dummy_payment)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        val amount = intent.getIntExtra("amount", 0)
        val name = intent.getStringExtra("name") ?: ""
        val phone = intent.getStringExtra("phone") ?: ""
        val address = intent.getStringExtra("address") ?: ""

        val txtAmount: TextView = findViewById(R.id.txtPaymentAmount)
        val btnPay: Button = findViewById(R.id.btnPayNow)
        val progressBar: ProgressBar = findViewById(R.id.paymentProgressBar)
        val txtStatus: TextView = findViewById(R.id.txtPaymentStatus)

        txtAmount.text = "Amount to Pay: $$amount"

        btnPay.setOnClickListener {
            btnPay.visibility = View.GONE
            progressBar.visibility = View.VISIBLE
            txtStatus.visibility = View.VISIBLE

            // Simulate Network Delay for Payment
            Handler(Looper.getMainLooper()).postDelayed({
                placeOrder(name, phone, address, amount, "Online Payment (Paid)")
            }, 3000)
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
                Toast.makeText(this, "Payment Successful!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, OrderSuccessActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Failed to place order", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
