package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 170: CLASE RANGO (INTERVALO)
 * ============================================
 *
 * OBJETIVO: Representar un intervalo [min, max] con validaciones.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Rango con atributos PRIVADOS:
 *    - minimo (double), maximo (double)
 *
 * 2. Implementar:
 *    - Constructor(minimo, maximo): validar minimo <= maximo
 *    - Getters
 *    - contiene(double valor): true si valor >= min y valor <= max
 *    - getLongitud(): maximo - minimo
 *    - solapaCon(Rango otro): true si hay intersección
 *    - interseccion(Rango otro): retorna nuevo Rango (intervalo común) o null si no solapan
 *    - union(Rango otro): retorna nuevo Rango (min de mins, max de maxs) si solapan o son adyacentes
 *    - desplazar(double delta): retorna nuevo Rango(min+delta, max+delta)
 *    - toString(): "[min, max]"
 *
 * 3. En el main:
 *    - Rango [0, 10] y [5, 15]: intersección [5, 10], union [0, 15]
 *
 * SALIDA ESPERADA:
 * [0, 10] ∩ [5, 15] = [5.0, 10.0]
 * [0, 10] ∪ [5, 15] = [0.0, 15.0]
 * ¿Contiene 7? true
 */

public class Ejercicio170_Rango {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Rango
