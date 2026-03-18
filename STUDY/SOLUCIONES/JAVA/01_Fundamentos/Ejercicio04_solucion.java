/*
 * ========================================
 * EJERCICIO 4: Scanner - Entrada de Datos
 * DIFICULTAD: (Basico)
 * ========================================
 *
 * OBJETIVO:
 * Aprender a leer datos del usuario usando la clase Scanner.
 *
 * INSTRUCCIONES:
 * 1. Importa java.util.Scanner
 * 2. Pide al usuario su nombre, edad y nota (double)
 * 3. Imprime un resumen con los datos ingresados
 * 4. Cierra el Scanner al final
 *
 * SALIDA ESPERADA:
 * Ingrese su nombre: Ana
 * Ingrese su edad: 20
 * Ingrese su nota: 5.8
 * === RESUMEN ===
 * Nombre: Ana
 * Edad: 20
 * Nota: 5.8
 */

import java.util.Scanner;

public class Ejercicio04_solucion {
    public static void main(String[] args) {
        // Crear Scanner para leer desde teclado
        Scanner scanner = new Scanner(System.in);

        // Leer nombre
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();

        // Leer edad
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();

        // Leer nota
        System.out.print("Ingrese su nota: ");
        double nota = scanner.nextDouble();

        // Imprimir resumen
        System.out.println("=== RESUMEN ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Nota: " + nota);

        // Cerrar Scanner
        scanner.close();
    }
}

/*
 * NOTAS:
 * - scanner.nextLine() lee una linea completa de texto
 * - scanner.nextInt() lee un entero
 * - scanner.nextDouble() lee un decimal
 * - CUIDADO: despues de nextInt() o nextDouble(), nextLine() lee una linea vacia.
 *   Solucion: agregar un scanner.nextLine() extra para consumir el salto de linea.
 * - Siempre cierra el Scanner con scanner.close() al terminar
 */
