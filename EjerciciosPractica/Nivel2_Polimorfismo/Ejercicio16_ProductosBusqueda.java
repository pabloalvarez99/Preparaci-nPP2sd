package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 16: BÚSQUEDA EN LISTA DE PRODUCTOS
 * ============================================
 *
 * OBJETIVO: Practicar búsquedas y análisis en colecciones.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Producto con:
 *    - Atributos: codigo, nombre, categoria, precio, stock
 *    - Constructor, getters, setters
 *    - toString()
 *
 * 2. Crear clase Inventario con:
 *    - ArrayList<Producto> productos
 *
 *    Métodos de agregar/eliminar:
 *    - agregarProducto(Producto p)
 *    - eliminarProducto(String codigo)
 *
 *    Métodos de búsqueda:
 *    - buscarPorCodigo(String codigo): Producto o null
 *    - buscarPorNombre(String nombre): ArrayList (búsqueda parcial)
 *    - buscarPorCategoria(String categoria): ArrayList
 *    - buscarPorRangoPrecio(double min, double max): ArrayList
 *
 *    Métodos de análisis:
 *    - getProductoMasCaro(): Producto
 *    - getProductoMasBarato(): Producto
 *    - getPrecioPromedio(): double
 *    - getValorTotalInventario(): double (suma de precio * stock)
 *    - getProductosStockBajo(int umbral): ArrayList con stock < umbral
 *    - getCantidadPorCategoria(): imprime conteo por categoría
 *
 * 3. En el main:
 *    - Crear inventario con 10+ productos de diferentes categorías:
 *      * Electrónica: Laptop, Mouse, Teclado, Monitor
 *      * Ropa: Camiseta, Pantalón, Zapatos
 *      * Hogar: Silla, Mesa, Lámpara
 *    - Ejecutar todas las búsquedas y análisis
 *
 * SALIDA ESPERADA:
 * === INVENTARIO COMPLETO (10 productos) ===
 * [E001] Laptop - Electrónica - $999.99 (5 en stock)
 * [E002] Mouse - Electrónica - $29.99 (50 en stock)
 * ...
 *
 * === BÚSQUEDAS ===
 * Buscar código "E001": Laptop encontrado
 * Buscar nombre "a": [Laptop, Camiseta, Mesa, Lámpara, ...]
 * Buscar categoría "Ropa": [Camiseta, Pantalón, Zapatos]
 * Buscar precio $20-$100: [Mouse, Teclado, Camiseta, ...]
 *
 * === ANÁLISIS ===
 * Producto más caro: Laptop ($999.99)
 * Producto más barato: Mouse ($29.99)
 * Precio promedio: $215.50
 * Valor total inventario: $45,750.00
 *
 * Productos con stock bajo (<10):
 * - Laptop (5 unidades)
 * - Monitor (3 unidades)
 *
 * Cantidad por categoría:
 * - Electrónica: 4 productos
 * - Ropa: 3 productos
 * - Hogar: 3 productos
 */

public class Ejercicio16_ProductosBusqueda {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Producto

// TODO: Crear clase Inventario
