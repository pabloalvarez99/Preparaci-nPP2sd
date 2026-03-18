/*
 * ========================================
 * EJERCICIO 2: Variables y Tipos de Datos
 * DIFICULTAD: (Basico)
 * ========================================
 *
 * OBJETIVO:
 * Practicar la declaracion de variables y la diferencia entre tipos primitivos
 * y tipos de referencia (String).
 *
 * INSTRUCCIONES:
 * 1. Declara variables de tipo int, double, String, boolean y char
 * 2. Asigna valores que representen datos de una persona
 * 3. Imprime una ficha con todos los datos
 *
 * SALIDA ESPERADA:
 * === FICHA PERSONAL ===
 * Nombre: Pablo
 * Edad: 26
 * Altura: 1.75
 * Inicial: P
 * Estudiante: true
 */

public class Ejercicio02_solucion {
    public static void main(String[] args) {
        // Declaracion de variables con diferentes tipos
        String nombre = "Pablo";
        int edad = 26;
        double altura = 1.75;
        char inicial = 'P';
        boolean esEstudiante = true;

        // Imprimir la ficha
        System.out.println("=== FICHA PERSONAL ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);
        System.out.println("Inicial: " + inicial);
        System.out.println("Estudiante: " + esEstudiante);
    }
}

/*
 * NOTAS:
 * - String usa comillas dobles: "texto"
 * - char usa comillas simples: 'A'
 * - boolean solo puede ser true o false
 * - double almacena decimales, int solo enteros
 * - Java es fuertemente tipado: debes declarar el tipo de cada variable
 */
