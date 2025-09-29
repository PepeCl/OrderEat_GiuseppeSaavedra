class MenuRepository {
    fun getMenuPlatoPrincipal(): List<PlatoPrincipal>{
        return listOf(
            PlatoPrincipal ("PP01","Ensalada César","Fresca ensalada con pollo a la parrilla y aderezo",11990),
            PlatoPrincipal ("PP02","Hamburguesa Clásica","Hamburguesa de carne con lechuga, tomate y queso",8990),
            PlatoPrincipal ("PP03","Pizza Pepperoni","Pizza con salsa de tomate, queso mozzarella y abuntante pepperoni",15990),
            PlatoPrincipal ("PP04","Pasta de la casa","Pasta tradicional con salsa bolognesa casera",12990)
        )
    }
}