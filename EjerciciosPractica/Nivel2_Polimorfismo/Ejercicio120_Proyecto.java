package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 120: PROYECTOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de proyecto con entregables y fechas.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Entregable con:
 *    - String getNombre()
 *    - String getFechaEntrega()
 *    - double getAvancePorcentaje()
 *    - boolean estaCompletado()
 *
 * 2. Crear implementaciones:
 *    - Tarea: nombre, fecha, avance (0-100)
 *    - Hito: nombre, fecha, completado (boolean)
 *    - Documento: nombre, paginas, paginasCompletadas
 *
 * 3. Crear clase abstracta Proyecto con:
 *    - id, nombre, fechaInicio, estado ("Planificación","En curso","Cerrado")
 *    - ArrayList<Entregable> entregables
 *    - Método abstracto double getPresupuesto()
 *    - Método abstracto String getTipoProyecto()
 *    - agregarEntregable(Entregable e)
 *    - getAvanceGeneral(): promedio getAvancePorcentaje() de entregables
 *
 * 4. Crear subclases de Proyecto:
 *    - ProyectoSoftware: getPresupuesto() fijo, getTipoProyecto() "Software"
 *    - ProyectoConstruccion: metrosCuadrados, getPresupuesto() por m²
 *    - ProyectoInvestigacion: getPresupuesto() por año
 *
 * 5. Crear clase Portafolio con:
 *    - ArrayList<Proyecto> proyectos
 *    - getEnCurso(): estado "En curso"
 *    - getPresupuestoTotal(): suma getPresupuesto()
 *    - getProyectoMayorAvance(): mayor getAvanceGeneral()
 *
 * 6. En el main:
 *    - Crear portafolio con 1 software (3 tareas), 1 construcción
 *    - Mostrar avance y presupuesto total
 *
 * SALIDA ESPERADA:
 * === PORTAFOLIO ===
 * Proyectos: 2 | En curso: 2
 * Presupuesto total: $85,000,000
 * Mayor avance: Proyecto App Móvil (65%)
 */

public class Ejercicio120_Proyecto {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Entregable e implementaciones

// TODO: Crear clase abstracta Proyecto y subclases

// TODO: Crear clase Portafolio
