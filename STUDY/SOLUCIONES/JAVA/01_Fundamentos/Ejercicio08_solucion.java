/*
 * ========================================
 * EJERCICIO 8: Arrays Basicos
 * DIFICULTAD: (Basico)
 * ========================================
 *
 * OBJETIVO:
 * Aprender a declarar, inicializar y recorrer arrays en Java.
 *
 * INSTRUCCIONES:
 * 1. Declara un array de 5 enteros: {10, 25, 8, 42, 15}
 * 2. Recorre el array con un for clasico e imprime cada elemento
 * 3. Calcula y muestra la suma y el promedio
 * 4. Encuentra el valor maximo
 *
 * SALIDA ESPERADA:
 * Elementos: 10 25 8 42 15
 * Suma: 100
 * Promedio: 20.0
 * Maximo: 42
 */

public class Ejercicio08_solucion {
    public static void main(String[] args) {
        // 1. Declarar e inicializar el array
        int[] numeros = {10, 25, 8, 42, 15};

        // 2. Imprimir elementos
        System.out.print("Elementos: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // 3. Calcular suma y promedio
        int suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }
        double promedio = (double) suma / numeros.length;

        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);

        // 4. Encontrar el maximo
        int maximo = numeros[0]; // Empezar con el primer elemento
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maximo) {
                maximo = numeros[i];
            }
        }
        System.out.println("Maximo: " + maximo);
    }
}

/*
 * NOTAS:
 * - Los arrays en Java empiezan en indice 0
 * - numeros.length da el tamano del array (5 en este caso)
 * - (double) suma hace un cast para obtener division decimal
 * - Para el maximo, inicializa con el primer elemento, no con 0
 *   (podria haber numeros negativos)
 */
