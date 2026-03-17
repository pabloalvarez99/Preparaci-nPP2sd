package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 177: TAREA FACTORY (GESTIÓN)
 * ============================================
 *
 * OBJETIVO: Factory que crea tareas desde línea por tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Tarea con:
 *    - id, titulo, completada (boolean), prioridad (1-5)
 *    - Método abstracto int getTiempoEstimadoMinutos()
 *    - Método abstracto String getTipoTarea()
 *
 * 2. Crear subclases:
 *    - TareaSimple: tiempoEstimado
 *    - TareaRecurrente: intervaloDias
 *    - TareaConFecha: fechaLimite
 *    - TareaProyecto: subtareas (ArrayList<TareaSimple>), getTiempoEstimado = suma
 *
 * 3. Crear TareaFactory:
 *    public static Tarea crearDesdeLinea(String linea)
 *    Formato: "tipo|id|titulo|completada|prioridad|extras"
 *
 * 4. Crear clase ListaTareas con:
 *    - ArrayList<Tarea> tareas
 *    - cargarDesdeLineas(String[])
 *    - getPendientes(): !completada
 *    - getTiempoTotalPendiente(): suma getTiempoEstimadoMinutos() de pendientes
 *    - getPorTipo(String tipo): ArrayList
 *
 * 5. En el main:
 *    - Cargar 6-8 tareas
 *
 * SALIDA ESPERADA:
 * === LISTA TAREAS ===
 * Tareas: 8 | Pendientes: 5
 * Tiempo total pendiente: 180 min
 */

public class Ejercicio177_TareaFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Tarea y subclases

// TODO: Crear TareaFactory y ListaTareas
