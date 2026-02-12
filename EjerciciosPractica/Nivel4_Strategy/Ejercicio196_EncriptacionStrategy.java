package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 196: STRATEGY DE ENCRIPTACIÓN (SIMULADA)
 * ============================================
 *
 * OBJETIVO: Strategy para encriptar/desencriptar (métodos simples).
 *
 * INSTRUCCIONES:
 * 1. Crear interface EncriptacionStrategy con:
 *    - String encriptar(String texto)
 *    - String desencriptar(String texto)
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *    - CesarStrategy: desplazar N posiciones (clave en constructor)
 *    - InvertirStrategy: invertir string
 *    - Base64Strategy: usar Base64 (java.util.Base64) para codificar/decodificar
 *    - XORStrategy: XOR con clave (simulado byte a byte)
 *
 * 3. Crear clase Encriptador (Contexto):
 *    - EncriptacionStrategy estrategia
 *    - setEstrategia(EncriptacionStrategy s)
 *    - String encriptar(String texto)
 *    - String desencriptar(String texto)
 *
 * 4. En el main:
 *    - "hola" con César 3 -> "krod"
 *    - Desencriptar y verificar
 *
 * SALIDA ESPERADA:
 * Original: hola
 * César (3): krod
 * Desencriptado: hola
 */

public class Ejercicio196_EncriptacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface EncriptacionStrategy e implementaciones

// TODO: Crear clase Encriptador (Contexto)
