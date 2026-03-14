package com.example.eva5

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.eva5.databinding.FragmentDetailBinding

class DetailFragment : Fragment(R.layout.fragment_detail), DetailContract.View {
    private lateinit var binding: FragmentDetailBinding
    private lateinit var presenter: DetailPresenter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentDetailBinding.bind(view)
        presenter = DetailPresenter(this)

        val item = arguments?.getSerializable("item") as? Item

        item?.let {
            binding.tvNameDetail.text = it.nombre

            // ¡Aquí también agregamos el .toInt()!
            binding.tvPriceDetail.text = "$${it.precio.toInt()}"

            Glide.with(this).load(it.urlImagen).into(binding.imgDetail)

            binding.btnAddCart.setOnClickListener { _ -> presenter.addToCart(it) }
        }
    }

    override fun showSuccess() {
        Toast.makeText(context, "Añadido al carrito", Toast.LENGTH_SHORT).show()
    }
}