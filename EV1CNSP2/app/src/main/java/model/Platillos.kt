package model

// 1. Clase que define un plato del menú
class ItemMenu(val nombre: String, val precio: Long)

// 2. Clase que representa un plato pedido y su cantidad
class ItemMesa(val itemMenu: ItemMenu, var cantidad: Int) {
    fun calcularSubtotal(): Long {
        return itemMenu.precio * cantidad
    }
}

// 3. Clase que gestiona la cuenta total usando LISTAS <---(Requisito de la pauta)
class CuentaMesa {
    // Usamos una lista para almacenar los ítems pedidos
    private val _items = mutableListOf<ItemMesa>()
    var aceptaPropina: Boolean = true

    // Metodo para agregar o actualizar ítems en la lista
    fun agregarItem(item: ItemMenu, cantidad: Int) {
        // Buscamos si el plato ya existe en la lista para actualizar su cantidad
        val itemExistente = _items.find { it.itemMenu.nombre == item.nombre }
        if (itemExistente != null) {
            itemExistente.cantidad = cantidad
        } else {
            _items.add(ItemMesa(item, cantidad))
        }
    }

    // Suma de todos los subtotales de la lista
    fun calcularTotalSinPropina(): Long {
        var total = 0L
        for (item in _items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    // Cálculo del 10% solo si se acepta
    fun calcularPropina(): Long {
        return if (aceptaPropina) (calcularTotalSinPropina() * 0.1).toLong() else 0L
    }

    fun calcularTotalConPropina(): Long {
        return calcularTotalSinPropina() + calcularPropina()
    }
}