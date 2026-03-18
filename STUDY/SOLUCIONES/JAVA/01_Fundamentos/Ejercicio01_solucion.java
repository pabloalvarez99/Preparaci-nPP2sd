/*
 * ========================================
 * EJERCICIO 1: Hello World y Tipos Primitivos
 * DIFICULTAD: (Basico)
 * ========================================
 *
 * OBJETIVO:
 * Familiarizarte con System.out.println y los tipos primitivos de Java.
 *
 * INSTRUCCIONES:
 * 1. Imprime "Hola, mundo!" en consola
 * 2. Declara una variable de cada tipo primitivo: int, double, boolean, char
 * 3. Imprime cada variable con una descripcion
 *
 * SALIDA ESPERADA:
 * Hola, mundo!
 * Entero: 42
 * Decimal: 3.14
 * Booleano: true
 * Caracter: A
 */

public class Ejercicio01_solucion {
    public static void main(String[] args) {
        // 1. Imprimir "Hola, mundo!"
        System.out.println("Hola, mundo!");

        // 2. Declarar variables de cada tipo primitivo
        int entero = 42;
        double decimal = 3.14;
        boolean booleano = true;
        char caracter = 'A';

        // 3. Imprimir cada variable
        System.out.println("Entero: " + entero);
        System.out.println("Decimal: " + decimal);
        System.out.println("Booleano: " + booleano);
        System.out.println("Caracter: " + caracter);
    }
}

/*
 * NOTAS:
 * - System.out.println() imprime y salta de linea
 * - System.out.print() imprime sin saltar de linea
 * - El operador + concatena Strings con otros tipos automaticamente
 * - Los tipos primitivos (int, double, boolean, char) se guardan directamente en memoria
 * - String NO es primitivo, es un tipo de referencia (clase)
 */
