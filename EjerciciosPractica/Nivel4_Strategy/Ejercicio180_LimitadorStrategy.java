package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 180: STRATEGY DE LIMITADOR (RATE LIMIT)
 * ============================================
 *
 * OBJETIVO: Strategy para limitar solicitudes (simulado).
 *
 * INSTRUCCIONES:
 * 1. Crear interface LimitadorStrategy con:
 *    - boolean permitir()
 *    - void reset()
 *    - String getNombre()
 *
 * 2. Crear implementaciones (estado interno: contador, último reset):
 *    - LimitadorFijo: max N solicitudes, permitir() mientras contador < N
 *    - LimitadorVentana: max N por ventana de T segundos (simular con contador y tiempo)
 *    - LimitadorSinLimite: permitir() siempre true
 *    - LimitadorBurst: permite N rápidas, luego 1 cada M ms (simplificado)
 *
 * 3. Crear clase RateLimiter (Contexto):
 *    - LimitadorStrategy estrategia
 *    - setEstrategia(LimitadorStrategy s)
 *    - boolean intentarAcceso()
 *
 * 4. En el main:
 *    - LimitadorFijo(3): permitir 3, cuarta debe ser false
 *
 * SALIDA ESPERADA:
 * Limitador Fijo (max 3):
 * Intento 1: OK
 * Intento 2: OK
 * Intento 3: OK
 * Intento 4: RECHAZADO
 * Reset -> Intento 5: OK
 */

public class Ejercicio180_LimitadorStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface LimitadorStrategy e implementaciones

// TODO: Crear clase RateLimiter (Contexto)
