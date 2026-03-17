package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 106: STRATEGY DE HASH
 * ============================================
 *
 * OBJETIVO: Strategy para distintos algoritmos de hash (simulados).
 *
 * INSTRUCCIONES:
 * 1. Crear interface HashStrategy con:
 *    - String hashear(String texto)
 *    - String getNombre()
 *    - int getLongitudSalida()
 *
 * 2. Crear implementaciones (simuladas, no usar MessageDigest real):
 *
 *    HashSimpleStrategy:
 *    - hashear: suma códigos de caracteres módulo 10000, retorna "H" + numero
 *    - getNombre(): "Simple"
 *    - getLongitudSalida(): 6
 *
 *    HashRot13Strategy:
 *    - hashear: aplicar ROT13 al texto y luego longitud
 *    - getNombre(): "ROT13"
 *
 *    HashSumaStrategy:
 *    - hashear: suma (char*i) para cada posición i, módulo 99999
 *    - getNombre(): "Suma ponderada"
 *
 *    HashFletcherStrategy (simulado):
 *    - Dos sumas: s1 += char, s2 += s1; retorna s1%256 + "-" + s2%256
 *    - getNombre(): "Fletcher"
 *
 * 3. Crear clase Hasher (Contexto):
 *    - HashStrategy estrategia
 *    - setEstrategia(HashStrategy s)
 *    - String hash(String texto): delega
 *    - getInfo(): nombre y longitud de salida
 *
 * 4. En el main:
 *    - Hashear "hola" con cada estrategia
 *    - Mostrar resultado y nombre
 *
 * SALIDA ESPERADA:
 * === HASH STRATEGY ===
 * Texto: hola
 * Simple: H0414
 * ROT13: 4
 * Suma ponderada: 32541
 * Fletcher: 104-408
 */

public class Ejercicio106_HashStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface HashStrategy e implementaciones

// TODO: Crear clase Hasher (Contexto)
