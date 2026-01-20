package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 14: SISTEMA DE DESCUENTOS
 * ============================================
 *
 * OBJETIVO: Practicar polimorfismo con comportamientos variables.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Producto con:
 *    - Atributos: codigo, nombre, precioOriginal
 *    - Getters y constructor
 *
 * 2. Crear clase abstracta Descuento con:
 *    - Atributo: descripcion
 *    - Método abstracto aplicar(double precio): double (retorna precio con descuento)
 *    - Método abstracto getDescripcion(): String
 *
 * 3. Crear subclases de Descuento:
 *
 *    DescuentoPorcentaje:
 *    - Atributo: porcentaje (ej: 10, 20, 50)
 *    - aplicar(): precio * (1 - porcentaje/100)
 *    - getDescripcion(): "10% de descuento"
 *
 *    DescuentoFijo:
 *    - Atributo: montoDescuento
 *    - aplicar(): precio - montoDescuento (mínimo 0)
 *    - getDescripcion(): "$50 de descuento"
 *
 *    DescuentoDosXUno:
 *    - aplicar(): precio / 2 (paga la mitad)
 *    - getDescripcion(): "2x1 (50% en unidad)"
 *
 *    SinDescuento:
 *    - aplicar(): precio (sin cambio)
 *    - getDescripcion(): "Sin descuento"
 *
 * 4. Crear clase CarritoCompras con:
 *    - ArrayList<Producto> productos
 *    - Descuento descuentoActivo (puede ser null)
 *
 *    - agregarProducto(Producto p)
 *    - setDescuento(Descuento d)
 *    - calcularSubtotal(): suma precios originales
 *    - calcularTotal(): aplica descuento al subtotal
 *    - getAhorro(): subtotal - total
 *    - mostrarResumen()
 *
 * 5. En el main:
 *    - Crear productos: Laptop $1000, Mouse $50, Teclado $100
 *    - Crear carrito y agregar productos
 *    - Mostrar total sin descuento
 *    - Aplicar DescuentoPorcentaje(15%) y mostrar
 *    - Aplicar DescuentoFijo($200) y mostrar
 *    - Aplicar Dos por Uno y mostrar
 *
 * SALIDA ESPERADA:
 * === CARRITO DE COMPRAS ===
 * - Laptop: $1000.0
 * - Mouse: $50.0
 * - Teclado: $100.0
 * Subtotal: $1150.0
 *
 * === Sin descuento ===
 * Total: $1150.0
 * Ahorro: $0.0
 *
 * === Con 15% de descuento ===
 * Total: $977.5
 * Ahorro: $172.5
 *
 * === Con $200 de descuento ===
 * Total: $950.0
 * Ahorro: $200.0
 *
 * === Con 2x1 (50% en unidad) ===
 * Total: $575.0
 * Ahorro: $575.0
 */

public class Ejercicio14_Descuentos {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Producto

// TODO: Crear clase abstracta Descuento

// TODO: Crear clases DescuentoPorcentaje, DescuentoFijo, DescuentoDosXUno, SinDescuento

// TODO: Crear clase CarritoCompras
