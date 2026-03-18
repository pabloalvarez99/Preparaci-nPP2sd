public class Ejercicio22_solucion {

    // --- Clase Recursividad ---
    static class Recursividad {

        // a) Factorial con traza
        public static long factorial(int n) {
            if (n <= 1) {
                System.out.println("factorial(" + n + ") = 1 (caso base)");
                return 1;
            }
            System.out.println("factorial(" + n + ") = " + n + " x factorial(" + (n - 1) + ")");
            return n * factorial(n - 1);
        }

        // b) Fibonacci con contador de llamadas
        private static int llamadasFibonacci;

        public static int fibonacci(int n) {
            llamadasFibonacci++;
            if (n == 0) return 0;
            if (n == 1) return 1;
            return fibonacci(n - 1) + fibonacci(n - 2);
        }

        public static int getLlamadasFibonacci() {
            return llamadasFibonacci;
        }

        public static void resetLlamadasFibonacci() {
            llamadasFibonacci = 0;
        }

        // c) Suma de digitos
        public static int sumaDigitos(int numero) {
            if (numero < 0) numero = -numero;
            if (numero < 10) return numero;
            return (numero % 10) + sumaDigitos(numero / 10);
        }

        // d) Potencia
        public static long potencia(int base, int exponente) {
            if (exponente == 0) return 1;
            return base * potencia(base, exponente - 1);
        }

        // e) Contar digitos
        public static int contarDigitos(int numero) {
            if (numero < 0) numero = -numero;
            if (numero < 10) return 1;
            return 1 + contarDigitos(numero / 10);
        }

        // f) Invertir numero
        public static int invertirNumero(int numero, int invertido) {
            if (numero == 0) return invertido;
            return invertirNumero(numero / 10, invertido * 10 + numero % 10);
        }

        // Factorial iterativo para comparacion
        public static long factorialIterativo(int n) {
            long resultado = 1;
            for (int i = 2; i <= n; i++) {
                resultado *= i;
            }
            return resultado;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== RECURSIVIDAD EN JAVA ===\n");

        // === FACTORIAL ===
        System.out.println("=== FACTORIAL ===");
        long resultado = Recursividad.factorial(5);
        System.out.println("Resultado: 5! = " + resultado);
        System.out.println();

        System.out.println("factorial(0) = " + Recursividad.factorial(0));
        System.out.println();

        // === FIBONACCI ===
        System.out.println("=== FIBONACCI ===");
        Recursividad.resetLlamadasFibonacci();
        int fib7 = Recursividad.fibonacci(7);
        System.out.println("Fibonacci(7) = " + fib7);
        System.out.println("Total de llamadas recursivas: " + Recursividad.getLlamadasFibonacci());
        System.out.println();

        System.out.println("Primeros 10 numeros de Fibonacci:");
        for (int i = 0; i <= 9; i++) {
            Recursividad.resetLlamadasFibonacci();
            System.out.print("Fibonacci(" + i + ") = " + Recursividad.fibonacci(i) + "  ");
        }
        System.out.println("\n");

        // === SUMA DE DIGITOS ===
        System.out.println("=== SUMA DE DIGITOS ===");
        System.out.println("Suma de digitos de 1234 = " + Recursividad.sumaDigitos(1234));
        System.out.println("Suma de digitos de 9999 = " + Recursividad.sumaDigitos(9999));
        System.out.println("Suma de digitos de 100 = " + Recursividad.sumaDigitos(100));
        System.out.println();

        // === POTENCIA ===
        System.out.println("=== POTENCIA ===");
        System.out.println("2^8 = " + Recursividad.potencia(2, 8));
        System.out.println("3^4 = " + Recursividad.potencia(3, 4));
        System.out.println("5^0 = " + Recursividad.potencia(5, 0));
        System.out.println();

        // === CONTAR DIGITOS ===
        System.out.println("=== CONTAR DIGITOS ===");
        System.out.println("12345 tiene " + Recursividad.contarDigitos(12345) + " digitos");
        System.out.println("7 tiene " + Recursividad.contarDigitos(7) + " digitos");
        System.out.println("1000000 tiene " + Recursividad.contarDigitos(1000000) + " digitos");
        System.out.println();

        // === INVERTIR NUMERO ===
        System.out.println("=== INVERTIR NUMERO ===");
        System.out.println("1234 invertido = " + Recursividad.invertirNumero(1234, 0));
        System.out.println("5678 invertido = " + Recursividad.invertirNumero(5678, 0));
        System.out.println("100 invertido = " + Recursividad.invertirNumero(100, 0));
        System.out.println();

        // === COMPARACION: RECURSIVO VS ITERATIVO ===
        System.out.println("=== COMPARACION: RECURSIVO VS ITERATIVO ===");
        System.out.println("Factorial recursivo de 10: " + Recursividad.factorial(10));
        System.out.println("Factorial iterativo de 10: " + Recursividad.factorialIterativo(10));
    }
}
