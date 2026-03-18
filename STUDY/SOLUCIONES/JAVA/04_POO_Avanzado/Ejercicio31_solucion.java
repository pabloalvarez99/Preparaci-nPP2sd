/*
 * EJERCICIO 31 - SOLUCION: QuickSort - Algoritmo de Ordenamiento Eficiente
 *
 * Implementa:
 * 1. QuickSort con particion Lomuto
 * 2. Visualizacion paso a paso
 * 3. Comparacion de rendimiento con BubbleSort, SelectionSort, MergeSort
 * 4. Varios casos: aleatorio, ordenado, inverso, duplicados
 */

import java.util.Arrays;
import java.util.Random;

public class Ejercicio31_solucion {

    // ========================================
    // QUICKSORT - ALGORITMO PRINCIPAL
    // ========================================

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // ========================================
    // QUICKSORT CON VISUALIZACION
    // ========================================

    public static void quickSortVisualizado(int[] arr, int low, int high, boolean mostrar) {
        if (low < high) {
            if (mostrar) {
                System.out.printf("Ordenando rango [%d, %d]: ", low, high);
                imprimirArray(arr);
            }

            int pivotIndex = partition(arr, low, high);

            if (mostrar) {
                System.out.printf("Pivote %d colocado en indice %d: ", arr[pivotIndex], pivotIndex);
                imprimirArray(arr);
            }

            quickSortVisualizado(arr, low, pivotIndex - 1, mostrar);
            quickSortVisualizado(arr, pivotIndex + 1, high, mostrar);
        }
    }

    // ========================================
    // METODOS AUXILIARES
    // ========================================

    private static void imprimirArray(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    private static int[] copiarArray(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }

    // ========================================
    // OTROS ALGORITMOS PARA COMPARACION
    // ========================================

    private static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    private static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            swap(arr, i, minIdx);
        }
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // ========================================
    // METODO PRINCIPAL
    // ========================================

    public static void main(String[] args) {
        System.out.println("=== QUICKSORT - ALGORITMO DE ORDENAMIENTO EFICIENTE ===\n");

        // CASO 1: Array Aleatorio
        System.out.println("=== CASO 1: Array Aleatorio ===");
        int[] arr1 = {8, 3, 1, 7, 0, 10, 2};
        System.out.print("Array original: ");
        imprimirArray(arr1);
        System.out.println("\nProceso de ordenamiento:");
        quickSortVisualizado(arr1, 0, arr1.length - 1, true);
        System.out.print("\nArray ordenado: ");
        imprimirArray(arr1);

        // CASO 2: Array Ya Ordenado
        System.out.println("\n=== CASO 2: Array Ya Ordenado ===");
        int[] arr2 = {1, 2, 3, 4, 5};
        System.out.print("Array original: ");
        imprimirArray(arr2);
        quickSort(arr2, 0, arr2.length - 1);
        System.out.print("Array ordenado: ");
        imprimirArray(arr2);

        // CASO 3: Array Inversamente Ordenado
        System.out.println("\n=== CASO 3: Array Inversamente Ordenado ===");
        int[] arr3 = {9, 7, 5, 3, 1};
        System.out.print("Array original: ");
        imprimirArray(arr3);
        quickSort(arr3, 0, arr3.length - 1);
        System.out.print("Array ordenado: ");
        imprimirArray(arr3);

        // CASO 4: Array con Duplicados
        System.out.println("\n=== CASO 4: Array con Duplicados ===");
        int[] arr4 = {5, 2, 8, 2, 9, 1, 5, 5};
        System.out.print("Array original: ");
        imprimirArray(arr4);
        quickSort(arr4, 0, arr4.length - 1);
        System.out.print("Array ordenado: ");
        imprimirArray(arr4);

        // COMPARACION DE RENDIMIENTO
        System.out.println("\n=== COMPARACION DE RENDIMIENTO ===");
        int tamano = 10000;
        System.out.println("Tamano del array: " + tamano + " elementos\n");

        Random random = new Random();
        int[] arrOriginal = new int[tamano];
        for (int i = 0; i < tamano; i++) {
            arrOriginal[i] = random.nextInt(1000);
        }

        // BubbleSort
        int[] arrBubble = copiarArray(arrOriginal);
        long inicioBubble = System.nanoTime();
        bubbleSort(arrBubble);
        long finBubble = System.nanoTime();
        double tiempoBubble = (finBubble - inicioBubble) / 1_000_000.0;
        System.out.printf("BubbleSort: %.2f ms\n", tiempoBubble);

        // SelectionSort
        int[] arrSelection = copiarArray(arrOriginal);
        long inicioSelection = System.nanoTime();
        selectionSort(arrSelection);
        long finSelection = System.nanoTime();
        double tiempoSelection = (finSelection - inicioSelection) / 1_000_000.0;
        System.out.printf("SelectionSort: %.2f ms\n", tiempoSelection);

        // MergeSort
        int[] arrMerge = copiarArray(arrOriginal);
        long inicioMerge = System.nanoTime();
        mergeSort(arrMerge, 0, arrMerge.length - 1);
        long finMerge = System.nanoTime();
        double tiempoMerge = (finMerge - inicioMerge) / 1_000_000.0;
        System.out.printf("MergeSort: %.2f ms\n", tiempoMerge);

        // QuickSort
        int[] arrQuick = copiarArray(arrOriginal);
        long inicioQuick = System.nanoTime();
        quickSort(arrQuick, 0, arrQuick.length - 1);
        long finQuick = System.nanoTime();
        double tiempoQuick = (finQuick - inicioQuick) / 1_000_000.0;
        System.out.printf("QuickSort: %.2f ms\n", tiempoQuick);

        System.out.println("\n=== ANALISIS DE RENDIMIENTO ===");
        System.out.printf("QuickSort es %.2fx mas rapido que BubbleSort\n",
                          tiempoBubble / tiempoQuick);
        System.out.printf("QuickSort es %.2fx mas rapido que SelectionSort\n",
                          tiempoSelection / tiempoQuick);
        System.out.printf("QuickSort vs MergeSort: %.2fx\n",
                          tiempoMerge / tiempoQuick);
    }
}
