package Nivel2_Polimorfismo;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * ============================================
 * EJERCICIO 20: INVENTARIO CON CRUD COMPLETO
 * ============================================
 *
 * OBJETIVO: Practicar operaciones CRUD (Create, Read, Update, Delete)
 *           con menú interactivo.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Producto con:
 *    - Atributos: codigo, nombre, descripcion, categoria, precio, stock, stockMinimo
 *    - Constructor, getters, setters
 *    - necesitaReabastecimiento(): true si stock <= stockMinimo
 *    - toString()
 *
 * 2. Crear clase Inventario con:
 *    - ArrayList<Producto> productos
 *
 *    CREATE:
 *    - agregarProducto(Producto p): agrega si código no existe, retorna boolean
 *
 *    READ:
 *    - buscarPorCodigo(String codigo): Producto o null
 *    - listarTodos(): void (imprime todos)
 *    - listarPorCategoria(String cat): void
 *    - listarStockBajo(): void (productos que necesitan reabastecimiento)
 *
 *    UPDATE:
 *    - actualizarPrecio(String codigo, double nuevoPrecio): boolean
 *    - actualizarStock(String codigo, int cantidad): boolean (puede ser + o -)
 *    - actualizarProducto(String codigo, Producto nuevo): boolean
 *
 *    DELETE:
 *    - eliminarProducto(String codigo): boolean
 *    - eliminarPorCategoria(String categoria): int (retorna cuántos eliminó)
 *
 *    ESTADÍSTICAS:
 *    - getValorTotal(): double
 *    - getCantidadProductos(): int
 *    - getProductosAgotados(): ArrayList (stock = 0)
 *
 * 3. Crear clase AppInventario con:
 *    - Método main con menú interactivo:
 *
 *    ========= SISTEMA DE INVENTARIO =========
 *    1. Agregar producto
 *    2. Buscar producto
 *    3. Listar todos
 *    4. Listar por categoría
 *    5. Actualizar precio
 *    6. Actualizar stock
 *    7. Eliminar producto
 *    8. Ver productos con stock bajo
 *    9. Ver estadísticas
 *    0. Salir
 *
 * 4. En el main:
 *    - Cargar datos iniciales (5 productos)
 *    - Implementar menú funcional
 *    - Cada opción debe pedir datos al usuario y ejecutar operación
 *
 * SALIDA ESPERADA (ejemplo de uso):
 * ========= SISTEMA DE INVENTARIO =========
 * 1. Agregar producto
 * ...
 * Seleccione opción: 3
 *
 * === LISTADO DE PRODUCTOS ===
 * [E001] Laptop Dell - Electrónica - $999.99 (15 en stock)
 * [E002] Mouse Logitech - Electrónica - $29.99 (50 en stock)
 * [R001] Camiseta Nike - Ropa - $35.00 (3 en stock) ⚠️ STOCK BAJO
 * ...
 * Total: 5 productos | Valor inventario: $12,500.00
 *
 * Seleccione opción: 5
 * Ingrese código: E001
 * Precio actual: $999.99
 * Nuevo precio: 899.99
 * ✓ Precio actualizado correctamente
 *
 * Seleccione opción: 8
 * === PRODUCTOS CON STOCK BAJO ===
 * [R001] Camiseta Nike - Stock: 3 (mínimo: 5) - Necesita: 2 unidades
 * [H002] Lámpara - Stock: 1 (mínimo: 3) - Necesita: 2 unidades
 */

public class Ejercicio20_InventarioCRUD {

    public static void main(String[] args) {
        // TODO: Implementar menú interactivo aquí

    }
}

// TODO: Crear clase Producto

// TODO: Crear clase Inventario
