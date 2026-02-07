package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 86: COMIDA FACTORY
 * ============================================
 *
 * OBJETIVO: Factory que crea platos desde código o línea de texto.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Comida con:
 *    - String getNombre()
 *    - double getPrecio()
 *    - int getCalorias()
 *    - String getCategoria() // "Entrada", "Principal", "Postre", "Bebida"
 *    - String getDescripcion()
 *
 * 2. Crear clases que implementan Comida:
 *    - Ensalada: ingredientes, precio, calorias
 *    - Carne: tipo (vacío/pollo/cerdo), pesoGramos, precio, calorias
 *    - Pasta: tipo (spaghetti/ravioli), salsa, precio, calorias
 *    - Postre: nombre, precio, calorias
 *    - Bebida: nombre, tamanio (ml), precio, calorias
 *
 * 3. Crear ComidaFactory con:
 *
 *    public static Comida crear(String codigo, String nombre, double precio, String... extras)
 *
 *    Códigos: "ENS" -> Ensalada, "CRN" -> Carne, "PST" -> Pasta,
 *             "POST" -> Postre, "BEB" -> Bebida
 *    extras según tipo (ingredientes, tipo carne, etc.)
 *
 * 4. Crear método:
 *    public static Comida crearDesdeLinea(String linea)
 *    Formato: "codigo|nombre|precio|calorias|extras..."
 *
 * 5. En el main:
 *    - Crear menú con factory usando códigos
 *    - Crear desde líneas: "ENS|Cesár|3500|200|Lechuga,croutons"
 *    - ArrayList con 5 platos, mostrar precio total y calorías totales
 *
 * SALIDA ESPERADA:
 * === MENÚ CREADO CON FACTORY ===
 * Ensalada Cesár - $3500 - 200 cal - Entrada
 * Carne Vacío 300g - $8500 - 450 cal - Principal
 * ...
 * Total platos: 5 | Precio total: $22,000 | Calorías: 1,850
 */

public class Ejercicio86_ComidaFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Comida e implementaciones

// TODO: Crear ComidaFactory (crear y crearDesdeLinea)
