import java.util.*;
import java.util.stream.*;

class Producto {
    private int id;
    private String nombre;
    private double precio;
    private String categoria;
    private int stock;

    public Producto(int id, String nombre, double precio, String categoria, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getCategoria() { return categoria; }
    public int getStock() { return stock; }

    @Override
    public String toString() {
        return String.format("%s - $%.2f [%s] stock: %d",
                           nombre, precio, categoria, stock);
    }
}

public class Ejercicio28_solucion {

    // a) Filtrar productos por rango de precio
    public static List<Producto> filtrarPorPrecio(List<Producto> productos, double min, double max) {
        return productos.stream()
                       .filter(p -> p.getPrecio() >= min && p.getPrecio() <= max)
                       .collect(Collectors.toList());
    }

    // b) Obtener lista de nombres
    public static List<String> obtenerNombres(List<Producto> productos) {
        return productos.stream()
                       .map(Producto::getNombre)
                       .collect(Collectors.toList());
    }

    // c) Calcular precio promedio
    public static double precioPromedio(List<Producto> productos) {
        return productos.stream()
                       .mapToDouble(Producto::getPrecio)
                       .average()
                       .orElse(0.0);
    }

    // d) Encontrar producto mas caro
    public static Optional<Producto> productoCaro(List<Producto> productos) {
        return productos.stream()
                       .max(Comparator.comparingDouble(Producto::getPrecio));
    }

    // e) Agrupar por categoria
    public static Map<String, List<Producto>> agruparPorCategoria(List<Producto> productos) {
        return productos.stream()
                       .collect(Collectors.groupingBy(Producto::getCategoria));
    }

    // f) Contar por categoria
    public static Map<String, Long> contarPorCategoria(List<Producto> productos) {
        return productos.stream()
                       .collect(Collectors.groupingBy(
                           Producto::getCategoria,
                           Collectors.counting()
                       ));
    }

    // g) Filtrar productos en stock
    public static List<Producto> productosEnStock(List<Producto> productos) {
        return productos.stream()
                       .filter(p -> p.getStock() > 0)
                       .collect(Collectors.toList());
    }

