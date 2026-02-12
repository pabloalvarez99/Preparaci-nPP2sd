package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 248: FACTORY DE ENTRADAS DE LOG
 * ============================================
 *
 * OBJETIVO: Crear entradas de log desde string "nivel|timestamp|mensaje|origen".
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta EntradaLog con:
 *    - timestamp (String), mensaje, origen
 *    - Método abstracto String getNivel()
 *    - Método abstracto int getPrioridad() (1=DEBUG, 2=INFO, 3=WARN, 4=ERROR)
 *
 * 2. Crear subclases: LogDebug, LogInfo, LogWarn, LogError
 *
 * 3. Crear LogFactory:
 *    - fromString(String linea): "INFO|2024-01-15 10:00|Inicio|Sistema"
 *
 * 4. Crear BufferLog con ArrayList<EntradaLog>:
 *    - agregar(EntradaLog e), cargarDesdeLineas(ArrayList<String>)
 *    - filtrarPorNivel(String nivel)
 *    - getOrdenadosPorPrioridad(): más grave primero
 *
 * 5. En el main:
 *    - Cargar DEBUG, INFO, ERROR; listar por prioridad
 *
 * SALIDA ESPERADA:
 * Por prioridad: ERROR, INFO, DEBUG
 */

public class Ejercicio248_LogFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear EntradaLog + subclases, LogFactory, BufferLog
