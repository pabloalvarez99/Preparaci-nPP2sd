package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 212: FACTORY DE EVENTOS
 * ============================================
 *
 * OBJETIVO: Crear eventos desde string "tipo|fecha|descripcion|extra".
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Evento con:
 *    - id (auto), fecha (String), descripcion
 *    - Método abstracto String getTipo()
 *    - Método abstracto String getDetalle()
 *
 * 2. Crear subclases:
 *    - EventoReunion: lugar, asistentes
 *    - EventoCumple: nombreHomenajeado, edad
 *    - EventoLlamada: duracionMinutos, numero
 *
 * 3. Crear EventoFactory:
 *    - fromString(String linea): "REUNION|2024-01-15|Planificación|Sala A|5"
 *    - Tipos: REUNION, CUMPLE, LLAMADA
 *
 * 4. Crear Calendario con ArrayList<Evento>:
 *    - agregar(Evento e), cargarDesdeArchivo(ArrayList<String> lineas)
 *    - listarPorTipo(String tipo)
 *
 * 5. En el main:
 *    - Cargar 2-3 eventos desde strings
 *
 * SALIDA ESPERADA:
 * Eventos cargados: 3
 * REUNION: Planificación @ Sala A (5 asistentes)
 */

public class Ejercicio212_EventoFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear Evento + subclases, EventoFactory, Calendario
