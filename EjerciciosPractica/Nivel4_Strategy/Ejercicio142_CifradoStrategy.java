package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 142: STRATEGY DE CIFRADO (SIMULADO)
 * ============================================
 *
 * OBJETIVO: Strategy para cifrar/descifrar con distintos métodos (simulados).
 *
 * INSTRUCCIONES:
 * 1. Crear interface CifradoStrategy con:
 *    - String cifrar(String texto, String clave)
 *    - String descifrar(String texto, String clave)
 *    - String getNombre()
 *
 * 2. Crear implementaciones (simuladas):
 *
 *    CifradoCesar: desplazar cada letra N posiciones (clave = número)
 *    - cifrar: "abc" + 3 = "def"
 *
 *    CifradoInvertir: invertir el string
 *
 *    CifradoROT13: igual que César con 13
 *
 *    CifradoXOR (simulado): XOR cada char con clave (repetida)
 *
 * 3. Crear clase Cifrador (Contexto):
 *    - CifradoStrategy estrategia
 *    - setEstrategia(CifradoStrategy s)
 *    - String cifrar(String texto, String clave)
 *    - String descifrar(String texto, String clave)
 *
 * 4. En el main:
 *    - Cifrar "hola" con César clave "3"
 *    - Descifrar resultado
 *
 * SALIDA ESPERADA:
 * Texto: hola
 * César (3): krod
 * Descifrado: hola
 */

public class Ejercicio142_CifradoStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface CifradoStrategy e implementaciones

// TODO: Crear clase Cifrador (Contexto)
