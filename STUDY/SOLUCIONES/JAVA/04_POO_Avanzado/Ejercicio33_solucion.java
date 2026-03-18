/*
 * EJERCICIO 33 - SOLUCION: File I/O y Serializacion - Lectura/Escritura de Archivos
 *
 * Implementa:
 * 1. EstudianteArchivo serializable
 * 2. GestorArchivos con escritura, lectura, serializacion, deserializacion, append
 * 3. Manejo de excepciones con try-with-resources
 * 4. PrintWriter y Scanner
 */

import java.io.*;
import java.util.*;

// ========================================
// CLASE ESTUDIANTE (SERIALIZABLE)
// ========================================

class EstudianteArchivo implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int edad;
    private double promedio;
    private String carrera;

    public EstudianteArchivo(String nombre, int edad, double promedio, String carrera) {
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
        this.carrera = carrera;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public double getPromedio() { return promedio; }
    public String getCarrera() { return carrera; }

    @Override
    public String toString() {
        return String.format("EstudianteArchivo{nombre='%s', edad=%d, promedio=%.1f, carrera='%s'}",
            nombre, edad, promedio, carrera);
    }

    public String toTextoPlano() {
        return String.format("%s - %d anios - Promedio: %.1f - %s",
            nombre, edad, promedio, carrera);
    }
}

// ========================================
// CLASE GESTORA DE ARCHIVOS
// ========================================

class GestorArchivos {

    // Escribir texto a archivo
    public static void escribirTexto(String nombreArchivo, List<String> lineas) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
            for (String linea : lineas) {
                writer.write(linea);
                writer.newLine();
            }
        }
    }

    // Agregar texto a archivo existente (append)
    public static void agregarTexto(String nombreArchivo, String texto) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo, true))) {
            writer.write(texto);
            writer.newLine();
        }
    }

    // Leer todas las lineas de un archivo
    public static List<String> leerTexto(String nombreArchivo) throws IOException {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                lineas.add(linea);
            }
        }
        return lineas;
    }

    // Serializar lista de objetos
    public static void serializarObjetos(String nombreArchivo, List<EstudianteArchivo> estudiantes)
            throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(nombreArchivo))) {
            oos.writeObject(estudiantes);
        }
    }

    // Deserializar lista de objetos
    @SuppressWarnings("unchecked")
    public static List<EstudianteArchivo> deserializarObjetos(String nombreArchivo)
            throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(nombreArchivo))) {
            return (List<EstudianteArchivo>) ois.readObject();
        }
    }

    public static boolean archivoExiste(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        return archivo.exists();
    }

    public static void eliminarArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        if (archivo.exists()) {
            archivo.delete();
        }
    }
}

// ========================================
// CLASE PRINCIPAL
// ========================================

