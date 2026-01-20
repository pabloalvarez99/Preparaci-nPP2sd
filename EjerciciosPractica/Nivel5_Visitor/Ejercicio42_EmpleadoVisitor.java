package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 42: VISITOR DE EMPLEADOS
 * ============================================
 *
 * OBJETIVO: Visitor con cálculos y agrupaciones.
 *
 * INSTRUCCIONES:
 * 1. Crear interface EmpleadoVisitor con:
 *    - void visit(Gerente g)
 *    - void visit(Desarrollador d)
 *    - void visit(Vendedor v)
 *    - void visit(Practicante p)
 *
 * 2. Crear clase abstracta Empleado con:
 *    - Atributos: id, nombre, departamento, salarioBase
 *    - Método abstracto accept(EmpleadoVisitor v)
 *    - Método abstracto getSalarioTotal()
 *
 * 3. Crear subclases:
 *
 *    Gerente:
 *    - Atributos: bono, personalACargo
 *    - getSalarioTotal(): salarioBase + bono
 *
 *    Desarrollador:
 *    - Atributos: nivel ("junior", "mid", "senior"), tecnologias
 *    - getSalarioTotal(): salarioBase * factorNivel
 *
 *    Vendedor:
 *    - Atributos: comision, ventasMes
 *    - getSalarioTotal(): salarioBase + (ventasMes * comision)
 *
 *    Practicante:
 *    - Atributos: universidad, horasSemana
 *    - getSalarioTotal(): horasSemana * 50 (tarifa por hora)
 *
 * 4. Crear VisitorNominaTotal:
 *    - Calcula la suma de todos los salarios
 *    - getNominaTotal(): double
 *
 * 5. Crear VisitorNominaPorDepartamento:
 *    - Agrupa salarios por departamento
 *    - Usa HashMap<String, Double>
 *    - getResumen(): imprime por departamento
 *
 * 6. Crear VisitorMayorSalario:
 *    - Encuentra empleado con mayor salario
 *    - getMejorPagado(): Empleado
 *
 * 7. Crear VisitorPromediosPorTipo:
 *    - Calcula promedio de salario por tipo de empleado
 *    - getPromedio(String tipo): double
 *
 * 8. Crear VisitorReporteCompleto:
 *    - Genera reporte detallado con toda la info
 *    - Incluye: conteo, totales, promedios, máximos
 *
 * 9. En el main:
 *    - Crear empresa con 15+ empleados
 *    - Aplicar todos los visitors
 *    - Generar reporte
 *
 * SALIDA ESPERADA:
 * === NÓMINA CON VISITOR ===
 *
 * Empleados cargados: 15
 *
 * --- VisitorNominaTotal ---
 * Procesando Gerente: María ($8,500)
 * Procesando Desarrollador: Carlos ($6,500)
 * Procesando Vendedor: Ana ($4,200)
 * ...
 * NÓMINA TOTAL: $78,500
 *
 * --- VisitorNominaPorDepartamento ---
 * IT: $25,000 (5 empleados)
 * Ventas: $18,000 (4 empleados)
 * Dirección: $20,000 (2 empleados)
 * RRHH: $15,500 (4 empleados)
 *
 * --- VisitorMayorSalario ---
 * Mejor pagado: María García (Gerente) - $8,500
 *
 * --- VisitorPromediosPorTipo ---
 * Gerentes: $7,500 promedio
 * Desarrolladores: $5,200 promedio
 * Vendedores: $3,800 promedio
 * Practicantes: $1,200 promedio
 *
 * === REPORTE COMPLETO ===
 * (detalles de cada empleado + resumen)
 */

public class Ejercicio42_EmpleadoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface EmpleadoVisitor

// TODO: Crear clase abstracta Empleado y subclases

// TODO: Crear todos los visitors
