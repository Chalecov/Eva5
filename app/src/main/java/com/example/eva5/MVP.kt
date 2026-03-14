package com.example.eva5

interface ListContract {
    interface View { fun showItems(items: List<Item>) }
    interface Presenter { fun loadItems() }
}

interface DetailContract {
    interface View { fun showSuccess() }
    interface Presenter { fun addToCart(item: Item) }
}

interface CartContract {
    interface View { fun showCart(items: List<Item>) }
    interface Presenter { fun loadCart(); fun removeItem(item: Item); fun clearCart() }
}