    // h) Ordenar por precio
    public static List<Producto> ordenarPorPrecio(List<Producto> productos) {
        return productos.stream()
                       .sorted(Comparator.comparingDouble(Producto::getPrecio))
                       .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        System.out.println("=== STREAMS Y LAMBDAS - PROGRAMACION FUNCIONAL ===\n");

        // Crear lista de productos
        List<Producto> productos = Arrays.asList(
            new Producto(1, "Laptop", 1200.0, "ELECTRONICA", 5),
            new Producto(2, "Mouse", 25.0, "ELECTRONICA", 50),
            new Producto(3, "Teclado", 75.0, "ELECTRONICA", 30),
            new Producto(4, "Silla", 150.0, "MUEBLES", 10),
            new Producto(5, "Escritorio", 300.0, "MUEBLES", 0),
            new Producto(6, "Monitor", 400.0, "ELECTRONICA", 15),
            new Producto(7, "Lampara", 45.0, "MUEBLES", 20)
        );

        // === PRODUCTOS ORIGINALES ===
        System.out.println("=== PRODUCTOS ORIGINALES ===");
        productos.forEach(System.out::println);
        System.out.println();

        // === FILTRAR POR PRECIO ===
        System.out.println("=== FILTRAR POR PRECIO ($50 - $500) ===");
        List<Producto> filtrados = filtrarPorPrecio(productos, 50, 500);
        filtrados.forEach(p -> System.out.printf("%s - $%.2f%n", p.getNombre(), p.getPrecio()));
        System.out.println();

        // === NOMBRES DE PRODUCTOS ===
        System.out.println("=== NOMBRES DE PRODUCTOS ===");
        List<String> nombres = obtenerNombres(productos);
        System.out.println(nombres);
        System.out.println();

        // === ESTADISTICAS ===
        System.out.println("=== ESTADISTICAS ===");
        double promedio = precioPromedio(productos);
        System.out.printf("Precio promedio: $%.2f%n", promedio);

        productoCaro(productos).ifPresent(p ->
            System.out.printf("Producto mas caro: %s ($%.2f)%n", p.getNombre(), p.getPrecio())
        );

        long total = productos.stream().count();
        System.out.println("Total de productos: " + total);

        long enStock = productosEnStock(productos).size();
        System.out.println("Productos en stock: " + enStock);
        System.out.println();

        // === ORDENAR POR PRECIO ===
        System.out.println("=== ORDENAR POR PRECIO (ASC) ===");
        List<Producto> ordenados = ordenarPorPrecio(productos);
        ordenados.forEach(p -> System.out.printf("%s - $%.2f%n", p.getNombre(), p.getPrecio()));
        System.out.println();

        // === AGRUPAR POR CATEGORIA ===
        System.out.println("=== AGRUPAR POR CATEGORIA ===");
        Map<String, List<Producto>> porCategoria = agruparPorCategoria(productos);
        porCategoria.forEach((categoria, prods) -> {
            String nombresProd = prods.stream()
                                     .map(Producto::getNombre)
                                     .collect(Collectors.joining(", "));
            System.out.println(categoria + ": [" + nombresProd + "]");
        });
        System.out.println();

        // === CONTAR POR CATEGORIA ===
        System.out.println("=== CONTAR POR CATEGORIA ===");
        Map<String, Long> conteos = contarPorCategoria(productos);
        conteos.forEach((categoria, count) ->
            System.out.println(categoria + ": " + count + " productos")
        );
        System.out.println();

        // === VERIFICACIONES ===
        System.out.println("=== VERIFICACIONES ===");

        boolean hayCaros = productos.stream()
                                   .anyMatch(p -> p.getPrecio() > 1000);
        System.out.println("Hay productos caros (>$1000)? " + hayCaros);

        boolean todosTienenStock = productos.stream()
                                           .allMatch(p -> p.getStock() > 0);
        System.out.println("Todos tienen stock? " + todosTienenStock);

        boolean ningunoCaro = productos.stream()
                                      .noneMatch(p -> p.getPrecio() > 2000);
        System.out.println("Ninguno cuesta mas de $2000? " + ningunoCaro);
        System.out.println();

        // === REDUCE (SUMA TOTAL) ===
        System.out.println("=== SUMA TOTAL (REDUCE) ===");
        double sumaTotal = productos.stream()
                                   .map(Producto::getPrecio)
                                   .reduce(0.0, (a, b) -> a + b);
        System.out.printf("Valor total inventario: $%.2f%n", sumaTotal);
        System.out.println();

        // === OPERACIONES AVANZADAS ===
        System.out.println("=== OPERACIONES AVANZADAS ===");

        // Nombres de productos electronicos en mayusculas, ordenados
        String electronicos = productos.stream()
                                      .filter(p -> p.getCategoria().equals("ELECTRONICA"))
                                      .map(Producto::getNombre)
                                      .map(String::toUpperCase)
                                      .sorted()
                                      .collect(Collectors.joining(", "));
        System.out.println("Electronicos (ordenados): " + electronicos);

        // Top 3 productos mas caros
        System.out.println("\nTop 3 productos mas caros:");
        productos.stream()
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .limit(3)
                .forEach(p -> System.out.printf("  %s - $%.2f%n", p.getNombre(), p.getPrecio()));

        // Suma de stock por categoria
        System.out.println("\nStock total por categoria:");
        Map<String, Integer> stockPorCategoria = productos.stream()
            .collect(Collectors.groupingBy(
                Producto::getCategoria,
                Collectors.summingInt(Producto::getStock)
            ));
        stockPorCategoria.forEach((cat, stock) ->
            System.out.println("  " + cat + ": " + stock + " unidades")
        );
    }
}
