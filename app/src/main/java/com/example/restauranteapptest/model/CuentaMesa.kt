package com.example.restauranteapptest.model
class CuentaMesa(val mesa: Int) {

    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    // agrega un item usando un ItemMenu y una cantidad
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val itemMesa = ItemMesa(itemMenu, cantidad)
        _items.add(itemMesa)
    }

    // agrega un ItemMesa directamente
    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }

    // calcula el total sin propina sumando los subtotales
    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total = total + item.calcularSubtotal()
        }
        return total
    }

    // calcula la propina que es el 10% del total
    fun calcularPropina(): Int {
        val total = calcularTotalSinPropina()
        return (total * 0.10).toInt()
    }

    // calcula el total final dependiendo si acepta propina o no
    fun calcularTotalConPropina(): Int {
        if (aceptaPropina) {
            return calcularTotalSinPropina() + calcularPropina()
        } else {
            return calcularTotalSinPropina()
        }
    }
}

