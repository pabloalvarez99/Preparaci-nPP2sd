package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 250: STRATEGY DE VALIDACIÓN
 * ============================================
 *
 * OBJETIVO: Validar strings con distintas reglas (longitud, numérico, email).
 *
 * INSTRUCCIONES:
 * 1. Crear interface ValidacionStrategy con:
 *    - boolean validar(String valor)
 *    - String getMensajeError()
 *
 * 2. Crear implementaciones:
 *    - LongitudMinStrategy: mínimo N caracteres (constructor)
 *    - SoloNumerosStrategy
 *    - EmailSimpleStrategy: contiene @ y al menos un .
 *    - NoVacioStrategy
 *
 * 3. Crear clase Validador (Contexto):
 *    - ValidacionStrategy estrategia
 *    - setEstrategia(ValidacionStrategy s)
 *    - boolean validar(String valor): retorna estrategia.validar(valor)
 *    - String getError(): si no válido, mensaje de la estrategia
 *
 * 4. En el main:
 *    - Validar "abc" con longitud mínima 5 -> error
 *    - Validar "user@mail.com" con email -> ok
 *
 * SALIDA ESPERADA:
 * "abc" (long>=5): Error: Mínimo 5 caracteres
 * "user@mail.com": Válido
 */

public class Ejercicio250_ValidacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ValidacionStrategy e implementaciones

// TODO: Crear clase Validador (Contexto)
