package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 66: EMPLEADOS Y BONOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Búsqueda y filtrado en lista polimórfica con cálculos por tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Empleado con:
 *    - id, nombre, salarioBase
 *    - Método abstracto double calcularBono()
 *    - Método abstracto String getCargo()
 *    - getSalarioTotal(): salarioBase + calcularBono()
 *    - toString()
 *
 * 2. Crear subclases:
 *
 *    Vendedor: comision (porcentaje), ventasRealizadas (double)
 *    - calcularBono(): ventasRealizadas * (comision/100)
 *    - getCargo(): "Vendedor"
 *
 *    Gerente: departamento, bonoFijo
 *    - calcularBono(): bonoFijo
 *    - getCargo(): "Gerente"
 *
 *    Operario: horasExtra, pagoPorHoraExtra
 *    - calcularBono(): horasExtra * pagoPorHoraExtra
 *    - getCargo(): "Operario"
 *
 *    Practicante: duracionMeses
 *    - calcularBono(): 0
 *    - getCargo(): "Practicante"
 *
 * 3. Crear clase Departamento con:
 *    - ArrayList<Empleado> empleados
 *    - agregarEmpleado(Empleado e)
 *    - getEmpleadoPorId(int id): Empleado o null
 *    - getPorCargo(String cargo): ArrayList de ese cargo
 *    - getTotalNominas(): suma de getSalarioTotal() de todos
 *    - getTotalBonos(): suma de calcularBono() de todos
 *    - getEmpleadoMayorBono(): el que tiene mayor bono
 *    - listarConSalarioTotal(): imprime cada uno con salario total
 *
 * 4. En el main:
 *    - Crear departamento con 2 vendedores, 1 gerente, 2 operarios, 1 practicante
 *    - Listar con salario total
 *    - Mostrar solo vendedores
 *    - Total nóminas, total bonos
 *    - Empleado con mayor bono
 *
 * SALIDA ESPERADA:
 * === NÓMINA ===
 * [1] Juan Pérez - Vendedor - Base: $800 - Bono: $450 - Total: $1250
 * [2] María López - Gerente - Base: $2000 - Bono: $500 - Total: $2500
 * ...
 *
 * Total nóminas: $8,500
 * Total bonos: $1,200
 * Mayor bono: María López (Gerente) - $500
 */

public class Ejercicio66_EmpleadosBonos {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Empleado y subclases

// TODO: Crear clase Departamento
