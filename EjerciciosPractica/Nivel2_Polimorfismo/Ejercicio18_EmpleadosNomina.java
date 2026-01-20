package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 18: NÓMINA DE EMPLEADOS
 * ============================================
 *
 * OBJETIVO: Practicar agrupación y cálculos sobre colecciones.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Empleado con:
 *    - Atributos: id, nombre, departamento, fechaIngreso
 *    - Método abstracto calcularSalario(): double
 *    - Método getAntiguedad(): int (años desde ingreso)
 *
 * 2. Crear subclases:
 *
 *    EmpleadoFijo:
 *    - Atributo: salarioMensual
 *    - calcularSalario(): salarioMensual + (antiguedad * 50)
 *
 *    EmpleadoPorHoras:
 *    - Atributos: horasTrabajadas, tarifaHora
 *    - calcularSalario(): horasTrabajadas * tarifaHora
 *
 *    EmpleadoComision:
 *    - Atributos: salarioBase, ventasMes, porcentajeComision
 *    - calcularSalario(): salarioBase + (ventasMes * porcentajeComision / 100)
 *
 * 3. Crear clase SistemaNomina con:
 *    - ArrayList<Empleado> empleados
 *
 *    Métodos de nómina:
 *    - calcularNominaTotal(): double
 *    - calcularNominaPorDepartamento(String depto): double
 *    - getNominaPorDepartamento(): imprime total por cada departamento
 *
 *    Métodos de búsqueda:
 *    - buscarPorDepartamento(String depto): ArrayList<Empleado>
 *    - getEmpleadoMayorSalario(): Empleado
 *    - getEmpleadoMenorSalario(): Empleado
 *    - getEmpleadosPorRangoSalario(double min, double max): ArrayList
 *
 *    Métodos de estadísticas:
 *    - getSalarioPromedio(): double
 *    - getSalarioPromedioPorDepartamento(): imprime promedios
 *    - getCantidadPorTipo(): imprime cuántos de cada tipo
 *
 *    Métodos de reporte:
 *    - generarReporteNomina(): imprime detalle de cada empleado y totales
 *
 * 4. En el main:
 *    - Crear 12+ empleados de diferentes tipos y departamentos
 *    - Departamentos: "Ventas", "IT", "RRHH", "Operaciones"
 *    - Generar reporte completo de nómina
 *
 * SALIDA ESPERADA:
 * ========== REPORTE DE NÓMINA ==========
 *
 * DEPARTAMENTO: Ventas
 * - [001] Ana López (Comisión): $4,500.00
 * - [002] Pedro Ruiz (Comisión): $3,800.00
 * - [003] María Sánchez (Fijo): $3,000.00
 * Subtotal Ventas: $11,300.00
 *
 * DEPARTAMENTO: IT
 * - [004] Carlos García (Fijo): $5,500.00
 * - [005] Luis Martínez (Por horas): $4,000.00
 * Subtotal IT: $9,500.00
 *
 * ...
 *
 * ========== RESUMEN ==========
 * Total empleados: 12
 * Nómina total: $45,300.00
 * Salario promedio: $3,775.00
 *
 * Por tipo de empleado:
 * - Fijos: 5 ($18,000.00)
 * - Por horas: 3 ($10,500.00)
 * - Comisión: 4 ($16,800.00)
 *
 * Mayor salario: Carlos García ($5,500.00)
 * Menor salario: Juan Pérez ($2,100.00)
 */

public class Ejercicio18_EmpleadosNomina {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Empleado

// TODO: Crear EmpleadoFijo, EmpleadoPorHoras, EmpleadoComision

// TODO: Crear clase SistemaNomina
