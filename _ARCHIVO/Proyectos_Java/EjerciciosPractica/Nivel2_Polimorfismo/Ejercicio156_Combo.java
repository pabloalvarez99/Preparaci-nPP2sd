package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 156: COMBOS Y PRODUCTOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Productos individuales y combos con precio y descuento.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Vendible con:
 *    - String getNombre()
 *    - double getPrecioBase()
 *    - double getPrecioFinal()
 *
 * 2. Crear implementaciones:
 *    - ProductoSimple: nombre, precioBase, getPrecioFinal() = precioBase
 *    - Combo: nombre, ArrayList<Vendible> items, porcentajeDescuento
 *      getPrecioBase() = suma getPrecioBase() de items
 *      getPrecioFinal() = getPrecioBase() * (1 - porcentajeDescuento/100)
 *    - ProductoConDescuento: producto base, porcentaje, getPrecioFinal() = base * (1 - %/100)
 *
 * 3. Crear clase Carrito con:
 *    - ArrayList<Vendible> items
 *    - agregar(Vendible v)
 *    - getTotal(): suma getPrecioFinal()
 *    - getCantidadCombos(): cuenta solo Combo
 *    - getMayorAhorro(): item donde (getPrecioBase()-getPrecioFinal()) es máximo
 *
 * 4. En el main:
 *    - Carrito con 2 productos, 1 combo (3 productos dentro)
 *
 * SALIDA ESPERADA:
 * === CARRITO ===
 * Items: 3 (1 combo con 3 productos)
 * Total: $12,500
 * Mayor ahorro: Combo Familiar ($2,000)
 */

public class Ejercicio156_Combo {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Vendible e implementaciones (ProductoSimple, Combo, ProductoConDescuento)

// TODO: Crear clase Carrito
