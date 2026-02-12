package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 194: REGISTRO FACTORY (LOG)
 * ============================================
 *
 * OBJETIVO: Factory que crea entradas de log desde línea.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta RegistroLog con:
 *    - timestamp, mensaje, nivel ("DEBUG","INFO","WARN","ERROR")
 *    - Método abstracto String getFormatoSalida()
 *    - Método abstracto int getPrioridad()
 *
 * 2. Crear subclases:
 *    - LogDebug: getPrioridad() 4
 *    - LogInfo: getPrioridad() 3
 *    - LogWarn: getPrioridad() 2
 *    - LogError: getPrioridad() 1, incluir stackTrace (opcional)
 *
 * 3. Crear RegistroFactory:
 *    public static RegistroLog crearDesdeLinea(String linea)
 *    Formato: "nivel|timestamp|mensaje" o "nivel|mensaje"
 *
 * 4. Crear clase BufferLog con:
 *    - ArrayList<RegistroLog> registros
 *    - cargarDesdeLineas(String[])
 *    - getPorNivel(String nivel): ArrayList
 *    - getErrores(): nivel ERROR
 *    - getOrdenadosPorPrioridad(): más urgente primero
 *
 * 5. En el main:
 *    - Cargar 5-6 líneas de log
 *
 * SALIDA ESPERADA:
 * === BUFFER LOG ===
 * Registros: 6
 * Errores: 1
 * Por nivel: DEBUG 2 | INFO 2 | WARN 1 | ERROR 1
 */

public class Ejercicio194_RegistroFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta RegistroLog y subclases

// TODO: Crear RegistroFactory y BufferLog
