import java.util.Arrays;
import java.util.Random;

public class Ejercicio26_solucion {

    private static int comparacionesMerge = 0;
    private static int comparacionesBubble = 0;

    // --- MergeSort ---

    public static void mergeSort(int[] array, int izquierda, int derecha, boolean mostrar) {
        if (izquierda < derecha) {
            if (mostrar) {
                System.out.print("Dividiendo: ");
                imprimirSubArray(array, izquierda, derecha);
            }

            int medio = (izquierda + derecha) / 2;

            mergeSort(array, izquierda, medio, mostrar);
            mergeSort(array, medio + 1, derecha, mostrar);

            merge(array, izquierda, medio, derecha, mostrar);
        }
    }

    public static void merge(int[] array, int izq, int medio, int der, boolean mostrar) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;

        int[] izqArr = new int[n1];
        int[] derArr = new int[n2];

        for (int i = 0; i < n1; i++) {
            izqArr[i] = array[izq + i];
        }
        for (int j = 0; j < n2; j++) {
            derArr[j] = array[medio + 1 + j];
        }

        int i = 0, j = 0, k = izq;

        while (i < n1 && j < n2) {
            comparacionesMerge++;
            if (izqArr[i] <= derArr[j]) {
                array[k] = izqArr[i];
                i++;
            } else {
                array[k] = derArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            array[k] = izqArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            array[k] = derArr[j];
            j++;
            k++;
        }

        if (mostrar) {
            System.out.print("Combinando: ");
            imprimirSubArray(array, izq, der);
        }
    }

    // --- BubbleSort para comparacion ---

    public static void bubbleSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparacionesBubble++;
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) break;
        }
    }

    // --- Metodos auxiliares ---

    public static void imprimirArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    public static void imprimirSubArray(int[] array, int desde, int hasta) {
        System.out.print("[");
        for (int i = desde; i <= hasta; i++) {
            System.out.print(array[i]);
            if (i < hasta) System.out.print(", ");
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

    public static void main(String[] args) {
        System.out.println("=== MERGESORT - ALGORITMO O(n log n) ===\n");

        int[] original = {38, 27, 43, 3, 9, 82, 10};

        System.out.print("Array original: ");
        imprimirArray(original);
        System.out.println();

        // === PROCESO DE DIVISION ===
        System.out.println("=== PROCESO DE DIVISION ===");
        int[] copia1 = copiarArray(original);
        comparacionesMerge = 0;
        mergeSort(copia1, 0, copia1.length - 1, true);
        System.out.println();

        System.out.print("Array ordenado: ");
        imprimirArray(copia1);
        System.out.println();

        // === COMPARACION: MERGESORT VS BUBBLESORT ===
        System.out.println("=== COMPARACION: MERGESORT VS BUBBLESORT ===");
        int tamano = 1000;
        System.out.println("Array grande (" + tamano + " elementos aleatorios)\n");

        Random random = new Random(42);
        int[] arrayGrande = new int[tamano];
        for (int i = 0; i < tamano; i++) {
            arrayGrande[i] = random.nextInt(10000);
        }

        // BubbleSort
        int[] copiaBubble = copiarArray(arrayGrande);
        comparacionesBubble = 0;
        long inicioBubble = System.currentTimeMillis();
        bubbleSort(copiaBubble);
        long tiempoBubble = System.currentTimeMillis() - inicioBubble;

        System.out.println("BubbleSort:");
        System.out.println("- Tiempo: " + tiempoBubble + " ms");
        System.out.println("- Comparaciones: " + comparacionesBubble);
        System.out.println();

        // MergeSort
        int[] copiaMerge = copiarArray(arrayGrande);
        comparacionesMerge = 0;
        long inicioMerge = System.currentTimeMillis();
        mergeSort(copiaMerge, 0, copiaMerge.length - 1, false);
        long tiempoMerge = System.currentTimeMillis() - inicioMerge;

        System.out.println("MergeSort:");
        System.out.println("- Tiempo: " + tiempoMerge + " ms");
        System.out.println("- Comparaciones: " + comparacionesMerge);

        if (tiempoMerge > 0) {
            System.out.printf("- %.1fx mas rapido en tiempo\n", (double) tiempoBubble / tiempoMerge);
        }
        if (comparacionesMerge > 0) {
            System.out.printf("- %.1fx menos comparaciones\n", (double) comparacionesBubble / comparacionesMerge);
        }
    }
}
