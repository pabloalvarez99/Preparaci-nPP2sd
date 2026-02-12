package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 201: VISITOR DE INVENTARIO (ITEMS)
 * ============================================
 *
 * OBJETIVO: Visitor para ítems de inventario por categoría.
 *
 * INSTRUCCIONES:
 * 1. Crear interface InventarioVisitor con:
 *    - void visit(ItemConsumible i)
 *    - void visit(ItemEquipable i)
 *    - void visit(ItemClave i)
 *
 * 2. Crear clase abstracta Item con:
 *    - id, nombre, peso, cantidad
 *    - accept(InventarioVisitor v)
 *    - Método abstracto double getValor()
 *    - Método abstracto String getCategoria()
 *
 * 3. Crear subclases:
 *    - ItemConsumible: efecto, getValor() precio de venta
 *    - ItemEquipable: slot (cabeza/pecho/etc), getValor()
 *    - ItemClave: getValor() 0 (no vendible)
 *
 * 4. Crear VisitorValorTotal: suma getValor() * cantidad
 * 5. Crear VisitorPesoTotal: suma peso * cantidad
 * 6. Crear VisitorConteoPorCategoria
 * 7. Crear VisitorItemMasValioso
 *
 * 8. En el main:
 *    - Inventario con 3 consumibles, 2 equipables, 1 clave
 *
 * SALIDA ESPERADA:
 * === INVENTARIO ===
 * Valor total: $15,000
 * Peso total: 12.5 kg
 * Por categoría: Consumible 3 | Equipable 2 | Clave 1
 * Más valioso: Espada (+500 ataque) - $8,000
 */

public class Ejercicio201_InventarioVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface InventarioVisitor y clase abstracta Item + subclases

// TODO: Crear visitors valor total, peso, conteo, más valioso
