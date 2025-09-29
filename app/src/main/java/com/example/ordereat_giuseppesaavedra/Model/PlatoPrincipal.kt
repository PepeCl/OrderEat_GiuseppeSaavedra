data class PlatoPrincipal(val id: String, val nombre: String, val descripcion: String, val precio: Int)
data class CarritoItem(val plato: PlatoPrincipal, val cantidad: Int)
data class Pedido (val id: Int, val items:List<CarritoItem>, val estado:String)
