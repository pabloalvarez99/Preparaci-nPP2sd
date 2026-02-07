package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 147: VISITOR DE INCIDENTES (SOPORTE)
 * ============================================
 *
 * OBJETIVO: Visitor para incidentes por severidad y tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface IncidenteVisitor con:
 *    - void visit(IncidenteCritico i)
 *    - void visit(IncidenteAlto i)
 *    - void visit(IncidenteMedio i)
 *    - void visit(IncidenteBajo i)
 *
 * 2. Crear clase abstracta Incidente con:
 *    - id, descripcion, severidad (1-4), resuelto (boolean)
 *    - accept(IncidenteVisitor v)
 *    - Método abstracto String getCategoriaSeveridad()
 *
 * 3. Crear subclases (severidad 1=Crítico, 2=Alto, 3=Medio, 4=Bajo)
 *
 * 4. Crear VisitorIncidentesAbiertos: !resuelto
 * 5. Crear VisitorConteoPorSeveridad
 * 6. Crear VisitorTiempoPromedioResolucion (atributo tiempoHoras en cada uno)
 * 7. Crear VisitorIncidenteMasTiempo
 *
 * 8. En el main:
 *    - Lista con 1 crítico, 2 altos, 3 medios
 *
 * SALIDA ESPERADA:
 * === INCIDENTES ===
 * Abiertos: 3
 * Por severidad: Crítico 1 | Alto 2 | Medio 3
 * Tiempo promedio resolución: 4.5 h
 */

public class Ejercicio147_IncidenteVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface IncidenteVisitor y clase abstracta Incidente + subclases

// TODO: Crear visitors abiertos, conteo severidad, tiempo promedio, más tiempo
