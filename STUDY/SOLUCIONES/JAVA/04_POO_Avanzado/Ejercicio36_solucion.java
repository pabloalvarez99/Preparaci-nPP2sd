/*
 * EJERCICIO 36 - SOLUCION: Collections Avanzadas - TreeMap, PriorityQueue, Deque
 *
 * Implementa:
 * 1. TreeMap: mapa ordenado, navegacion, range queries
 * 2. PriorityQueue: tareas con prioridades, Top K elementos
 * 3. Deque: operaciones en ambos extremos, como Stack, como Queue
 * 4. Aplicacion practica: sistema de hospital
 */

import java.util.*;

// ========================================
// CLASE TAREA (Para PriorityQueue)
// ========================================

enum Prioridad {
    BAJA(3), MEDIA(2), ALTA(1);

    private int nivel;

    Prioridad(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }
}

class Tarea implements Comparable<Tarea> {
    private String descripcion;
    private Prioridad prioridad;

    public Tarea(String descripcion, Prioridad prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    @Override
    public int compareTo(Tarea otra) {
        return Integer.compare(this.prioridad.getNivel(), otra.prioridad.getNivel());
    }

    @Override
    public String toString() {
        return String.format("[%s] %s", prioridad, descripcion);
    }
}

// ========================================
// CLASE PACIENTE (Para sistema de hospital)
// ========================================

class Paciente implements Comparable<Paciente> {
    private String nombre;
    private Prioridad prioridad;
    private int numeroLlegada;

    private static int contadorLlegada = 0;

    public Paciente(String nombre, Prioridad prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.numeroLlegada = contadorLlegada++;
    }

