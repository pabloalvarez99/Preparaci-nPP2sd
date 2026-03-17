package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 249: FACTORY DE TAREAS
 * ============================================
 *
 * OBJETIVO: Crear tareas desde string "tipo|id|titulo|completada|extra".
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Tarea con:
 *    - id, titulo, completada (boolean)
 *    - Método abstracto String getTipo()
 *    - Método abstracto String getDetalle()
 *
 * 2. Crear subclases:
 *    - TareaSimple: sin extra
 *    - TareaConFecha: fechaLimite (String)
 *    - TareaRecurrente: cadaXDias (int)
 *
 * 3. Crear TareaFactory:
 *    - fromString(String linea): "SIMPLE|1|Comprar|false"
 *    - "CONFECHA|2|Entregar|false|2024-02-01"
 *    - "RECURRENTE|3|Revisar|false|7"
 *
 * 4. Crear ListaTareas con ArrayList<Tarea>:
 *    - agregar(Tarea t), cargarDesdeLineas(ArrayList<String>)
 *    - getPendientes(): completada == false
 *    - getPorTipo(String tipo)
 *
 * 5. En el main:
 *    - Cargar 2-3 tareas, listar pendientes
 *
 * SALIDA ESPERADA:
 * Tareas: 3
 * Pendientes: 2
 */

public class Ejercicio249_TareaFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear Tarea + subclases, TareaFactory, ListaTareas
