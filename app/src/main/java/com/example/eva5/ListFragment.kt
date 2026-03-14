package com.example.eva5

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.eva5.databinding.FragmentListBinding

class ListFragment : Fragment(R.layout.fragment_list), ListContract.View {
    // ¡Aquí agregamos el 'var'!
    private lateinit var binding: FragmentListBinding
    private lateinit var presenter: ListPresenter
    private lateinit var adapter: ItemAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentListBinding.bind(view)
        presenter = ListPresenter(this)

        adapter = ItemAdapter(emptyList(), false) { item ->
            val fragment = DetailFragment().apply {
                arguments = Bundle().apply { putSerializable("item", item) }
            }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(context)
        binding.recyclerView.adapter = adapter

        binding.btnGoCart.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, CartFragment())
                .addToBackStack(null)
                .commit()
        }

        presenter.loadItems()
    }

    override fun showItems(items: List<Item>) {
        adapter.updateData(items)
    }
}