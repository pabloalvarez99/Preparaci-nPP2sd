public class Ejercicio25_solucion {

    // 1) Busqueda binaria iterativa
    public static int busquedaBinaria(int[] array, int objetivo) {
        int inicio = 0;
        int fin = array.length - 1;

        while (inicio <= fin) {
            int mitad = (inicio + fin) / 2;

            if (array[mitad] == objetivo) {
                return mitad;
            } else if (array[mitad] < objetivo) {
                inicio = mitad + 1;
            } else {
                fin = mitad - 1;
            }
        }

        return -1;
    }

    // 2) Busqueda binaria recursiva
    public static int busquedaBinariaRecursiva(int[] array, int objetivo, int inicio, int fin) {
        if (inicio > fin) {
            return -1;
        }

        int mitad = (inicio + fin) / 2;

        if (array[mitad] == objetivo) {
            return mitad;
        } else if (array[mitad] < objetivo) {
            return busquedaBinariaRecursiva(array, objetivo, mitad + 1, fin);
        } else {
            return busquedaBinariaRecursiva(array, objetivo, inicio, mitad - 1);
        }
    }

    // 3) Buscar primera ocurrencia en array con duplicados
    public static int buscarPrimerOcurrencia(int[] array, int objetivo) {
        int inicio = 0;
        int fin = array.length - 1;
        int resultado = -1;

        while (inicio <= fin) {
            int mitad = (inicio + fin) / 2;

            if (array[mitad] == objetivo) {
                resultado = mitad;
                fin = mitad - 1; // seguir buscando a la izquierda
            } else if (array[mitad] < objetivo) {
                inicio = mitad + 1;
            } else {
                fin = mitad - 1;
            }
        }

        return resultado;
    }

    // 4) Contar comparaciones de busqueda binaria
    public static int contarComparacionesBinaria(int[] array, int objetivo) {
        int inicio = 0;
        int fin = array.length - 1;
        int comparaciones = 0;

        while (inicio <= fin) {
            comparaciones++;
            int mitad = (inicio + fin) / 2;

            if (array[mitad] == objetivo) {
                return comparaciones;
            } else if (array[mitad] < objetivo) {
                inicio = mitad + 1;
            } else {
                fin = mitad - 1;
            }
        }

        return comparaciones;
    }

    // Contar comparaciones de busqueda lineal
    public static int contarComparacionesLineal(int[] array, int objetivo) {
        int comparaciones = 0;
        for (int i = 0; i < array.length; i++) {
            comparaciones++;
            if (array[i] == objetivo) {
                return comparaciones;
            }
        }
        return comparaciones;
    }

    // Imprimir array
    public static void imprimirArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.print("]");
    }

    public static void main(String[] args) {
        System.out.println("=== BUSQUEDA BINARIA (BINARY SEARCH) ===\n");

        int[] array = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};

        System.out.print("Array ordenado: ");
        imprimirArray(array);
        System.out.println("\n");

        // === BUSQUEDA ITERATIVA ===
        System.out.println("=== BUSQUEDA ITERATIVA ===");
        int[] objetivos1 = {15, 1, 19, 10};
        for (int obj : objetivos1) {
            int idx = busquedaBinaria(array, obj);
            if (idx != -1) {
                System.out.println("Buscar " + obj + ": encontrado en indice " + idx);
            } else {
                System.out.println("Buscar " + obj + ": NO encontrado (retorna -1)");
            }
        }
        System.out.println();

        // === BUSQUEDA RECURSIVA ===
        System.out.println("=== BUSQUEDA RECURSIVA ===");
        int[] objetivos2 = {15, 7, 20};
        for (int obj : objetivos2) {
            int idx = busquedaBinariaRecursiva(array, obj, 0, array.length - 1);
            if (idx != -1) {
                System.out.println("Buscar " + obj + ": encontrado en indice " + idx);
            } else {
                System.out.println("Buscar " + obj + ": NO encontrado (retorna -1)");
            }
        }
        System.out.println();

        // === BUSQUEDA CON DUPLICADOS ===
        System.out.println("=== BUSQUEDA CON DUPLICADOS ===");
        int[] arrayDups = {1, 2, 2, 2, 3, 4, 4, 5};
        System.out.print("Array con duplicados: ");
        imprimirArray(arrayDups);
        System.out.println();
        System.out.println("Primera ocurrencia de 2: indice " + buscarPrimerOcurrencia(arrayDups, 2));
        System.out.println("Primera ocurrencia de 4: indice " + buscarPrimerOcurrencia(arrayDups, 4));
        System.out.println();

        // === COMPARACION DE EFICIENCIA ===
        System.out.println("=== COMPARACION DE EFICIENCIA ===");
        int tamano = 100;
        int[] arrayGrande = new int[tamano];
        for (int i = 0; i < tamano; i++) {
            arrayGrande[i] = i + 1;
        }
        System.out.println("Array grande (" + tamano + " elementos): [1, 2, 3, ..., " + tamano + "]");

        int buscar = 87;
        int compLineal = contarComparacionesLineal(arrayGrande, buscar);
        int compBinaria = contarComparacionesBinaria(arrayGrande, buscar);

        System.out.println("Buscar " + buscar + ":");
        System.out.println("- Busqueda Lineal: " + compLineal + " comparaciones");
        System.out.println("- Busqueda Binaria: " + compBinaria + " comparaciones");

        double factor = (double) compLineal / compBinaria;
        System.out.printf("Busqueda Binaria es %.1fx mas rapida\n", factor);
    }
}
