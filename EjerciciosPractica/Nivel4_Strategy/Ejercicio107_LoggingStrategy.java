package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 107: STRATEGY DE LOGGING
 * ============================================
 *
 * OBJETIVO: Strategy para distintos destinos y formatos de log.
 *
 * INSTRUCCIONES:
 * 1. Crear interface LoggingStrategy con:
 *    - void log(String nivel, String mensaje)
 *    - void log(String nivel, String mensaje, Throwable error)
 *    - String getDestino()
 *    - boolean soportaNivel(String nivel) // DEBUG, INFO, WARN, ERROR
 *
 * 2. Crear implementaciones:
 *
 *    ConsolaStrategy:
 *    - log: System.out.println con formato "[NIVEL] mensaje"
 *    - getDestino(): "Consola"
 *    - soportaNivel: todos
 *
 *    ArchivoStrategy (simulado):
 *    - log: acumula en StringBuilder interno, "guardar" = imprimir al final
 *    - getDestino(): "Archivo"
 *    - soportaNivel: INFO, WARN, ERROR (no DEBUG)
 *
 *    SoloErrorStrategy:
 *    - log: solo imprime si nivel es "ERROR"
 *    - getDestino(): "Solo errores"
 *
 *    FormatoJSONStrategy:
 *    - log: imprime como {"nivel":"INFO","mensaje":"..."}
 *    - getDestino(): "JSON"
 *
 * 3. Crear clase Logger (Contexto):
 *    - LoggingStrategy estrategia
 *    - setEstrategia(LoggingStrategy s)
 *    - debug(String msg), info(String msg), warn(String msg), error(String msg, Throwable t)
 *
 * 4. En el main:
 *    - Probar cada estrategia con info y error
 *
 * SALIDA ESPERADA:
 * === CONSOLA ===
 * [INFO] Aplicación iniciada
 * [ERROR] Fallo de conexión
 *
 * === SOLO ERROR ===
 * [ERROR] Fallo de conexión
 *
 * === JSON ===
 * {"nivel":"INFO","mensaje":"Aplicación iniciada"}
 */

public class Ejercicio107_LoggingStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface LoggingStrategy e implementaciones

// TODO: Crear clase Logger (Contexto)
