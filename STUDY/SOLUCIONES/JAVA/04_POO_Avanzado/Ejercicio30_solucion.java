/*
 * EJERCICIO 30 - SOLUCION: Comparator y Comparable - Ordenamiento Personalizado
 *
 * Implementa:
 * 1. Producto con Comparable (orden por precio ascendente)
 * 2. Comparators: por nombre, por stock, por categoria+precio
 * 3. Estudiante con Comparable (orden por promedio descendente)
 * 4. Lambdas y Comparator.comparing
 */

import java.util.*;

// ========================================
// CLASE PRODUCTO (con Comparable)
// ========================================

class Producto implements Comparable<Producto> {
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
    public int compareTo(Producto otro) {
        return Double.compare(this.precio, otro.precio);
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - $%.2f | Stock: %d",
            nombre, categoria, precio, stock);
    }
}

// ========================================
// COMPARATORS PERSONALIZADOS
// ========================================

class OrdenarPorNombre implements Comparator<Producto> {
    @Override
    public int compare(Producto p1, Producto p2) {
        return p1.getNombre().compareTo(p2.getNombre());
    }
}

class OrdenarPorStock implements Comparator<Producto> {
    @Override
    public int compare(Producto p1, Producto p2) {
        return Integer.compare(p2.getStock(), p1.getStock());
    }
}

class OrdenarPorCategoriaYPrecio implements Comparator<Producto> {
    @Override
    public int compare(Producto p1, Producto p2) {
        int categoriaComparacion = p1.getCategoria().compareTo(p2.getCategoria());
        if (categoriaComparacion == 0) {
            return Double.compare(p1.getPrecio(), p2.getPrecio());
        }
        return categoriaComparacion;
    }
}

// ========================================
// CLASE ESTUDIANTE (con Comparable)
// ========================================

class Estudiante implements Comparable<Estudiante> {
    private String nombre;
    private double promedio;
    private int edad;
    private String carrera;

    public Estudiante(String nombre, double promedio, int edad, String carrera) {
        this.nombre = nombre;
        this.promedio = promedio;
        this.edad = edad;
        this.carrera = carrera;
    }

    public String getNombre() { return nombre; }
    public double getPromedio() { return promedio; }
    public int getEdad() { return edad; }
    public String getCarrera() { return carrera; }

    @Override
    public int compareTo(Estudiante otro) {
        return Double.compare(otro.promedio, this.promedio);
    }

    @Override
    public String toString() {
        return String.format("%s - Promedio: %.1f (%d anios) - %s",
            nombre, promedio, edad, carrera);
    }
}

// ========================================
// CLASE PRINCIPAL
// ========================================

public class Ejercicio30_solucion {
    public static void main(String[] args) {
        System.out.println("=== COMPARATOR Y COMPARABLE - ORDENAMIENTO PERSONALIZADO ===\n");

        // Crear lista de productos
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto(1, "Laptop", 999.99, "Electronica", 15));
        productos.add(new Producto(2, "Mouse", 25.50, "Electronica", 50));
        productos.add(new Producto(3, "Escritorio", 299.00, "Muebles", 8));
        productos.add(new Producto(4, "Silla", 150.00, "Muebles", 12));
        productos.add(new Producto(5, "Teclado", 75.00, "Electronica", 30));

        // Productos originales
        System.out.println("=== PRODUCTOS ORIGINALES ===");
        mostrarProductos(productos);

        // Orden natural por precio (Comparable)
        System.out.println("\n=== ORDEN NATURAL: Por Precio (Comparable) ===");
        List<Producto> porPrecio = new ArrayList<>(productos);
        Collections.sort(porPrecio);
        mostrarProductos(porPrecio);

        // Ordenar por nombre (Comparator)
        System.out.println("\n=== ORDENAR POR: Nombre (A-Z) ===");
        List<Producto> porNombre = new ArrayList<>(productos);
        Collections.sort(porNombre, new OrdenarPorNombre());
        mostrarProductos(porNombre);

