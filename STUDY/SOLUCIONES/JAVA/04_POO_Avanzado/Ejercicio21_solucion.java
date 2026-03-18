import java.util.Arrays;

public class Ejercicio21_solucion {

    // --- Clase AlgoritmosOrdenamiento ---
    static class AlgoritmosOrdenamiento {

        public static void intercambiar(int[] array, int i, int j) {
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }

        public static void imprimirArray(int[] array) {
            System.out.print("[");
            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i]);
                if (i < array.length - 1) System.out.print(", ");
            }
            System.out.println("]");
        }

        public static int[] copiarArray(int[] original) {
            int[] copia = new int[original.length];
            for (int i = 0; i < original.length; i++) {
                copia[i] = original[i];
            }
            return copia;
        }

        public static int bubbleSort(int[] array) {
            int n = array.length;
            int intercambios = 0;
            int pasada = 0;

            for (int i = 0; i < n - 1; i++) {
                boolean huboIntercambio = false;
                for (int j = 0; j < n - 1 - i; j++) {
                    if (array[j] > array[j + 1]) {
                        intercambiar(array, j, j + 1);
                        intercambios++;
                        huboIntercambio = true;
                    }
                }
                pasada++;
                System.out.print("Pasada " + pasada + ": ");
                imprimirArray(array);

                // Optimizacion: si no hubo intercambios, ya esta ordenado
                if (!huboIntercambio) {
                    break;
                }
            }

            System.out.print("Array ordenado: ");
            imprimirArray(array);
            System.out.println("Total de intercambios: " + intercambios);
            return intercambios;
        }

        public static int selectionSort(int[] array) {
            int n = array.length;
            int intercambios = 0;

            for (int i = 0; i < n - 1; i++) {
                int minIdx = i;
                for (int j = i + 1; j < n; j++) {
                    if (array[j] < array[minIdx]) {
                        minIdx = j;
                    }
                }
                if (minIdx != i) {
                    intercambiar(array, i, minIdx);
                    intercambios++;
                }
                System.out.print("Paso " + (i + 1) + " - Minimo encontrado: " + array[i] + " -> ");
                imprimirArray(array);
            }

            System.out.print("Array ordenado: ");
            imprimirArray(array);
            System.out.println("Total de intercambios: " + intercambios);
            return intercambios;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== ALGORITMOS DE ORDENAMIENTO ===\n");

        int[] original = {64, 34, 25, 12, 22, 11, 90};

        System.out.print("Array original: ");
        AlgoritmosOrdenamiento.imprimirArray(original);

        // Bubble Sort
        System.out.println("\n=== BUBBLE SORT ===");
        int[] copiaBubble = AlgoritmosOrdenamiento.copiarArray(original);
        int intercambiosBubble = AlgoritmosOrdenamiento.bubbleSort(copiaBubble);

        // Selection Sort
        System.out.println("\n=== SELECTION SORT ===");
        int[] copiaSelection = AlgoritmosOrdenamiento.copiarArray(original);
        int intercambiosSelection = AlgoritmosOrdenamiento.selectionSort(copiaSelection);

        // Comparacion
        System.out.println("\n=== COMPARACION ===");
        System.out.println("Bubble Sort intercambios: " + intercambiosBubble);
        System.out.println("Selection Sort intercambios: " + intercambiosSelection);

        // Prueba con array ya ordenado
        System.out.println("\n=== PRUEBA: ARRAY YA ORDENADO ===");
        int[] ordenado = {1, 2, 3, 4, 5, 6, 7};
        System.out.print("Array: ");
        AlgoritmosOrdenamiento.imprimirArray(ordenado);
        System.out.println("\nBubble Sort:");
        int[] copiaOrdenado1 = AlgoritmosOrdenamiento.copiarArray(ordenado);
        AlgoritmosOrdenamiento.bubbleSort(copiaOrdenado1);
        System.out.println("\nSelection Sort:");
        int[] copiaOrdenado2 = AlgoritmosOrdenamiento.copiarArray(ordenado);
        AlgoritmosOrdenamiento.selectionSort(copiaOrdenado2);

        // Prueba con array en orden inverso
        System.out.println("\n=== PRUEBA: ARRAY EN ORDEN INVERSO ===");
        int[] inverso = {7, 6, 5, 4, 3, 2, 1};
        System.out.print("Array: ");
        AlgoritmosOrdenamiento.imprimirArray(inverso);
        System.out.println("\nBubble Sort:");
        int[] copiaInverso1 = AlgoritmosOrdenamiento.copiarArray(inverso);
        AlgoritmosOrdenamiento.bubbleSort(copiaInverso1);
        System.out.println("\nSelection Sort:");
        int[] copiaInverso2 = AlgoritmosOrdenamiento.copiarArray(inverso);
        AlgoritmosOrdenamiento.selectionSort(copiaInverso2);
    }
}
