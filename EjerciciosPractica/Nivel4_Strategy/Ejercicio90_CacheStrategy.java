package Nivel4_Strategy;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 90: STRATEGY DE CACHÉ
 * ============================================
 *
 * OBJETIVO: Strategy para políticas de reemplazo en caché.
 *
 * INSTRUCCIONES:
 * 1. Crear interface CacheStrategy con:
 *    - void agregar(String clave, String valor)
 *    - String obtener(String clave)
 *    - void limpiar()
 *    - int getTamanio()
 *    - String getNombre()
 *
 * 2. Crear implementaciones (cada una con capacidad máxima, ej. 3):
 *
 *    FIFOStrategy (First In First Out):
 *    - Al llenar, elimina el primero que entró
 *    - getNombre(): "FIFO"
 *
 *    LRUStrategy (Least Recently Used - simulado):
 *    - Al llenar, elimina el menos recientemente usado (el primero usado)
 *    - Llevar cuenta de "accesos" para simular
 *    - getNombre(): "LRU"
 *
 *    LFUStrategy (Least Frequently Used - simulado):
 *    - Al llenar, elimina el de menor cantidad de accesos
 *    - getNombre(): "LFU"
 *
 * 3. Crear clase Cache (Contexto):
 *    - CacheStrategy estrategia
 *    - setEstrategia(CacheStrategy s)
 *    - put(String clave, String valor): delega a agregar
 *    - get(String clave): delega a obtener
 *    - getInfo(): nombre de estrategia y tamaño actual
 *
 * 4. En el main:
 *    - Crear caché con capacidad 3
 *    - Probar FIFO: agregar A, B, C, luego D (debe salir A)
 *    - Probar LRU: agregar A, B, C; acceder A; agregar D (debe salir B)
 *    - Mostrar contenido después de cada operación
 *
 * SALIDA ESPERADA:
 * === CACHÉ FIFO (max 3) ===
 * put A, B, C -> [A, B, C]
 * put D -> [B, C, D] (A eliminado)
 *
 * === CACHÉ LRU ===
 * put A, B, C; get A; put D -> [A, C, D] (B eliminado - menos reciente)
 */

public class Ejercicio90_CacheStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface CacheStrategy e implementaciones (FIFO, LRU, LFU)

// TODO: Crear clase Cache (Contexto)
