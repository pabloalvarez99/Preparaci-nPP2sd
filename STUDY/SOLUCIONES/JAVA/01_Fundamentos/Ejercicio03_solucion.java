/*
 * ========================================
 * EJERCICIO 3: Operadores Aritmeticos y Comparacion
 * DIFICULTAD: (Basico)
 * ========================================
 *
 * OBJETIVO:
 * Practicar operadores aritmeticos (+, -, *, /, %) y de comparacion
 * (==, !=, >, <, >=, <=).
 *
 * INSTRUCCIONES:
 * 1. Declara dos variables int: a = 17, b = 5
 * 2. Imprime el resultado de cada operacion aritmetica
 * 3. Imprime el resultado de cada comparacion
 *
 * SALIDA ESPERADA:
 * === ARITMETICA ===
 * 17 + 5 = 22
 * 17 - 5 = 12
 * 17 * 5 = 85
 * 17 / 5 = 3
 * 17 % 5 = 2
 * === COMPARACION ===
 * 17 == 5 -> false
 * 17 != 5 -> true
 * 17 > 5 -> true
 * 17 < 5 -> false
 */

public class Ejercicio03_solucion {
    public static void main(String[] args) {
        int a = 17;
        int b = 5;

        // Operaciones aritmeticas
        System.out.println("=== ARITMETICA ===");
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));
        System.out.println(a + " / " + b + " = " + (a / b));
        System.out.println(a + " % " + b + " = " + (a % b));

        // Comparaciones
        System.out.println("=== COMPARACION ===");
        System.out.println(a + " == " + b + " -> " + (a == b));
        System.out.println(a + " != " + b + " -> " + (a != b));
        System.out.println(a + " > " + b + " -> " + (a > b));
        System.out.println(a + " < " + b + " -> " + (a < b));
    }
}

/*
 * NOTAS:
 * - Division entre enteros (int/int) da resultado entero: 17/5 = 3, no 3.4
 * - Para obtener decimal: (double) a / b -> 3.4
 * - El operador % (modulo) da el resto de la division: 17 % 5 = 2
 * - Los parentesis en (a + b) son necesarios para que no concatene como String
 */
