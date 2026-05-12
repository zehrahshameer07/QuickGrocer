package com.oceanx.grocery.ui.ordersuccess

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.oceanx.grocery.databinding.ActivityOrderSuccessBinding
import com.oceanx.grocery.ui.home.HomeActivity

class OrderSuccessActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderSuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderSuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val orderId       = intent.getStringExtra("ORDER_ID")       ?: "N/A"
        val address       = intent.getStringExtra("ADDRESS")        ?: "N/A"
        val paymentMethod = intent.getStringExtra("PAYMENT_METHOD") ?: "N/A"
        val total         = intent.getDoubleExtra("TOTAL", 0.0)
        val itemCount     = intent.getIntExtra("ITEM_COUNT", 0)

        with(binding) {
            tvOrderId.text          = "Order ID: #$orderId"
            tvDeliveryTime.text     = "Estimated Delivery: 30 – 45 mins"
            tvAddress.text          = "Delivering to: $address"
            tvPaymentMethod.text    = "Payment: $paymentMethod"
            tvOrderSummary.text     = "$itemCount items  •  ₹${"%.2f".format(total)}"
        }

        binding.btnContinueShopping.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }

    // Prevent back press from going to Checkout again
    override fun onBackPressed() {
        val intent = Intent(this, HomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }
}
