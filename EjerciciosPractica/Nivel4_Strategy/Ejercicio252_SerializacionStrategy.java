package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 252: STRATEGY DE SERIALIZACIÓN
 * ============================================
 *
 * OBJETIVO: Serializar un objeto simple (nombre, valor) en distintos formatos.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Dato con: clave (String), valor (String)
 *
 * 2. Crear interface SerializacionStrategy con:
 *    - String serializar(Dato d)
 *    - Dato deserializar(String s)
 *    - String getFormato()
 *
 * 3. Crear implementaciones (simuladas):
 *    - JSONStrategy: "{\"clave\":\"nombre\",\"valor\":\"X\"}"
 *    - CSVStrategy: "nombre,X"
 *    - KVStrategy: "nombre=X"
 *
 * 4. Crear clase Serializador (Contexto):
 *    - SerializacionStrategy estrategia
 *    - setEstrategia, serializar(Dato), deserializar(String)
 *
 * 5. En el main:
 *    - Dato ("user","admin"), serializar JSON y CSV
 *
 * SALIDA ESPERADA:
 * JSON: {"clave":"user","valor":"admin"}
 * CSV: user,admin
 */

public class Ejercicio252_SerializacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear Dato, interface SerializacionStrategy e implementaciones

// TODO: Crear clase Serializador (Contexto)
