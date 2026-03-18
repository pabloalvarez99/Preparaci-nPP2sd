/*
 * ========================================
 * EJERCICIO 9: Metodos Estaticos Simples
 * DIFICULTAD: (Basico)
 * ========================================
 *
 * OBJETIVO:
 * Aprender a crear y llamar metodos estaticos con parametros y retorno.
 *
 * INSTRUCCIONES:
 * 1. Crea un metodo "saludar(String nombre)" que imprima un saludo
 * 2. Crea un metodo "sumar(int a, int b)" que retorne la suma
 * 3. Crea un metodo "esPar(int n)" que retorne true si n es par
 * 4. Llama a los tres metodos desde main
 *
 * SALIDA ESPERADA:
 * Hola, Pablo!
 * 5 + 3 = 8
 * 4 es par? true
 * 7 es par? false
 */

public class Ejercicio09_solucion {

    // Metodo void: no retorna nada, solo imprime
    public static void saludar(String nombre) {
        System.out.println("Hola, " + nombre + "!");
    }

    // Metodo con retorno int: recibe dos parametros y retorna la suma
    public static int sumar(int a, int b) {
        return a + b;
    }

    // Metodo con retorno boolean: retorna true si el numero es par
    public static boolean esPar(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        // Llamar a saludar
        saludar("Pablo");

        // Llamar a sumar e imprimir resultado
        int resultado = sumar(5, 3);
        System.out.println("5 + 3 = " + resultado);

        // Llamar a esPar
        System.out.println("4 es par? " + esPar(4));
        System.out.println("7 es par? " + esPar(7));
    }
}

/*
 * NOTAS:
 * - Los metodos deben ser static para llamarlos desde main (que es static)
 * - void = no retorna nada. int/boolean/String = retorna ese tipo
 * - n % 2 == 0 es la forma clasica de verificar si un numero es par
 * - Los metodos se definen DENTRO de la clase pero FUERA del main
 * - Puedes llamar metodos static directamente por su nombre dentro de la misma clase
 */
