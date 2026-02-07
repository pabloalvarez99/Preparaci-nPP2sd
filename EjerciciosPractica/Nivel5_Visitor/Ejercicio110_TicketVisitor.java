package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 110: VISITOR DE TICKETS (SOPORTE)
 * ============================================
 *
 * OBJETIVO: Visitor para tickets de soporte técnico.
 *
 * INSTRUCCIONES:
 * 1. Crear interface TicketVisitor con:
 *    - void visit(TicketSoftware t)
 *    - void visit(TicketHardware t)
 *    - void visit(TicketRed t)
 *    - void visit(TicketConsulta t)
 *
 * 2. Crear clase abstracta Ticket con:
 *    - id, titulo, prioridad (1-5), estado ("Abierto","En curso","Cerrado")
 *    - accept(TicketVisitor v)
 *    - Método abstracto int getTiempoResolucionHoras()
 *    - Método abstracto String getCategoria()
 *
 * 3. Crear subclases:
 *    - TicketSoftware: aplicacion, getTiempoResolucionHoras() 4, getCategoria() "Software"
 *    - TicketHardware: equipo, getTiempoResolucionHoras() 8, getCategoria() "Hardware"
 *    - TicketRed: tipo (conectividad/servidor), getTiempoResolucionHoras() 6
 *    - TicketConsulta: getTiempoResolucionHoras() 1, getCategoria() "Consulta"
 *
 * 4. Crear VisitorTiempoTotalResolucion:
 *    - Suma getTiempoResolucionHoras() de todos (o solo abiertos/en curso)
 *
 * 5. Crear VisitorConteoPorPrioridad:
 *    - Cuenta por prioridad 1, 2, 3, 4, 5
 *
 * 6. Crear VisitorTicketsAbiertos:
 *    - getTicketsAbiertos(): ArrayList
 *
 * 7. Crear VisitorPorCategoria:
 *    - getResumen(): String con conteo por getCategoria()
 *
 * 8. En el main:
 *    - Lista con 2 software, 1 hardware, 1 red, 2 consulta
 *    - Aplicar visitors
 *
 * SALIDA ESPERADA:
 * === TICKETS SOPORTE ===
 * Tiempo total resolución: 22 horas
 * Abiertos: 3
 * Por categoría: Software 2 | Hardware 1 | Red 1 | Consulta 2
 * Por prioridad: P1: 1 | P2: 2 | P3: 3
 */

public class Ejercicio110_TicketVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface TicketVisitor y clase abstracta Ticket + subclases

// TODO: Crear visitors de tiempo, prioridad, abiertos, categoría
