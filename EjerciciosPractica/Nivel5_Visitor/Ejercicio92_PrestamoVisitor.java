package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 92: VISITOR DE PRÉSTAMOS
 * ============================================
 *
 * OBJETIVO: Visitor para préstamos de distintos tipos (biblioteca/financiero).
 *
 * INSTRUCCIONES:
 * 1. Crear interface PrestamoVisitor con:
 *    - void visit(PrestamoLibro p)
 *    - void visit(PrestamoVehiculo p)
 *    - void visit(PrestamoPersonal p)
 *    - void visit(PrestamoHipotecario p)
 *
 * 2. Crear clase abstracta Prestamo con:
 *    - id, monto, tasaAnual, plazoMeses, estado ("Activo", "Pagado", "Vencido")
 *    - accept(PrestamoVisitor v)
 *    - Método abstracto double getCuotaMensual()
 *    - Método abstracto String getTipoPrestamo()
 *
 * 3. Crear subclases:
 *    - PrestamoLibro: titulo, diasPrestamo, multaPorDia
 *      getCuotaMensual(): 0 (no aplica), getTipoPrestamo(): "Libro"
 *
 *    - PrestamoVehiculo: marca, valorVehiculo, cuotaFija
 *      getCuotaMensual(): cuotaFija, getTipoPrestamo(): "Vehículo"
 *
 *    - PrestamoPersonal: getCuotaMensual(): fórmula (monto * (tasa/12) / (1 - (1+tasa/12)^-plazo))
 *      getTipoPrestamo(): "Personal"
 *
 *    - PrestamoHipotecario: direccion, valorPropiedad
 *      getCuotaMensual(): similar a personal con plazo mayor (simplificado)
 *      getTipoPrestamo(): "Hipotecario"
 *
 * 4. Crear VisitorMontoTotalPrestado:
 *    - Suma monto de todos los préstamos activos
 *
 * 5. Crear VisitorCuotaTotalMensual:
 *    - Suma getCuotaMensual() de activos
 *
 * 6. Crear VisitorConteoPorTipo:
 *    - Cuenta por getTipoPrestamo()
 *
 * 7. Crear VisitorPrestamoMayorCuota:
 *    - El de mayor getCuotaMensual()
 *
 * 8. En el main:
 *    - Lista con 1 libro, 1 vehículo, 2 personales, 1 hipotecario
 *    - Aplicar visitors
 *
 * SALIDA ESPERADA:
 * === PRÉSTAMOS ===
 * Monto total prestado: $85,000,000
 * Cuota total mensual: $1,250,000
 * Por tipo: Libro 1 | Vehículo 1 | Personal 2 | Hipotecario 1
 * Préstamo con mayor cuota: Hipotecario - $450,000/mes
 */

public class Ejercicio92_PrestamoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface PrestamoVisitor

// TODO: Crear clase abstracta Prestamo y subclases

// TODO: Crear VisitorMontoTotalPrestado, VisitorCuotaTotalMensual, VisitorConteoPorTipo, VisitorPrestamoMayorCuota