public class Ejercicio33_solucion {
    public static void main(String[] args) {
        System.out.println("=== FILE I/O Y SERIALIZACION ===\n");

        String archivoTexto = "estudiantes.txt";
        String archivoBinario = "estudiantes.dat";

        // ESCRITURA DE ARCHIVO DE TEXTO
        System.out.println("=== ESCRITURA DE ARCHIVO DE TEXTO ===");
        System.out.println("Escribiendo datos a '" + archivoTexto + "'...");

        List<String> lineas = new ArrayList<>();
        lineas.add("=====================================");
        lineas.add("LISTA DE ESTUDIANTES");
        lineas.add("=====================================");
        lineas.add("1. Ana Garcia - 20 anios - Promedio: 9.5 - Ingenieria");
        lineas.add("2. Juan Lopez - 22 anios - Promedio: 8.8 - Medicina");
        lineas.add("3. Maria Perez - 21 anios - Promedio: 9.2 - Derecho");
        lineas.add("=====================================");

        try {
            GestorArchivos.escribirTexto(archivoTexto, lineas);
            System.out.println("Archivo escrito exitosamente\n");
        } catch (IOException e) {
            System.out.println("Error al escribir archivo: " + e.getMessage());
        }

        // LECTURA DE ARCHIVO DE TEXTO
        System.out.println("=== LECTURA DE ARCHIVO DE TEXTO ===");
        System.out.println("Contenido de '" + archivoTexto + "':");

        try {
            List<String> contenido = GestorArchivos.leerTexto(archivoTexto);
            for (String linea : contenido) {
                System.out.println(linea);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

        // CREAR LISTA DE ESTUDIANTES
        List<EstudianteArchivo> estudiantes = new ArrayList<>();
        estudiantes.add(new EstudianteArchivo("Ana Garcia", 20, 9.5, "Ingenieria"));
        estudiantes.add(new EstudianteArchivo("Juan Lopez", 22, 8.8, "Medicina"));
        estudiantes.add(new EstudianteArchivo("Maria Perez", 21, 9.2, "Derecho"));

        // SERIALIZACION DE OBJETOS
        System.out.println("=== SERIALIZACION DE OBJETOS ===");
        System.out.println("Creando lista de estudiantes...");
        System.out.println("Serializando a '" + archivoBinario + "'...");

        try {
            GestorArchivos.serializarObjetos(archivoBinario, estudiantes);
            System.out.println(estudiantes.size() + " estudiantes serializados exitosamente\n");
        } catch (IOException e) {
            System.out.println("Error al serializar: " + e.getMessage());
        }

        // DESERIALIZACION DE OBJETOS
        System.out.println("=== DESERIALIZACION DE OBJETOS ===");
        System.out.println("Deserializando desde '" + archivoBinario + "'...");

        try {
            List<EstudianteArchivo> estudiantesRecuperados =
                GestorArchivos.deserializarObjetos(archivoBinario);

            System.out.println("Objetos recuperados exitosamente\n");
            System.out.println("Estudiantes deserializados:");

            int i = 1;
            for (EstudianteArchivo e : estudiantesRecuperados) {
                System.out.println(i++ + ". " + e);
            }
            System.out.println();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al deserializar: " + e.getMessage());
        }

        // AGREGAR A ARCHIVO EXISTENTE
        System.out.println("=== AGREGAR A ARCHIVO EXISTENTE ===");
        System.out.println("Agregando nuevo estudiante al archivo...");

        try {
            GestorArchivos.agregarTexto(archivoTexto,
                "4. Carlos Ruiz - 23 anios - Promedio: 8.5 - Arquitectura");
            System.out.println("Datos agregados exitosamente\n");

            System.out.println("Contenido actualizado:");
            List<String> contenidoActualizado = GestorArchivos.leerTexto(archivoTexto);
            for (String linea : contenidoActualizado) {
                System.out.println(linea);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // MANEJO DE ERRORES
        System.out.println("=== MANEJO DE ERRORES ===");
        System.out.println("Intentando leer archivo inexistente...");

        try {
            GestorArchivos.leerTexto("archivo_inexistente.txt");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();

        // ESCRITURA CON PrintWriter
        System.out.println("=== ESCRITURA CON PRINTWRITER ===");
        String archivoReporte = "reporte.txt";

        try (PrintWriter writer = new PrintWriter(archivoReporte)) {
            writer.println("REPORTE DE ESTUDIANTES");
            writer.println("======================");
            writer.println();

            for (EstudianteArchivo e : estudiantes) {
                writer.printf("Nombre: %-20s | Edad: %2d | Promedio: %.1f%n",
                    e.getNombre(), e.getEdad(), e.getPromedio());
            }

            writer.println();
            writer.println("Total de estudiantes: " + estudiantes.size());
            writer.println("Promedio general: " + calcularPromedioGeneral(estudiantes));

            System.out.println("Reporte generado en '" + archivoReporte + "'");
        } catch (IOException e) {
            System.out.println("Error al crear reporte: " + e.getMessage());
        }

        System.out.println();

        // LECTURA CON Scanner
        System.out.println("=== LECTURA CON SCANNER ===");
        System.out.println("Contenido de '" + archivoReporte + "':");

        try (Scanner scanner = new Scanner(new File(archivoReporte))) {
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // LIMPIEZA
        System.out.println("\n=== LIMPIEZA DE ARCHIVOS TEMPORALES ===");
        System.out.println("Archivos creados durante la demostracion:");
        System.out.println("- " + archivoTexto);
        System.out.println("- " + archivoBinario);
        System.out.println("- " + archivoReporte);
        System.out.println("\n(Los archivos permanecen para inspeccion)");
    }

    private static double calcularPromedioGeneral(List<EstudianteArchivo> estudiantes) {
        double suma = 0;
        for (EstudianteArchivo e : estudiantes) {
            suma += e.getPromedio();
        }
        return suma / estudiantes.size();
    }
}
