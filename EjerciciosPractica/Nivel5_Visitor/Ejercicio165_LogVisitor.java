package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 165: VISITOR DE LOGS (SISTEMAS)
 * ============================================
 *
 * OBJETIVO: Visitor para entradas de log por nivel y origen.
 *
 * INSTRUCCIONES:
 * 1. Crear interface LogVisitor con:
 *    - void visit(LogInfo l)
 *    - void visit(LogError l)
 *    - void visit(LogWarning l)
 *    - void visit(LogDebug l)
 *
 * 2. Crear clase abstracta LogEntry con:
 *    - timestamp, mensaje, origen (módulo/servicio)
 *    - accept(LogVisitor v)
 *    - Método abstracto String getNivel()
 *    - Método abstracto int getPrioridad()
 *
 * 3. Crear subclases: LogInfo (prioridad 2), LogError (1), LogWarning (2), LogDebug (3).
 *
 * 4. Crear VisitorConteoPorNivel
 * 5. Crear VisitorSoloErrores: filtra getNivel() "ERROR"
 * 6. Crear VisitorPorOrigen: agrupa por origen
 * 7. Crear VisitorMensajeMasLargo
 *
 * 8. En el main:
 *    - Lista con 3 info, 2 error, 1 warning
 *
 * SALIDA ESPERADA:
 * === LOGS ===
 * Por nivel: INFO 3 | ERROR 2 | WARNING 1
 * Solo errores: 2 entradas
 * Por origen: api 2 | db 3 | auth 1
 */

public class Ejercicio165_LogVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface LogVisitor y clase abstracta LogEntry + subclases

// TODO: Crear visitors conteo, solo errores, por origen, mensaje más largo
