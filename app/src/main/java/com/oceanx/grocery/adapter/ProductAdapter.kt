package com.oceanx.grocery.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.oceanx.grocery.R
import com.oceanx.grocery.data.model.Product
import com.oceanx.grocery.databinding.ItemProductBinding

class ProductAdapter(
    private val onAddClick:    (Product) -> Unit,
    private val onRemoveClick: (Product) -> Unit,
    private val getQuantity:   (Int) -> Int
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProductViewHolder(private val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            binding.tvProductName.text  = product.name
            binding.tvProductPrice.text = "₹${product.price.toInt()}"
            binding.tvProductUnit.text  = product.unit
            binding.ivProduct.setImageResource(product.imageRes)

            refreshQuantity(product)

            binding.btnAdd.setOnClickListener {
                onAddClick(product)
                refreshQuantity(product)
            }
            binding.btnMinus.setOnClickListener {
                onRemoveClick(product)
                refreshQuantity(product)
            }
        }

        private fun refreshQuantity(product: Product) {
            val qty = getQuantity(product.id)
            if (qty == 0) {
                binding.btnAdd.visibility      = View.VISIBLE
                binding.layoutQty.visibility   = View.GONE
            } else {
                binding.btnAdd.visibility      = View.GONE
                binding.layoutQty.visibility   = View.VISIBLE
                binding.tvQuantity.text        = qty.toString()
            }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Product>() {
            override fun areItemsTheSame(old: Product, new: Product) = old.id == new.id
            override fun areContentsTheSame(old: Product, new: Product) = old == new
        }
    }
}
