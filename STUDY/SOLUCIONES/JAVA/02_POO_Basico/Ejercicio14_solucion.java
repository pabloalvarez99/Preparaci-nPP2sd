/*
 * ========================================
 * EJERCICIO 14: Introduccion a ArrayList (Listas Dinamicas)
 * DIFICULTAD: (Avanzado)
 * ========================================
 *
 * OBJETIVO:
 * Aprender a usar ArrayList, la estructura de datos mas comun en Java.
 * ArrayList es una lista dinamica que crece automaticamente.
 *
 * INSTRUCCIONES:
 * 1. Importa ArrayList: import java.util.ArrayList;
 *
 * 2. Crea una clase "Tarea" con:
 *    - Atributos privados: descripcion (String), completada (boolean)
 *    - Constructor que reciba la descripcion (completada empieza en false)
 *    - Getter para descripcion
 *    - Getter para completada
 *    - Metodo "completar()" - marca la tarea como completada
 *    - Metodo "toString()" - retorna "[X] descripcion" si completada, "[ ] descripcion" si no
 *
 * 3. Crea una clase "ListaTareas" con:
 *    - Atributo privado: tareas (ArrayList<Tarea>)
 *    - Constructor sin parametros (inicializa el ArrayList vacio)
 *    - Metodo "agregarTarea(String descripcion)" - crea y agrega una nueva tarea
 *    - Metodo "completarTarea(int indice)" - marca la tarea en ese indice como completada
 *    - Metodo "eliminarTarea(int indice)" - elimina la tarea en ese indice
 *    - Metodo "mostrarTareas()" - muestra todas las tareas con su indice
 *    - Metodo "cantidadPendientes()" - retorna cuantas tareas NO estan completadas
 *    - Metodo "limpiarCompletadas()" - elimina todas las tareas completadas
 *
 * 4. En el main:
 *    - Crea una lista de tareas
 *    - Agrega 5 tareas
 *    - Completa algunas tareas
 *    - Muestra la lista
 *    - Muestra estadisticas
 *    - Limpia las completadas
 *    - Muestra la lista nuevamente
 *
 * CONCEPTOS NUEVOS:
 * - ArrayList<T> (coleccion dinamica)
 * - Genericos basicos: <Tarea>
 * - Importar clases: import java.util.ArrayList
 * - Metodos de ArrayList: add(), get(), remove(), size()
 * - Recorrido inverso para eliminar durante iteracion
 */

import java.util.ArrayList;

class Tarea {
    private String descripcion;
    private boolean completada;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.completada = false;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isCompletada() {
        // NOTA: Para boolean, la convencion Java es "is" en vez de "get"
        // isCompletada() en vez de getCompletada()
        return completada;
    }

    public void completar() {
        this.completada = true;
    }

    @Override
    public String toString() {
        if (completada) {  // No necesitas "== true", ya es boolean
            return "[X] " + descripcion;
        } else {
            return "[ ] " + descripcion;
        }
    }
}

class ListaTareas {
    private ArrayList<Tarea> tareas;

    public ListaTareas() {
        tareas = new ArrayList<>();
    }

    // Crea una Tarea nueva y la agrega al ArrayList
    public void agregarTarea(String descripcion) {
        Tarea tarea = new Tarea(descripcion);
        tareas.add(tarea);
    }

    // Marca como completada la tarea en la posicion dada
    public void completarTarea(int indice) {
        if (indice >= 0 && indice < tareas.size()) {
            tareas.get(indice).completar();
        } else {
            System.out.println("Error: indice " + indice + " fuera de rango");
        }
    }

    // Elimina la tarea en la posicion dada
    public void eliminarTarea(int indice) {
        if (indice >= 0 && indice < tareas.size()) {
            tareas.remove(indice);
        } else {
            System.out.println("Error: indice " + indice + " fuera de rango");
        }
    }

