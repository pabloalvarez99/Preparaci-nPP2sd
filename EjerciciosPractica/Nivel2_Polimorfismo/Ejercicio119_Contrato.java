package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 119: CONTRATOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de contrato con duración y costo.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Contrato con:
 *    - id, empleado, fechaInicio, activo (boolean)
 *    - Método abstracto int getDuracionMeses()
 *    - Método abstracto double getSalarioMensual()
 *    - Método abstracto String getTipoContrato()
 *
 * 2. Crear subclases:
 *    - ContratoIndefinido: getDuracionMeses() -1 (ilimitado), salario fijo
 *    - ContratoPlazoFijo: meses, salario
 *    - ContratoPractica: duracion 3 o 6, salario 50% del base
 *    - ContratoHonorarios: horasMes, tarifaHora, getSalarioMensual() = horas * tarifa
 *    - ContratoFreelance: proyectos, pagoPorProyecto, getSalarioMensual() variable
 *
 * 3. Crear clase DepartamentoRRHH con:
 *    - ArrayList<Contrato> contratos
 *    - agregar(Contrato c)
 *    - getContratosActivos(): activo == true
 *    - getCostoMensualTotal(): suma getSalarioMensual() de activos
 *    - getPorTipo(String tipo): ArrayList
 *    - getContratoMayorSalario(): el de mayor getSalarioMensual()
 *    - getContratosPorVencer(int dentroDeMeses): plazo fijo que termina pronto
 *
 * 4. En el main:
 *    - Crear RRHH con 2 indefinidos, 1 plazo fijo, 1 práctica, 1 honorarios
 *    - Mostrar costo mensual total
 *
 * SALIDA ESPERADA:
 * === RRHH ===
 * Contratos activos: 5
 * Costo mensual total: $4,250,000
 * Mayor salario: Contrato Indefinido - Juan Pérez - $1,200,000
 */

public class Ejercicio119_Contrato {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Contrato y subclases

// TODO: Crear clase DepartamentoRRHH
