/*
 * ========================================
 * EJERCICIO 20: HashSet y TreeSet - Gestion de Estudiantes Unicos
 * DIFICULTAD: (Muy Dificil+)
 * ========================================
 *
 * OBJETIVO:
 * Aprender sobre SET - colecciones que NO permiten elementos duplicados
 */

import java.util.HashSet;
import java.util.TreeSet;
import java.util.Objects;

class Estudiante {
    private String id;
    private String nombre;
    private int edad;
    private double promedio;

    public Estudiante(String id, String nombre, int edad, double promedio) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPromedio() {
        return promedio;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + nombre + " | " + edad + " anios | Promedio: " + promedio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estudiante that = (Estudiante) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class GestorEstudiantes {
    private HashSet<Estudiante> estudiantes;
    private TreeSet<String> nombresOrdenados;

    public GestorEstudiantes() {
        this.estudiantes = new HashSet<>();
        this.nombresOrdenados = new TreeSet<>();
    }

    public boolean agregarEstudiante(Estudiante estudiante) {
        boolean agregado = estudiantes.add(estudiante);
        if (agregado) {
            nombresOrdenados.add(estudiante.getNombre());
            return true;
        }
        return false;
    }

    public boolean existeEstudiante(String id) {
        for (Estudiante e : estudiantes) {
            if (e.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public Estudiante obtenerEstudiante(String id) {
        for (Estudiante e : estudiantes) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }

    public void mostrarEstudiantes() {
        System.out.println("\n=== TODOS LOS ESTUDIANTES ===");
        for (Estudiante e : estudiantes) {
            System.out.println(e);
        }
        System.out.println("Total: " + estudiantes.size() + " estudiantes");
    }

    public void mostrarNombresOrdenados() {
        System.out.println("\n=== NOMBRES ORDENADOS ALFABETICAMENTE ===");
        int i = 1;
        for (String nombre : nombresOrdenados) {
            System.out.println(i + ". " + nombre);
            i++;
        }
    }

    public int contarEstudiantes() {
        return estudiantes.size();
    }

    public void estudiantesConPromedioAlto(double minimoPromedio) {
        System.out.println("\n=== ESTUDIANTES CON PROMEDIO >= " + minimoPromedio + " ===");
        for (Estudiante e : estudiantes) {
            if (e.getPromedio() >= minimoPromedio) {
                System.out.println(e.getNombre() + " - Promedio: " + e.getPromedio());
            }
        }
    }

    public boolean eliminarEstudiante(String id) {
        Estudiante aEliminar = obtenerEstudiante(id);
        if (aEliminar != null) {
            estudiantes.remove(aEliminar);
            nombresOrdenados.remove(aEliminar.getNombre());
            return true;
        }
        return false;
    }
}

public class Ejercicio20_solucion {
    public static void main(String[] args) {
        System.out.println("=== GESTION DE ESTUDIANTES ===\n");

        GestorEstudiantes gestor = new GestorEstudiantes();

        // Agregar 5 estudiantes
        Estudiante e1 = new Estudiante("E001", "Juan Perez", 20, 8.5);
        Estudiante e2 = new Estudiante("E002", "Maria Garcia", 22, 9.2);
        Estudiante e3 = new Estudiante("E003", "Ana Lopez", 21, 9.5);
        Estudiante e4 = new Estudiante("E004", "Carlos Rodriguez", 23, 7.8);
        Estudiante e5 = new Estudiante("E005", "Pedro Martinez", 20, 8.0);

        if (gestor.agregarEstudiante(e1)) {
            System.out.println("Estudiante agregado: " + e1.getId() + " - " + e1.getNombre());
        }
        if (gestor.agregarEstudiante(e2)) {
            System.out.println("Estudiante agregado: " + e2.getId() + " - " + e2.getNombre());
        }
        if (gestor.agregarEstudiante(e3)) {
            System.out.println("Estudiante agregado: " + e3.getId() + " - " + e3.getNombre());
        }
        if (gestor.agregarEstudiante(e4)) {
            System.out.println("Estudiante agregado: " + e4.getId() + " - " + e4.getNombre());
        }
        if (gestor.agregarEstudiante(e5)) {
            System.out.println("Estudiante agregado: " + e5.getId() + " - " + e5.getNombre());
        }

        // Intentar agregar duplicado (mismo ID E002)
        Estudiante duplicado = new Estudiante("E002", "Otra Maria", 25, 6.0);
        if (!gestor.agregarEstudiante(duplicado)) {
            System.out.println("Estudiante " + duplicado.getId() + " ya existe (duplicado ignorado)");
        }

        // Mostrar todos los estudiantes
        gestor.mostrarEstudiantes();

        // Mostrar nombres ordenados
        gestor.mostrarNombresOrdenados();

        // Buscar un estudiante especifico
        System.out.println("\n=== BUSCAR ESTUDIANTE: E003 ===");
        Estudiante encontrado = gestor.obtenerEstudiante("E003");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.getNombre() + " - " + encontrado.getEdad() + " anios - Promedio: " + encontrado.getPromedio());
        } else {
            System.out.println("Estudiante no encontrado.");
        }

        // Filtrar estudiantes con promedio alto
        gestor.estudiantesConPromedioAlto(9.0);

        // Eliminar un estudiante
        System.out.println("\n=== ELIMINAR ESTUDIANTE E005 ===");
        if (gestor.eliminarEstudiante("E005")) {
            System.out.println("Estudiante E005 eliminado");
        } else {
            System.out.println("Estudiante no encontrado.");
        }
        System.out.println("Total restante: " + gestor.contarEstudiantes() + " estudiantes");
    }
}