    // Muestra todas las tareas con su numero de indice
    public void mostrarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("  (No hay tareas)");
            return;
        }
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println("  " + i + ". " + tareas.get(i));
            // tareas.get(i) llama automaticamente a toString()
        }
    }

    // Cuenta cuantas tareas NO estan completadas
    public int cantidadPendientes() {
        int pendientes = 0;
        for (int i = 0; i < tareas.size(); i++) {
            if (!tareas.get(i).isCompletada()) {
                pendientes++;
            }
        }
        return pendientes;
    }

    // Retorna el total de tareas
    public int cantidadTotal() {
        return tareas.size();
    }

    // Elimina TODAS las tareas que esten completadas
    // CLAVE: Recorrer en ORDEN INVERSO para no saltarse elementos al borrar
    public void limpiarCompletadas() {
        // Si recorres de 0 a size(), al hacer remove(i) los indices
        // se desplazan y te saltas el siguiente elemento.
        // Solucion: recorrer de atras hacia adelante (size()-1 a 0).
        for (int i = tareas.size() - 1; i >= 0; i--) {
            if (tareas.get(i).isCompletada()) {
                tareas.remove(i);
            }
        }
    }
}

public class Ejercicio14_solucion {
    public static void main(String[] args) {
        // 1. Crear lista de tareas
        ListaTareas lista = new ListaTareas();

        // 2. Agregar 5 tareas
        lista.agregarTarea("Estudiar Java POO");
        lista.agregarTarea("Hacer ejercicio 14");
        lista.agregarTarea("Revisar apuntes de ArrayList");
        lista.agregarTarea("Practicar con arrays");
        lista.agregarTarea("Leer documentacion de Java");

        // 3. Mostrar lista inicial
        System.out.println("====== Lista de Tareas ======");
        lista.mostrarTareas();
        System.out.println("Pendientes: " + lista.cantidadPendientes()
                + " de " + lista.cantidadTotal());

        // 4. Completar algunas tareas (indices 0, 2 y 4)
        System.out.println("\n--- Completando tareas 0, 2 y 4 ---");
        lista.completarTarea(0);
        lista.completarTarea(2);
        lista.completarTarea(4);

        // 5. Mostrar lista actualizada
        System.out.println("\n====== Lista Actualizada ======");
        lista.mostrarTareas();
        System.out.println("Pendientes: " + lista.cantidadPendientes()
                + " de " + lista.cantidadTotal());

        // 6. Limpiar completadas
        System.out.println("\n--- Limpiando tareas completadas ---");
        lista.limpiarCompletadas();

        // 7. Mostrar lista final
        System.out.println("\n====== Lista Final ======");
        lista.mostrarTareas();
        System.out.println("Pendientes: " + lista.cantidadPendientes()
                + " de " + lista.cantidadTotal());
    }
}

/*
 * PROBLEMAS DEL EJERCICIO ORIGINAL:
 *
 * 1. cantidadPendientes() estaba incompleto: tenia un for vacio sin logica.
 *    Solucion: contar las tareas donde isCompletada() == false.
 *
 * 2. Faltaba completamente el metodo limpiarCompletadas().
 *
 * 3. Faltaba la clase main (Ejercicio14).
 *
 * 4. No se validaban indices en completarTarea() y eliminarTarea().
 *    Sin validacion, un indice invalido lanza ArrayIndexOutOfBoundsException.
 *
 * CONCEPTO CLAVE - RECORRIDO INVERSO:
 * Cuando eliminas elementos de un ArrayList dentro de un for, los indices
 * se desplazan. Ejemplo con lista [A, B, C]:
 *   - i=0: eliminas A -> lista queda [B, C]
 *   - i=1: accedes a C (B en indice 0 se salto!)
 * Solucion: recorrer de atras hacia adelante (i = size()-1 ... 0)
 *   - i=2: eliminas C -> [A, B]
 *   - i=1: verificas B
 *   - i=0: verificas A
 * Asi nunca te saltas elementos.
 */