    public String getNombre() {
        return nombre;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    @Override
    public int compareTo(Paciente otro) {
        int compPrioridad = this.prioridad.getNivel() - otro.prioridad.getNivel();
        if (compPrioridad != 0) {
            return compPrioridad;
        }
        return this.numeroLlegada - otro.numeroLlegada;
    }

    @Override
    public String toString() {
        return String.format("%s (Prioridad: %s)", nombre, prioridad);
    }
}

// ========================================
// CLASE PRINCIPAL
// ========================================

public class Ejercicio36_solucion {
    public static void main(String[] args) {
        System.out.println("=== COLLECTIONS AVANZADAS - TREEMAP, PRIORITYQUEUE, DEQUE ===\n");

        // ========================================
        // TREEMAP: MAPA ORDENADO
        // ========================================
        System.out.println("=== TREEMAP: MAPA ORDENADO ===");
        System.out.println("Insertando estudiantes en orden aleatorio...");

        TreeMap<String, Double> estudiantes = new TreeMap<>();
        estudiantes.put("Juan", 85.5);
        System.out.println("Agregado: Juan (85.5)");
        estudiantes.put("Maria", 92.0);
        System.out.println("Agregado: Maria (92.0)");
        estudiantes.put("Carlos", 78.5);
        System.out.println("Agregado: Carlos (78.5)");
        estudiantes.put("Ana", 95.0);
        System.out.println("Agregado: Ana (95.0)");

        System.out.println("\nTreeMap (ordenado por nombre):");
        for (Map.Entry<String, Double> entry : estudiantes.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Navegacion
        System.out.println("\nNavegacion:");
        System.out.println("Primer estudiante: " + estudiantes.firstKey());
        System.out.println("Ultimo estudiante: " + estudiantes.lastKey());
        System.out.println("Despues de Carlos: " + estudiantes.higherKey("Carlos"));
        System.out.println("Antes de Maria: " + estudiantes.lowerKey("Maria"));

        // Range queries
        System.out.println("\nRange queries:");
        System.out.println("Estudiantes desde B hasta K:");
        Map<String, Double> rango = estudiantes.subMap("B", "K");
        for (Map.Entry<String, Double> entry : rango.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println();

        // ========================================
        // PRIORITYQUEUE: COLA DE PRIORIDAD
        // ========================================
        System.out.println("=== PRIORITYQUEUE: COLA DE PRIORIDAD ===");
        System.out.println("Sistema de tareas con prioridades...\n");

        PriorityQueue<Tarea> tareas = new PriorityQueue<>();

        System.out.println("Agregando tareas:");
        tareas.add(new Tarea("Bug critico", Prioridad.ALTA));
        System.out.println("- Tarea: Bug critico (Prioridad: ALTA)");

        tareas.add(new Tarea("Documentacion", Prioridad.BAJA));
        System.out.println("- Tarea: Documentacion (Prioridad: BAJA)");

        tareas.add(new Tarea("Feature nuevo", Prioridad.MEDIA));
        System.out.println("- Tarea: Feature nuevo (Prioridad: MEDIA)");

        tareas.add(new Tarea("Optimizacion", Prioridad.MEDIA));
        System.out.println("- Tarea: Optimizacion (Prioridad: MEDIA)");

        System.out.println("\nProcesando tareas por prioridad:");
        int contador = 1;
        while (!tareas.isEmpty()) {
            Tarea tarea = tareas.poll();
            System.out.println(contador++ + ". " + tarea);
        }

        System.out.println();

        // ========================================
        // PRIORITYQUEUE: Top K elementos
        // ========================================
        System.out.println("=== PRIORITYQUEUE: TOP 3 NUMEROS MAS GRANDES ===");
        int[] numeros = {5, 2, 8, 1, 9, 3, 7, 4, 6};

        PriorityQueue<Integer> topK = new PriorityQueue<>(3);

        System.out.print("Array: ");
        for (int num : numeros) {
            System.out.print(num + " ");

            topK.offer(num);
            if (topK.size() > 3) {
                topK.poll();
            }
        }

        System.out.println("\n\nTop 3 numeros mas grandes:");
        List<Integer> resultado = new ArrayList<>(topK);
        Collections.sort(resultado, Collections.reverseOrder());
        for (int i = 0; i < resultado.size(); i++) {
            System.out.println((i + 1) + ". " + resultado.get(i));
        }

        System.out.println();

        // ========================================
        // DEQUE: COLA DE DOBLE EXTREMO
        // ========================================
        System.out.println("=== DEQUE: COLA DE DOBLE EXTREMO ===");
        System.out.println("Operaciones basicas:");

        Deque<String> deque = new ArrayDeque<>();

        deque.addLast("A");
        deque.addLast("B");
        deque.addFirst("C");
        System.out.print("Agregar al inicio: [");
        System.out.print(String.join(", ", deque));
        System.out.println("]");

        deque.addLast("D");
        deque.addLast("E");
        System.out.print("Agregar al final: [");
        System.out.print(String.join(", ", deque));
        System.out.println("]");

        String primero = deque.removeFirst();
        System.out.print("Remover del inicio: " + primero + " -> [");
        System.out.print(String.join(", ", deque));
        System.out.println("]");

        String ultimo = deque.removeLast();
        System.out.print("Remover del final: " + ultimo + " -> [");
        System.out.print(String.join(", ", deque));
        System.out.println("]");

        System.out.println();

        // DEQUE COMO STACK
        System.out.println("Uso como Stack (LIFO):");
        Deque<Integer> stack = new ArrayDeque<>();

        System.out.print("Push: ");
        for (int i = 1; i <= 3; i++) {
            stack.push(i);
            System.out.print(i + (i < 3 ? ", " : ""));
        }
        System.out.println();

        System.out.print("Pop: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
            if (!stack.isEmpty()) System.out.print(", ");
        }
        System.out.println("\n");

        // DEQUE COMO QUEUE
        System.out.println("Uso como Queue (FIFO):");
        Deque<String> queue = new ArrayDeque<>();

        System.out.print("Enqueue: ");
        String[] elementos = {"A", "B", "C"};
        for (String elem : elementos) {
            queue.offerLast(elem);
            System.out.print(elem + (elem.equals("C") ? "" : ", "));
        }
        System.out.println();

        System.out.print("Dequeue: ");
        while (!queue.isEmpty()) {
            System.out.print(queue.pollFirst());
            if (!queue.isEmpty()) System.out.print(", ");
        }
        System.out.println("\n");

        // ========================================
        // APLICACION PRACTICA: SISTEMA DE HOSPITAL
        // ========================================
        System.out.println("=== APLICACION PRACTICA: SISTEMA DE HOSPITAL ===");
        System.out.println("Sistema de emergencias medicas\n");

        PriorityQueue<Paciente> colaEmergencia = new PriorityQueue<>();
        TreeMap<String, String> registroPacientes = new TreeMap<>();
        Deque<String> historialAtencion = new ArrayDeque<>();

        System.out.println("Pacientes registrados:");
        Paciente[] pacientes = {
            new Paciente("Juan", Prioridad.MEDIA),
            new Paciente("Maria", Prioridad.ALTA),
            new Paciente("Carlos", Prioridad.BAJA),
            new Paciente("Ana", Prioridad.ALTA)
        };

        for (Paciente p : pacientes) {
            colaEmergencia.offer(p);
            registroPacientes.put(p.getNombre(), p.getPrioridad().toString());
            System.out.println("  " + p);
        }

        System.out.println("\nAtendiendo pacientes por prioridad:");
        while (!colaEmergencia.isEmpty()) {
            Paciente p = colaEmergencia.poll();
            System.out.println("  Atendiendo: " + p.getNombre() + " (" + p.getPrioridad() + ")");
            historialAtencion.addLast(p.getNombre());
        }

        System.out.println("\nHistorial de atencion (Deque):");
        int i = 1;
        for (String nombre : historialAtencion) {
            System.out.println(i++ + ". " + nombre);
        }

        System.out.println("\nRegistro completo (TreeMap ordenado):");
        for (Map.Entry<String, String> entry : registroPacientes.entrySet()) {
            System.out.println("- " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
