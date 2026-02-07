package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 101: ALIMENTOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Colección polimórfica con calorías y nutrientes.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Alimento con:
 *    - nombre, pesoGramos, caloriasPor100g
 *    - Método abstracto String getCategoria()
 *    - Método concreto getCaloriasTotales(): (pesoGramos/100) * caloriasPor100g
 *    - Método abstracto boolean esVegano()
 *
 * 2. Crear subclases:
 *    - Fruta: temporada, esVegano() true, getCategoria() "Fruta"
 *    - Carne: tipo (vacío/pollo/cerdo), esVegano() false, getCategoria() "Proteína"
 *    - Lacteo: porcentajeGrasa, esVegano() false (o true si especificar), getCategoria() "Lácteo"
 *    - Cereal: integral (boolean), esVegano() true, getCategoria() "Cereal"
 *    - Legumbre: esVegano() true, getCategoria() "Legumbre"
 *
 * 3. Crear clase Despensa con:
 *    - ArrayList<Alimento> alimentos
 *    - agregar(Alimento a)
 *    - getCaloriasTotales(): suma de getCaloriasTotales()
 *    - getPorCategoria(String cat): ArrayList
 *    - getVeganos(): ArrayList (esVegano() true)
 *    - getAlimentoMasCalorico(): mayor getCaloriasTotales()
 *    - getResumenNutricional(): calorías totales y conteo por categoría
 *
 * 4. En el main:
 *    - Crear despensa con 2 frutas, 1 carne, 2 lácteos, 1 cereal
 *    - Mostrar calorías totales
 *    - Listar veganos
 *    - Alimento más calórico
 *
 * SALIDA ESPERADA:
 * === DESPENSA ===
 * Calorías totales: 1,250
 * Veganos: 3 (Manzana, Banana, Avena)
 * Por categoría: Fruta 2 | Proteína 1 | Lácteo 2 | Cereal 1
 * Más calórico: Queso (450 cal)
 */

public class Ejercicio101_Alimento {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Alimento y subclases

// TODO: Crear clase Despensa
