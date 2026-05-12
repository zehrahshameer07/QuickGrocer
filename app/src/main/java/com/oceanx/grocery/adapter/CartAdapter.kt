package com.oceanx.grocery.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.oceanx.grocery.data.model.CartItem
import com.oceanx.grocery.data.model.Product
import com.oceanx.grocery.databinding.ItemCartBinding

class CartAdapter(
    private val onAdd:    (Product) -> Unit,
    private val onRemove: (Product) -> Unit,
    private val onDelete: (Product) -> Unit
) : ListAdapter<CartItem, CartAdapter.CartViewHolder>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CartViewHolder(private val binding: ItemCartBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CartItem) {
            binding.ivProduct.setImageResource(item.product.imageRes)
            binding.tvName.text      = item.product.name
            binding.tvUnit.text      = item.product.unit
            binding.tvPrice.text     = "₹${item.product.price.toInt()} each"
            binding.tvQuantity.text  = item.quantity.toString()
            binding.tvSubtotal.text  = "₹${"%.2f".format(item.totalPrice)}"

            binding.btnPlus.setOnClickListener {
                onAdd(item.product)
            }
            binding.btnMinus.setOnClickListener {
                onRemove(item.product)
            }
            binding.btnDelete.setOnClickListener {
                onDelete(item.product)
            }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<CartItem>() {
            override fun areItemsTheSame(old: CartItem, new: CartItem) =
                old.product.id == new.product.id
            override fun areContentsTheSame(old: CartItem, new: CartItem) =
                old.quantity == new.quantity && old.product.id == new.product.id
        }
    }
}
