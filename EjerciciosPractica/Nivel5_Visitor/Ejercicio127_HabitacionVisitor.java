package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 127: VISITOR DE HABITACIONES (HOTEL)
 * ============================================
 *
 * OBJETIVO: Visitor para habitaciones de hotel por tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface HabitacionVisitor con:
 *    - void visit(HabitacionStandard h)
 *    - void visit(HabitacionSuite h)
 *    - void visit(HabitacionFamiliar h)
 *    - void visit(HabitacionPresidencial h)
 *
 * 2. Crear clase abstracta Habitacion con:
 *    - numero, capacidad, precioNoche, ocupada (boolean)
 *    - accept(HabitacionVisitor v)
 *    - Método abstracto String getTipoHabitacion()
 *    - Método abstracto double getPrecioConServicios()
 *
 * 3. Crear subclases:
 *    - HabitacionStandard: getPrecioConServicios() = precioNoche
 *    - HabitacionSuite: getPrecioConServicios() = precioNoche * 1.2
 *    - HabitacionFamiliar: camasExtra, getPrecioConServicios() = precioNoche + camasExtra*5000
 *    - HabitacionPresidencial: getPrecioConServicios() = precioNoche * 2
 *
 * 4. Crear VisitorIngresosPotenciales: suma getPrecioConServicios() de ocupadas
 * 5. Crear VisitorConteoPorTipo
 * 6. Crear VisitorCapacidadTotal: suma capacidad
 * 7. Crear VisitorHabitacionMasCara
 * 8. Crear VisitorHabitacionesDisponibles: !ocupada
 *
 * 9. En el main:
 *    - Lista con 4 standard, 2 suite, 1 familiar, 1 presidencial
 *
 * SALIDA ESPERADA:
 * === HOTEL ===
 * Ingresos potenciales (ocupadas): $450,000
 * Capacidad total: 28 personas
 * Por tipo: Standard 4 | Suite 2 | Familiar 1 | Presidencial 1
 * Habitación más cara: Presidencial 801 - $200,000/noche
 */

public class Ejercicio127_HabitacionVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface HabitacionVisitor y clase abstracta Habitacion + subclases

// TODO: Crear visitors de ingresos, conteo, capacidad, más cara, disponibles
