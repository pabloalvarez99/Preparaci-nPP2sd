package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 100: TAREAS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Lista polimórfica de tareas con prioridad y duración.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Tarea con:
 *    - id, titulo, completada (boolean), prioridad (1-5)
 *    - Método abstracto int getTiempoEstimadoMinutos()
 *    - Método abstracto String getTipoTarea()
 *    - completar(): pone completada = true
 *
 * 2. Crear subclases:
 *    - TareaSimple: tiempoEstimadoMinutos, getTipoTarea() "Simple"
 *    - TareaRecurrente: intervaloDias, getTiempoEstimadoMinutos() fijo, getTipoTarea() "Recurrente"
 *    - TareaConSubtareas: ArrayList<TareaSimple> subtareas
 *      getTiempoEstimadoMinutos() = suma de subtareas, getTipoTarea() "Proyecto"
 *    - TareaRecordatorio: fechaHora, getTipoTarea() "Recordatorio"
 *
 * 3. Crear clase ListaTareas con:
 *    - ArrayList<Tarea> tareas
 *    - agregar(Tarea t)
 *    - getPendientes(): no completadas
 *    - getPorPrioridad(int prioridad): filtra por prioridad
 *    - getTiempoTotalPendiente(): suma getTiempoEstimadoMinutos() de pendientes
 *    - getPorTipo(String tipo): ArrayList
 *    - completarPorId(String id): busca y completa
 *    - listarTodas(): imprime con estado y tiempo
 *
 * 4. En el main:
 *    - Crear lista con 2 simples, 1 recurrente, 1 proyecto (con 2 subtareas)
 *    - Mostrar tiempo total pendiente
 *    - Listar por prioridad 1
 *
 * SALIDA ESPERADA:
 * === LISTA DE TAREAS ===
 * Total: 4 | Pendientes: 4
 * Tiempo total pendiente: 180 min
 * [ ] Revisar informe (Simple) - 30 min - Prioridad 1
 * [ ] Proyecto X (Proyecto) - 90 min - Prioridad 1
 * ...
 */

public class Ejercicio100_Tarea {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Tarea y subclases

// TODO: Crear clase ListaTareas
