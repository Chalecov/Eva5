package com.example.eva5

import java.io.Serializable

data class Item(
    val nombre: String,
    val urlImagen: String,
    val precio: Double
) : Serializable

object Cart {
    val items = mutableListOf<Item>()
}