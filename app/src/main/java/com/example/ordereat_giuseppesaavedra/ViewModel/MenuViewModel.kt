package com.example.ordereat_giuseppesaavedra.ViewModel
import PlatoPrincipal
import MenuRepository
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MenuViewModel: ViewModel() {
    private val repository = MenuRepository()

    private val _platoprincipal = MutableStateFlow<List<PlatoPrincipal>>(emptyList())
    val platos : StateFlow<List<PlatoPrincipal>> = _platoprincipal.asStateFlow()

    private val _carrito = MutableStateFlow<Map<PlatoPrincipal, Int>>(emptyMap())
    val carrito: StateFlow<Map<PlatoPrincipal, Int>> = _carrito.asStateFlow()

    init{
        _platoprincipal.value = repository.getMenuPlatoPrincipal()
    }

    fun agregarPlatoAlCarrito(plato : PlatoPrincipal){
        _carrito.update { currentMap -> val cantidadActual = currentMap[plato] ?: 0
            currentMap + (plato to cantidadActual +1)}
            }
    fun eliminarPlatoDelCarrito(plato : PlatoPrincipal){
        _carrito.update { currentMap -> val cantidadActual = currentMap[plato] ?:0
            if (cantidadActual > 1){
                currentMap + (plato to cantidadActual -1)
            }else{
                currentMap - plato
            }
        }
    }

    fun vaciarCarrito(){
        _carrito.value = emptyMap()
    }
}

