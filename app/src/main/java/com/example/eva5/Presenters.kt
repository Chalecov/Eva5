package com.example.eva5

class ListPresenter(private val view: ListContract.View) : ListContract.Presenter {
    override fun loadItems() {
        val list = listOf(
            Item("Tablero de Vinilo", "https://commons.wikimedia.org/wiki/Special:FilePath/Rollup_chessboard.jpg?width=500", 25000.0),
            Item("Reloj DGT 2010", "https://commons.wikimedia.org/wiki/Special:FilePath/DGT_2010_digital_chess_clock.ajb.jpg?width=500", 65000.0),
            Item("Piezas Staunton Profesional", "https://commons.wikimedia.org/wiki/Special:FilePath/Chess_piece_-_Black_knight.JPG?width=500", 35000.0)
        )
        view.showItems(list)
    }
}

class DetailPresenter(private val view: DetailContract.View) : DetailContract.Presenter {
    override fun addToCart(item: Item) {
        Cart.items.add(item)
        view.showSuccess()
    }
}

class CartPresenter(private val view: CartContract.View) : CartContract.Presenter {
    override fun loadCart() { view.showCart(Cart.items) }
    override fun removeItem(item: Item) { Cart.items.remove(item); loadCart() }
    override fun clearCart() { Cart.items.clear(); loadCart() }
}