/*
 * EJERCICIO 35 - SOLUCION: Threads Basicos - Programacion Concurrente
 *
 * Implementa:
 * 1. Threads con Runnable (TareaSimple)
 * 2. Race condition: ContadorNoSeguro vs ContadorSeguro (synchronized)
 * 3. join() con Trabajador
 * 4. Descarga paralela de archivos
 * 5. Lambda threads, daemon threads
 */

import java.util.*;

// ========================================
// EJEMPLO 1: Thread simple con Runnable
// ========================================

class TareaSimple implements Runnable {
    private String nombre;
    private int numTareas;

    public TareaSimple(String nombre, int numTareas) {
        this.nombre = nombre;
        this.numTareas = numTareas;
    }

    @Override
    public void run() {
        System.out.println("[" + nombre + "] Iniciado");

        for (int i = 1; i <= numTareas; i++) {
            System.out.println("[" + nombre + "] Ejecutando tarea " + i + "/" + numTareas);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("[" + nombre + "] Interrumpido");
                return;
            }
        }

        System.out.println("[" + nombre + "] Completado");
    }
}

// ========================================
// EJEMPLO 2: Contador NO thread-safe
// ========================================

class ContadorNoSeguro {
    private int count = 0;

    public void incrementar() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

// ========================================
// EJEMPLO 3: Contador thread-safe
// ========================================

class ContadorSeguro {
    private int count = 0;

    public synchronized void incrementar() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}

// ========================================
// EJEMPLO 4: Trabajador con join
// ========================================

class Trabajador implements Runnable {
    private String nombre;

    public Trabajador(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        System.out.println("[" + nombre + "] Trabajando...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("[" + nombre + "] Terminado");
    }
}

// ========================================
// EJEMPLO 5: Descarga de archivos
// ========================================

class DescargaArchivo implements Runnable {
    private String nombreArchivo;
    private int tamanoMB;

    public DescargaArchivo(String nombreArchivo, int tamanoMB) {
        this.nombreArchivo = nombreArchivo;
        this.tamanoMB = tamanoMB;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();

        for (int porcentaje = 0; porcentaje <= 100; porcentaje += 25) {
            System.out.printf("[%s] Descargando %s... %d%%%n",
                threadName, nombreArchivo, porcentaje);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("[" + threadName + "] Descarga interrumpida");
                return;
            }
        }

        System.out.println("[" + threadName + "] " + nombreArchivo + " completado");
    }
}

// ========================================
// CLASE PRINCIPAL
// ========================================

public class Ejercicio35_solucion {
    public static void main(String[] args) {
        System.out.println("=== THREADS BASICOS - PROGRAMACION CONCURRENTE ===\n");

        // CREACION DE THREADS
        System.out.println("=== CREACION DE THREADS ===");
        System.out.println("Thread principal: " + Thread.currentThread().getName());
        System.out.println();

        System.out.println("Iniciando threads...");

        Thread t1 = new Thread(new TareaSimple("Thread-1", 5));
        Thread t2 = new Thread(new TareaSimple("Thread-2", 5));
        Thread t3 = new Thread(new TareaSimple("Thread-3", 5));

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println();

        // RACE CONDITION (SIN SINCRONIZACION)
        System.out.println("=== RACE CONDITION (SIN SINCRONIZACION) ===");
        System.out.println("Iniciando 10 threads para incrementar contador...");

        ContadorNoSeguro contadorNoSeguro = new ContadorNoSeguro();
        Thread[] threadsNoSeguros = new Thread[10];

        for (int i = 0; i < 10; i++) {
            threadsNoSeguros[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    contadorNoSeguro.incrementar();
                }
            });
            threadsNoSeguros[i].start();
        }

        for (Thread t : threadsNoSeguros) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Valor final esperado: 10000");
        System.out.println("Valor final obtenido: " + contadorNoSeguro.getCount() +
            (contadorNoSeguro.getCount() == 10000 ? " (CORRECTO)" : " (INCORRECTO - race condition)"));
        System.out.println();

        // CON SINCRONIZACION
        System.out.println("=== CON SINCRONIZACION ===");
        System.out.println("Iniciando 10 threads para incrementar contador sincronizado...");

        ContadorSeguro contadorSeguro = new ContadorSeguro();
        Thread[] threadsSeguros = new Thread[10];

        for (int i = 0; i < 10; i++) {
            threadsSeguros[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    contadorSeguro.incrementar();
                }
            });
            threadsSeguros[i].start();
        }

        for (Thread t : threadsSeguros) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Valor final esperado: 10000");
        System.out.println("Valor final obtenido: " + contadorSeguro.getCount() +
            (contadorSeguro.getCount() == 10000 ? " (CORRECTO)" : " (INCORRECTO)"));
        System.out.println();

        // METODO JOIN
        System.out.println("=== METODO JOIN ===");
        System.out.println("Thread principal esperando a trabajadores...");

        Thread trabajador1 = new Thread(new Trabajador("Trabajador-1"));
        Thread trabajador2 = new Thread(new Trabajador("Trabajador-2"));

        trabajador1.start();
        trabajador2.start();

        try {
            trabajador1.join();
            trabajador2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Todos los trabajadores terminaron");
        System.out.println();

        // DESCARGA PARALELA
        System.out.println("=== DESCARGA PARALELA DE ARCHIVOS ===");
        System.out.println("Descargando 5 archivos en paralelo...");

        long inicio = System.currentTimeMillis();

        Thread[] descargas = new Thread[5];
        for (int i = 0; i < 5; i++) {
            descargas[i] = new Thread(
                new DescargaArchivo("archivo" + (i + 1) + ".zip", 100),
                "Descarga-" + (i + 1)
            );
            descargas[i].start();
        }

        for (Thread descarga : descargas) {
            try {
                descarga.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long fin = System.currentTimeMillis();
        double tiempoSegundos = (fin - inicio) / 1000.0;

        System.out.println("\nTodas las descargas completadas en " + tiempoSegundos + " segundos");
        System.out.println();

        // LAMBDA THREADS
        System.out.println("=== THREADS CON LAMBDAS (Java 8+) ===");

        Thread lambdaThread = new Thread(() -> {
            System.out.println("Thread ejecutado con lambda");
            System.out.println("Thread actual: " + Thread.currentThread().getName());
        });

        lambdaThread.setName("Lambda-Thread");
        lambdaThread.start();

        try {
            lambdaThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println();

        // DAEMON THREADS
        System.out.println("=== DAEMON THREADS ===");

        Thread daemonThread = new Thread(() -> {
            System.out.println("Daemon thread iniciado");
            try {
                Thread.sleep(5000);
                System.out.println("Daemon thread terminado");
            } catch (InterruptedException e) {
                System.out.println("Daemon interrumpido");
            }
        });

        daemonThread.setDaemon(true);
        daemonThread.start();

        System.out.println("Thread principal terminando...");
        System.out.println("(JVM no esperara al daemon thread)");
    }
}
