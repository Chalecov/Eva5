package com.example.eva5

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.eva5.databinding.FragmentCartBinding

class CartFragment : Fragment(R.layout.fragment_cart), CartContract.View {
    // ¡Aquí agregamos el 'var'!
    private lateinit var binding: FragmentCartBinding
    private lateinit var presenter: CartPresenter
    private lateinit var adapter: ItemAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentCartBinding.bind(view)
        presenter = CartPresenter(this)

        adapter = ItemAdapter(emptyList(), true) { item -> presenter.removeItem(item) }
        binding.recyclerCart.layoutManager = LinearLayoutManager(context)
        binding.recyclerCart.adapter = adapter

        binding.btnClearCart.setOnClickListener { presenter.clearCart() }

        presenter.loadCart()
    }

    override fun showCart(items: List<Item>) {
        adapter.updateData(items.toList())
    }
}