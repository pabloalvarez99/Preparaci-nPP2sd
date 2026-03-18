public class Ejercicio23_solucion {

    // --- Clase generica Caja<T> ---
    static class Caja<T> {
        private T contenido;

        public Caja(T contenido) {
            this.contenido = contenido;
        }

        public void guardar(T contenido) {
            this.contenido = contenido;
        }

        public T obtener() {
            return contenido;
        }

        public boolean estaVacia() {
            return contenido == null;
        }

        @Override
        public String toString() {
            if (estaVacia()) {
                return "Caja vacia";
            }
            return "Caja[" + contenido.getClass().getSimpleName() + "]: " + contenido;
        }
    }

    // --- Clase generica Par<K, V> ---
    static class Par<K, V> {
        private K clave;
        private V valor;

        public Par(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
        }

        public K getClave() {
            return clave;
        }

        public V getValor() {
            return valor;
        }

        // Metodo estatico generico
        public static <K, V> Par<K, V> crear(K k, V v) {
            return new Par<>(k, v);
        }

        @Override
        public String toString() {
            return clave + " -> " + valor;
        }
    }

    // --- Clase UtilidadesGenericas ---
    static class UtilidadesGenericas {

        // a) Imprimir array generico
        public static <T> void imprimirArray(T[] array) {
            System.out.print("[");
            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i]);
                if (i < array.length - 1) System.out.print(", ");
            }
            System.out.println("]");
        }

        // b) Intercambiar elementos en array generico
        public static <T> void intercambiar(T[] array, int i, int j) {
            T temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }

        // c) Maximo de dos elementos comparables
        public static <T extends Comparable<T>> T maximo(T a, T b) {
            return a.compareTo(b) >= 0 ? a : b;
        }

        // d) Contar ocurrencias en un array generico
        public static <T> int contarOcurrencias(T[] array, T elemento) {
            int count = 0;
            for (T item : array) {
                if (item.equals(elemento)) {
                    count++;
                }
            }
            return count;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== GENERICOS EN JAVA ===\n");

        // === CAJAS GENERICAS ===
        System.out.println("=== CAJAS GENERICAS ===");
        Caja<String> cajaString = new Caja<>("Laptop Dell");
        Caja<Integer> cajaInteger = new Caja<>(42);
        Caja<Double> cajaDouble = new Caja<>(99.99);

        System.out.println("Caja de String: " + cajaString.obtener());
        System.out.println("Caja de Integer: " + cajaInteger.obtener());
        System.out.println("Caja de Double: " + cajaDouble.obtener());
        System.out.println();

        System.out.println("Actualizando contenido...");
        cajaString.guardar("Teclado Mecanico");
        System.out.println("Caja de String: " + cajaString.obtener());
        System.out.println();

        Caja<String> cajaVacia = new Caja<>(null);
        System.out.println("Caja vacia? " + cajaVacia.estaVacia());
        System.out.println(cajaVacia);
        System.out.println();

        // === PARES GENERICOS ===
        System.out.println("=== PARES GENERICOS ===");
        Par<String, Integer> par1 = new Par<>("producto", 150);
        Par<Integer, String> par2 = new Par<>(404, "Not Found");
        Par<String, Double> par3 = Par.crear("precio", 99.99);

        System.out.println("Par<String, Integer>: " + par1);
        System.out.println("Par<Integer, String>: " + par2);
        System.out.println("Par<String, Double>: " + par3);
        System.out.println();

        // === METODOS GENERICOS ===
        System.out.println("=== METODOS GENERICOS ===");
        String[] arrayStrings = {"Java", "Python", "JavaScript", "C++"};
        Integer[] arrayIntegers = {10, 20, 30, 40, 50};
        Double[] arrayDoubles = {1.5, 2.5, 3.5, 4.5};

        System.out.print("Array de String: ");
        UtilidadesGenericas.imprimirArray(arrayStrings);
        System.out.print("Array de Integer: ");
        UtilidadesGenericas.imprimirArray(arrayIntegers);
        System.out.print("Array de Double: ");
        UtilidadesGenericas.imprimirArray(arrayDoubles);
        System.out.println();

        System.out.println("Intercambiando posiciones 0 y 3 en array de Integer...");
        UtilidadesGenericas.intercambiar(arrayIntegers, 0, 3);
        System.out.print("Array despues: ");
        UtilidadesGenericas.imprimirArray(arrayIntegers);
        System.out.println();

        System.out.println("Maximo entre 100 y 50: " + UtilidadesGenericas.maximo(100, 50));
        System.out.println("Maximo entre \"Zebra\" y \"Aardvark\": " + UtilidadesGenericas.maximo("Zebra", "Aardvark"));
        System.out.println();

        Integer[] arrayConDups = {10, 20, 30, 20, 50};
        System.out.println("Ocurrencias de 20 en [10, 20, 30, 20, 50]: " +
            UtilidadesGenericas.contarOcurrencias(arrayConDups, 20));
    }
}
