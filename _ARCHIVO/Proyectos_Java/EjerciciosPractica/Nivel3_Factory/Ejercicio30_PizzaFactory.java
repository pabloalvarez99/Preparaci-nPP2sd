package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 30: PIZZA FACTORY CON COMPOSICIÓN
 * ============================================
 *
 * OBJETIVO: Factory que crea objetos complejos con composición.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Ingrediente con:
 *    - Atributos: nombre, costo, esVegetariano, calorias
 *    - toString()
 *
 * 2. Crear clase Pizza con:
 *    - Atributos: nombre, tamaño ("pequeña", "mediana", "grande"),
 *                 ArrayList<Ingrediente> ingredientes, precioBase
 *    - getPrecioTotal(): precioBase + suma costos ingredientes
 *                        * multiplicador tamaño (1.0, 1.5, 2.0)
 *    - getCaloriasTotales(): suma calorías
 *    - esVegetariana(): true si todos ingredientes son vegetarianos
 *    - toString(): descripción completa
 *
 * 3. Crear clase PizzaFactory con:
 *    - Ingredientes predefinidos (constantes o mapa):
 *      * Queso: $1.50, vegetariano, 100 cal
 *      * Pepperoni: $2.00, no vegetariano, 150 cal
 *      * Jamón: $1.80, no vegetariano, 120 cal
 *      * Piña: $1.00, vegetariano, 50 cal
 *      * Champiñones: $1.20, vegetariano, 30 cal
 *      * Aceitunas: $0.80, vegetariano, 40 cal
 *      * Tocino: $2.50, no vegetariano, 200 cal
 *      * Pimiento: $0.90, vegetariano, 25 cal
 *      * Cebolla: $0.60, vegetariano, 20 cal
 *      * Salchicha: $1.70, no vegetariano, 180 cal
 *
 *    Métodos:
 *    - crearPizzaPersonalizada(String nombre, String tamaño, String[] ingredientes)
 *    - crearPizzaPredefinida(String tipo, String tamaño):
 *
 *      Tipos predefinidos:
 *      * "margarita": Queso (doble)
 *      * "pepperoni": Queso, Pepperoni
 *      * "hawaiana": Queso, Jamón, Piña
 *      * "vegetariana": Queso, Champiñones, Pimiento, Aceitunas, Cebolla
 *      * "suprema": Queso, Pepperoni, Jamón, Champiñones, Pimiento, Cebolla
 *      * "carnes": Queso, Pepperoni, Jamón, Tocino, Salchicha
 *      * "mexicana": Queso, Jalapeño, Chorizo, Pimiento, Cebolla
 *
 * 4. Crear clase Pizzeria con:
 *    - ArrayList<Pizza> pedidoActual
 *    - PizzaFactory factory
 *    - agregarPizza(String tipo, String tamaño)
 *    - agregarPizzaPersonalizada(String nombre, String tamaño, String[] ingredientes)
 *    - getSubtotal(): double
 *    - getImpuesto(): subtotal * 0.16
 *    - getTotal(): subtotal + impuesto
 *    - imprimirTicket()
 *    - getCaloriasPedido(): int
 *    - tieneOpcionVegetariana(): boolean
 *
 * 5. En el main:
 *    - Crear pedido con varias pizzas predefinidas
 *    - Agregar una pizza personalizada
 *    - Imprimir ticket completo
 *
 * SALIDA ESPERADA:
 * === PIZZERÍA FACTORY ===
 *
 * Agregando: Pepperoni Grande
 * -> Ingredientes: Queso, Pepperoni
 * -> Precio: $21.00
 *
 * Agregando: Hawaiana Mediana
 * -> Ingredientes: Queso, Jamón, Piña
 * -> Precio: $12.45
 *
 * Agregando: Vegetariana Pequeña
 * -> Ingredientes: Queso, Champiñones, Pimiento, Aceitunas, Cebolla
 * -> Precio: $9.00
 * -> 🌿 Opción Vegetariana
 *
 * Agregando: Pizza Personalizada "La Especial" Grande
 * -> Ingredientes: Queso, Tocino, Champiñones, Piña
 * -> Precio: $22.40
 *
 * ========================================
 *           TICKET DE COMPRA
 * ========================================
 *
 * 1. Pepperoni (Grande)
 *    Queso, Pepperoni
 *    Calorías: 350              $21.00
 *
 * 2. Hawaiana (Mediana)
 *    Queso, Jamón, Piña
 *    Calorías: 270              $12.45
 *
 * 3. Vegetariana (Pequeña) 🌿
 *    Queso, Champiñones, Pimiento,
 *    Aceitunas, Cebolla
 *    Calorías: 215              $9.00
 *
 * 4. La Especial (Grande)
 *    Queso, Tocino, Champiñones, Piña
 *    Calorías: 380              $22.40
 *
 * ----------------------------------------
 * Subtotal:                     $64.85
 * IVA (16%):                    $10.38
 * ----------------------------------------
 * TOTAL:                        $75.23
 *
 * Calorías totales: 1,215 kcal
 * Opciones vegetarianas: 1
 *
 * ¡Gracias por su compra!
 * ========================================
 */

public class Ejercicio30_PizzaFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Ingrediente

// TODO: Crear clase Pizza

// TODO: Crear clase PizzaFactory

// TODO: Crear clase Pizzeria