        // Ordenar por stock descendente (Comparator)
        System.out.println("\n=== ORDENAR POR: Stock (Mayor a Menor) ===");
        List<Producto> porStock = new ArrayList<>(productos);
        Collections.sort(porStock, new OrdenarPorStock());
        mostrarProductos(porStock);

        // Ordenar por categoria y luego precio (Comparator)
        System.out.println("\n=== ORDENAR POR: Categoria y luego Precio ===");
        List<Producto> porCategoriaYPrecio = new ArrayList<>(productos);
        Collections.sort(porCategoriaYPrecio, new OrdenarPorCategoriaYPrecio());
        mostrarProductos(porCategoriaYPrecio);

        // Estudiantes con Comparable (promedio descendente)
        System.out.println("\n=== ESTUDIANTES: Orden Natural (Por Promedio - Mayor a Menor) ===");
        List<Estudiante> estudiantes = new ArrayList<>();
        estudiantes.add(new Estudiante("Juan Rodriguez", 7.5, 23, "Arquitectura"));
        estudiantes.add(new Estudiante("Maria Perez", 8.2, 21, "Derecho"));
        estudiantes.add(new Estudiante("Carlos Lopez", 8.8, 22, "Medicina"));
        estudiantes.add(new Estudiante("Ana Garcia", 9.5, 20, "Ingenieria"));

        Collections.sort(estudiantes);
        mostrarEstudiantes(estudiantes);

        // Lambdas (Java 8+)
        System.out.println("\n=== USANDO LAMBDAS (Java 8+) ===");

        System.out.println("\nPor precio (con lambda):");
        List<Producto> porPrecioLambda = new ArrayList<>(productos);
        porPrecioLambda.sort((p1, p2) -> Double.compare(p1.getPrecio(), p2.getPrecio()));
        mostrarProductos(porPrecioLambda);

        System.out.println("\nPor nombre (con Comparator.comparing):");
        List<Producto> porNombreLambda = new ArrayList<>(productos);
        porNombreLambda.sort(Comparator.comparing(Producto::getNombre));
        mostrarProductos(porNombreLambda);

        System.out.println("\nPor categoria y precio (con thenComparing):");
        List<Producto> multiCriterio = new ArrayList<>(productos);
        multiCriterio.sort(Comparator.comparing(Producto::getCategoria)
                                      .thenComparing(Producto::getPrecio));
        mostrarProductos(multiCriterio);

        System.out.println("\nPor precio descendente (con reversed):");
        List<Producto> precioDesc = new ArrayList<>(productos);
        precioDesc.sort(Comparator.comparing(Producto::getPrecio).reversed());
        mostrarProductos(precioDesc);

        // Comparacion directa
        System.out.println("\n=== COMPARACION DE RENDIMIENTO ===");
        Producto p1 = productos.get(0); // Laptop
        Producto p2 = productos.get(1); // Mouse

        int resultado = p1.compareTo(p2);
        System.out.println("Comparar: " + p1.getNombre() + " vs " + p2.getNombre());
        System.out.println("Resultado: " + resultado);
        if (resultado < 0) {
            System.out.println(p1.getNombre() + " es MENOR que " + p2.getNombre());
        } else if (resultado > 0) {
            System.out.println(p1.getNombre() + " es MAYOR que " + p2.getNombre());
        } else {
            System.out.println(p1.getNombre() + " es IGUAL a " + p2.getNombre());
        }
    }

    private static void mostrarProductos(List<Producto> productos) {
        int i = 1;
        for (Producto p : productos) {
            System.out.println(i++ + ". " + p);
        }
    }

    private static void mostrarEstudiantes(List<Estudiante> estudiantes) {
        int i = 1;
        for (Estudiante e : estudiantes) {
            System.out.println(i++ + ". " + e);
        }
    }
}
