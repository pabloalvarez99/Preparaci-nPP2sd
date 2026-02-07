package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 182: VISITOR DE EMPLEADOS (RRHH)
 * ============================================
 *
 * OBJETIVO: Visitor para empleados por departamento y antigüedad.
 *
 * INSTRUCCIONES:
 * 1. Crear interface EmpleadoVisitor con:
 *    - void visit(EmpleadoTiempoCompleto e)
 *    - void visit(EmpleadoMedioTiempo e)
 *    - void visit(EmpleadoContrato e)
 *
 * 2. Crear clase abstracta Empleado con:
 *    - id, nombre, departamento, antiguedadAnios, salarioBase
 *    - accept(EmpleadoVisitor v)
 *    - Método abstracto double getSalarioTotal()
 *    - Método abstracto String getTipoContrato()
 *
 * 3. Crear subclases:
 *    - EmpleadoTiempoCompleto: bonoAntiguedad, getSalarioTotal() = base + bono
 *    - EmpleadoMedioTiempo: horasSemanales, getSalarioTotal() proporcional
 *    - EmpleadoContrato: duracionMeses, getSalarioTotal() = base
 *
 * 4. Crear VisitorCostoTotalPlanilla: suma getSalarioTotal()
 * 5. Crear VisitorConteoPorDepartamento
 * 6. Crear VisitorEmpleadoMayorSalario
 * 7. Crear VisitorAntiguedadPromedio
 *
 * 8. En el main:
 *    - Lista con 3 tiempo completo, 2 medio tiempo, 1 contrato
 *
 * SALIDA ESPERADA:
 * === RRHH ===
 * Costo planilla: $8,500,000
 * Por departamento: Ventas 2 | TI 3 | Admin 1
 * Mayor salario: Juan Pérez - $2,200,000
 */

public class Ejercicio182_EmpleadoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface EmpleadoVisitor y clase abstracta Empleado + subclases

// TODO: Crear visitors costo planilla, por departamento, mayor salario, antigüedad promedio
