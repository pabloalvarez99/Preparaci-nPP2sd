package Nivel0_Ruteo;

/**
 * ============================================
 * EJERCICIO RUTEO 03: PATRÓN SINGLETON
 * ============================================
 *
 * INSTRUCCIONES:
 * Sigue la ejecución y determina qué valores se imprimen.
 *
 * PREGUNTAS:
 * 1. ¿Cuántas instancias de Sistema se crean?
 * 2. ¿Qué se imprime en consola?
 */

class Sistema {
    private static Sistema instance = null;
    private int contador = 0;

    private Sistema() {
        System.out.println("Constructor Sistema ejecutado");
        contador = 10;
    }

    public static Sistema getInstance() {
        System.out.println("getInstance() llamado");
        if (instance == null) {
            System.out.println("Creando nueva instancia...");
            instance = new Sistema();
        }
        return instance;
    }

    public void incrementar() {
        contador++;
        System.out.println("Contador: " + contador);
    }

    public int getContador() {
        return contador;
    }
}

public class Ruteo03_Singleton {

    public static void main(String[] args) {
        System.out.println("=== INICIO ===");

        Sistema s1 = Sistema.getInstance();
        s1.incrementar();

        Sistema s2 = Sistema.getInstance();
        s2.incrementar();

        Sistema s3 = Sistema.getInstance();
        s3.incrementar();

        System.out.println("s1 == s2? " + (s1 == s2));
        System.out.println("s2 == s3? " + (s2 == s3));

        System.out.println("Contador final: " + s1.getContador());
        System.out.println("=== FIN ===");
    }
}

/*
 * ESPACIO PARA TU RESPUESTA:
 *
 * ¿Cuántas instancias se crean? ________
 *
 * Salida en consola:
 * 1. ____________________________
 * 2. ____________________________
 * 3. ____________________________
 * ... (continúa)
 *
 *
 *
 *
 *
 *
 *
 *
 * SOLUCIÓN:
 *
 * Solo se crea 1 instancia (Singleton)
 *
 * === INICIO ===
 * getInstance() llamado
 * Creando nueva instancia...
 * Constructor Sistema ejecutado
 * Contador: 11
 * getInstance() llamado
 * Contador: 12
 * getInstance() llamado
 * Contador: 13
 * s1 == s2? true
 * s2 == s3? true
 * Contador final: 13
 * === FIN ===
 *
 * EXPLICACIÓN:
 * - Solo la primera llamada a getInstance() crea la instancia
 * - Las siguientes llamadas retornan la misma instancia
 * - Por eso s1, s2, s3 son el MISMO objeto (referencias iguales)
 * - El contador se acumula porque es la misma instancia
 */
