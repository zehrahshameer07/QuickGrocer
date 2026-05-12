package com.oceanx.grocery.ui.cart

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.oceanx.grocery.adapter.CartAdapter
import com.oceanx.grocery.databinding.ActivityCartBinding
import com.oceanx.grocery.ui.checkout.CheckoutActivity
import com.oceanx.grocery.viewmodel.CartViewModel

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private val cartViewModel: CartViewModel by viewModels()
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        setupRecyclerView()
        observeCart()

        binding.btnCheckout.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            onAdd    = { product -> cartViewModel.addToCart(product) },
            onRemove = { product -> cartViewModel.removeFromCart(product) },
            onDelete = { product -> cartViewModel.deleteFromCart(product) }
        )
        binding.rvCart.apply {
            layoutManager = LinearLayoutManager(this@CartActivity)
            adapter = cartAdapter
        }
    }

    private fun observeCart() {
        cartViewModel.cartItems.observe(this) { items ->
            cartAdapter.submitList(items.toMutableList())
            val isEmpty = items.isEmpty()
            binding.layoutEmpty.visibility   = if (isEmpty) View.VISIBLE else View.GONE
            binding.layoutSummary.visibility = if (isEmpty) View.GONE    else View.VISIBLE
            binding.btnCheckout.isEnabled    = !isEmpty
        }

        cartViewModel.totalPrice.observe(this) { total ->
            binding.tvItemTotal.text = "₹${"%.2f".format(total)}"
        }

        cartViewModel.deliveryFee.observe(this) { fee ->
            binding.tvDelivery.text = "₹${"%.2f".format(fee)}"
        }

        cartViewModel.grandTotal.observe(this) { grand ->
            binding.tvGrandTotal.text = "₹${"%.2f".format(grand)}"
        }
    }
}
