package com.oceanx.grocery.ui.home

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.oceanx.grocery.adapter.CategoryAdapter
import com.oceanx.grocery.adapter.ProductAdapter
import com.oceanx.grocery.databinding.ActivityHomeBinding
import com.oceanx.grocery.ui.cart.CartActivity
import com.oceanx.grocery.viewmodel.CartViewModel
import com.oceanx.grocery.viewmodel.HomeViewModel

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val homeViewModel: HomeViewModel by viewModels()
    private val cartViewModel: CartViewModel by viewModels()

    private lateinit var productAdapter: ProductAdapter
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerViews()
        setupSearch()
        setupCartBadge()
        observeViewModels()

        binding.fabCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh cart badge when returning from cart/checkout
        cartViewModel.cartCount.value?.let { updateCartBadge(it) }
        productAdapter.notifyDataSetChanged()
    }

    private fun setupRecyclerViews() {
        // Categories – horizontal strip
        categoryAdapter = CategoryAdapter { category ->
            homeViewModel.filterByCategory(category)
        }
        binding.rvCategories.apply {
            layoutManager = LinearLayoutManager(this@HomeActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryAdapter
        }

        // Products – 2-column grid
        productAdapter = ProductAdapter(
            onAddClick    = { product -> cartViewModel.addToCart(product) },
            onRemoveClick = { product -> cartViewModel.removeFromCart(product) },
            getQuantity   = { productId -> cartViewModel.getQuantity(productId) }
        )
        binding.rvProducts.apply {
            layoutManager = GridLayoutManager(this@HomeActivity, 2)
            adapter = productAdapter
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                homeViewModel.search(s?.toString() ?: "")
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun setupCartBadge() {
        cartViewModel.cartCount.observe(this) { count ->
            updateCartBadge(count)
        }
    }

    private fun updateCartBadge(count: Int) {
        if (count > 0) {
            binding.tvCartBadge.text = count.toString()
            binding.tvCartBadge.visibility = android.view.View.VISIBLE
        } else {
            binding.tvCartBadge.visibility = android.view.View.GONE
        }
    }

    private fun observeViewModels() {
        homeViewModel.categories.observe(this) { categories ->
            categoryAdapter.submitList(categories)
        }

        homeViewModel.products.observe(this) { products ->
            productAdapter.submitList(products)
        }
    }
}
