package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 108: STRATEGY DE REINTENTO
 * ============================================
 *
 * OBJETIVO: Strategy para políticas de reintento ante fallos.
 *
 * INSTRUCCIONES:
 * 1. Crear interface RetryStrategy con:
 *    - int getMaxReintentos()
 *    - long getEsperaMs(int numeroReintento)
 *    - boolean debeReintentar(int reintentoActual, Exception e)
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *
 *    RetryInmediatoStrategy:
 *    - getMaxReintentos(): 3
 *    - getEsperaMs(): 0 siempre
 *    - debeReintentar: true si reintentoActual < 3
 *    - getNombre(): "Inmediato"
 *
 *    RetryExponencialStrategy:
 *    - getEsperaMs(n): 100 * 2^n (100, 200, 400, 800...)
 *    - getMaxReintentos(): 5
 *    - getNombre(): "Exponencial"
 *
 *    RetryLinealStrategy:
 *    - getEsperaMs(n): 500 * n
 *    - getMaxReintentos(): 4
 *    - getNombre(): "Lineal"
 *
 *    RetrySoloFalloRedStrategy:
 *    - debeReintentar: true solo si e.getMessage() contiene "timeout" o "connection"
 *    - getMaxReintentos(): 3
 *    - getEsperaMs(n): 1000
 *
 * 3. Crear clase EjecutorConReintento (Contexto):
 *    - RetryStrategy estrategia
 *    - setEstrategia(RetryStrategy s)
 *    - ejecutar(Runnable accion): ejecuta accion, si lanza excepción reintenta según estrategia
 *    - (simular con contador de fallos o flag)
 *
 * 4. En el main:
 *    - Simular operación que falla 2 veces y luego tiene éxito
 *    - Probar con RetryInmediato y RetryExponencial
 *    - Mostrar tiempos de espera usados
 *
 * SALIDA ESPERADA:
 * === REINTENTO INMEDIATO ===
 * Intento 1: Fallo
 * Intento 2: Fallo
 * Intento 3: Éxito
 *
 * === REINTENTO EXPONENCIAL ===
 * Intento 1: Fallo - espera 100ms
 * Intento 2: Fallo - espera 200ms
 * Intento 3: Éxito
 */

public class Ejercicio108_RetryStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface RetryStrategy e implementaciones

// TODO: Crear clase EjecutorConReintento (Contexto)
