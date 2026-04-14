package com.example.restauranteapptest.model

// Representa un item pedido en la mesa con su cantidad
class ItemMesa(val itemMenu: ItemMenu, var cantidad: Int) {

    // calcula el subtotal multiplicando precio por cantidad
    fun calcularSubtotal(): Int {
        return itemMenu.precio * cantidad
    }
}

