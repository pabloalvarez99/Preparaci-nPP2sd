package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 190: ESTADOS (POLIMORFISMO - WORKFLOW)
 * ============================================
 *
 * OBJETIVO: Diferentes estados de un documento con transiciones.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Estado con:
 *    - String getNombre()
 *    - boolean puedePasarA(Estado siguiente)
 *    - void onEntrar(Documento d)
 *    - void onSalir(Documento d)
 *
 * 2. Crear implementaciones (onEntrar/onSalir imprimen o actualizan):
 *    - Borrador: puede pasar a "En revisión" o "Archivado"
 *    - EnRevision: puede pasar a "Aprobado" o "Borrador"
 *    - Aprobado: puede pasar a "Publicado" o "Rechazado"
 *    - Publicado: puede pasar a "Archivado"
 *    - Rechazado: puede pasar a "Borrador"
 *    - Archivado: final
 *
 * 3. Crear clase Documento con:
 *    - id, titulo, estadoActual (Estado)
 *    - setEstado(Estado e): solo si estadoActual.puedePasarA(e)
 *    - getEstadoNombre(): estadoActual.getNombre()
 *
 * 4. Crear clase Workflow con:
 *    - ArrayList<Estado> historial (o Documento con lista de estados)
 *    - agregarEstado(Estado e)
 *    - getEstadosPosibles(): siguientes válidos desde actual
 *
 * 5. En el main:
 *    - Documento en Borrador -> En revisión -> Aprobado
 *
 * SALIDA ESPERADA:
 * Documento #1: Borrador
 * Transición a En revisión: OK
 * Transición a Aprobado: OK
 */

public class Ejercicio190_Estado {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Estado e implementaciones

// TODO: Crear clase Documento y Workflow
