package com.oceanx.grocery.ui.checkout

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.oceanx.grocery.databinding.ActivityCheckoutBinding
import com.oceanx.grocery.ui.ordersuccess.OrderSuccessActivity
import com.oceanx.grocery.viewmodel.CartViewModel
import java.util.UUID

class CheckoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckoutBinding
    private val cartViewModel: CartViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        observeCart()
        setupPlaceOrder()
    }

    private fun observeCart() {
        cartViewModel.grandTotal.observe(this) { grand ->
            binding.tvOrderTotal.text = "Total: ₹${"%.2f".format(grand)}"
        }
        cartViewModel.cartItems.observe(this) { items ->
            binding.tvItemCount.text = "${items.sumOf { it.quantity }} items"
        }
    }

    private fun setupPlaceOrder() {
        binding.btnPlaceOrder.setOnClickListener {
            val address = binding.etAddress.text.toString().trim()
            if (address.isEmpty()) {
                binding.etAddress.error = "Please enter a delivery address"
                return@setOnClickListener
            }

            val paymentMethod = when (binding.rgPayment.checkedRadioButtonId) {
                binding.rbCod.id    -> "Cash on Delivery"
                binding.rbOnline.id -> "Online Payment"
                else -> {
                    Toast.makeText(this, "Select a payment method", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            val orderId = "OX" + UUID.randomUUID().toString().take(8).uppercase()
            val total   = cartViewModel.grandTotal.value ?: 0.0

            val intent = Intent(this, OrderSuccessActivity::class.java).apply {
                putExtra("ORDER_ID",        orderId)
                putExtra("ADDRESS",         address)
                putExtra("PAYMENT_METHOD",  paymentMethod)
                putExtra("TOTAL",           total)
                putExtra("ITEM_COUNT",      cartViewModel.cartItems.value?.sumOf { it.quantity } ?: 0)
            }

            cartViewModel.clearCart()
            startActivity(intent)
            finish()
        }
    }
}
