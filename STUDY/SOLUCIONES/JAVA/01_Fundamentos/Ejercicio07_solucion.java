/*
 * ========================================
 * EJERCICIO 7: Loops - for y while
 * DIFICULTAD: (Basico)
 * ========================================
 *
 * OBJETIVO:
 * Practicar loops for y while para repetir acciones.
 *
 * INSTRUCCIONES:
 * 1. Usa un for para imprimir los numeros del 1 al 5
 * 2. Usa un while para sumar los numeros del 1 al 10
 * 3. Usa un for para imprimir la tabla de multiplicar del 3 (del 1 al 5)
 *
 * SALIDA ESPERADA:
 * === CONTEO ===
 * 1 2 3 4 5
 * === SUMA 1 a 10 ===
 * Suma total: 55
 * === TABLA DEL 3 ===
 * 3 x 1 = 3
 * 3 x 2 = 6
 * 3 x 3 = 9
 * 3 x 4 = 12
 * 3 x 5 = 15
 */

public class Ejercicio07_solucion {
    public static void main(String[] args) {
        // 1. for loop: imprimir numeros del 1 al 5
        System.out.println("=== CONTEO ===");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); // Salto de linea al final

        // 2. while loop: sumar numeros del 1 al 10
        System.out.println("=== SUMA 1 a 10 ===");
        int suma = 0;
        int j = 1;
        while (j <= 10) {
            suma += j;  // suma = suma + j
            j++;
        }
        System.out.println("Suma total: " + suma);

        // 3. for loop: tabla de multiplicar del 3
        System.out.println("=== TABLA DEL 3 ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("3 x " + i + " = " + (3 * i));
        }
    }
}

/*
 * NOTAS:
 * - for se usa cuando sabes cuantas veces iterar
 * - while se usa cuando la condicion de parada depende de algo variable
 * - i++ es equivalente a i = i + 1
 * - suma += j es equivalente a suma = suma + j
 * - Cuidado con loops infinitos: asegurate de que la condicion eventualmente sea false
 */
