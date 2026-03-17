package Nivel4_Strategy;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 34: STRATEGY DE DESCUENTOS
 * ============================================
 *
 * OBJETIVO: Strategy con múltiples estrategias combinables.
 *
 * INSTRUCCIONES:
 * 1. Crear interface DescuentoStrategy con:
 *    - double aplicar(double precio, int cantidad)
 *    - String getDescripcion()
 *    - boolean esAcumulable() // si puede combinarse con otros
 *
 * 2. Crear implementaciones:
 *
 *    SinDescuento:
 *    - aplicar(): retorna precio sin cambios
 *    - getDescripcion(): "Precio regular"
 *
 *    PorcentajeStrategy:
 *    - Atributo: porcentaje
 *    - aplicar(): precio * (1 - porcentaje/100)
 *    - esAcumulable(): true
 *
 *    MontoFijoStrategy:
 *    - Atributo: montoDescuento
 *    - aplicar(): precio - montoDescuento (mínimo 0)
 *    - esAcumulable(): true
 *
 *    DosXUnoStrategy:
 *    - aplicar(): si cantidad >= 2, cobra solo la mitad
 *    - esAcumulable(): false
 *
 *    TresXDosStrategy:
 *    - aplicar(): si cantidad >= 3, paga 2 de cada 3
 *    - esAcumulable(): false
 *
 *    VolumenStrategy:
 *    - Descuento escalonado por cantidad:
 *      * 1-5: 0%
 *      * 6-10: 5%
 *      * 11-20: 10%
 *      * 21+: 15%
 *    - esAcumulable(): true
 *
 *    ClienteVIPStrategy:
 *    - aplicar(): 20% de descuento siempre
 *    - esAcumulable(): true (se suma a otros)
 *
 *    TemporadaStrategy:
 *    - Atributo: factorTemporada (ej: 0.7 para 30% off)
 *    - Para ventas de temporada/liquidación
 *
 * 3. Crear clase ProductoCarrito con:
 *    - Atributos: nombre, precioUnitario, cantidad, DescuentoStrategy
 *    - getPrecioOriginal(): precioUnitario * cantidad
 *    - getPrecioFinal(): aplica estrategia
 *    - getAhorro(): original - final
 *
 * 4. Crear clase Carrito con:
 *    - ArrayList<ProductoCarrito> productos
 *    - DescuentoStrategy descuentoGeneral (aplica a todo)
 *    - getSubtotal()
 *    - getDescuentoTotal()
 *    - getTotal()
 *    - imprimirResumen()
 *
 * 5. En el main:
 *    - Crear carrito con varios productos
 *    - Diferentes descuentos por producto
 *    - Aplicar descuento VIP general
 *    - Mostrar ticket detallado
 *
 * SALIDA ESPERADA:
 * === CARRITO DE COMPRAS ===
 *
 * 1. Laptop
 *    Precio unit: $15,000 x 1 = $15,000
 *    Descuento: 10% temporada
 *    Subtotal: $13,500 (Ahorro: $1,500)
 *
 * 2. Mouse (Pack x3)
 *    Precio unit: $300 x 3 = $900
 *    Descuento: 3x2
 *    Subtotal: $600 (Ahorro: $300)
 *
 * 3. Cables USB
 *    Precio unit: $50 x 15 = $750
 *    Descuento: Volumen 10%
 *    Subtotal: $675 (Ahorro: $75)
 *
 * ================================
 * Subtotal productos: $14,775
 * Descuento VIP (20%): -$2,955
 * ================================
 * TOTAL: $11,820
 * AHORRO TOTAL: $4,830 (29%)
 */

public class Ejercicio34_DescuentoStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface DescuentoStrategy

// TODO: Crear todas las estrategias de descuento

// TODO: Crear clase ProductoCarrito

// TODO: Crear clase Carrito
