package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 47: VISITOR HOTEL (TIPO EXAMEN)
 * ============================================
 *
 * OBJETIVO: Replicar el ejercicio de Hotel de tus exámenes.
 *
 * INSTRUCCIONES:
 * 1. Crear interface HotelVisitor con:
 *    - void visit(HabitacionSimple hs)
 *    - void visit(HabitacionDoble hd)
 *    - void visit(Suite s)
 *
 * 2. Crear clase Pasajero con:
 *    - Atributos: id, nombre, tipo ("normal", "premium", "vip")
 *    - getDescuento(): normal=0%, premium=10%, vip=20%
 *
 * 3. Crear clase abstracta Habitacion:
 *    - Atributos: numero, piso, precioPorNoche, disponible
 *    - ArrayList<Pasajero> pasajeros
 *    - accept(HotelVisitor v)
 *    - getCapacidad(): int abstracto
 *    - estaDisponible(): disponible && pasajeros.size() < capacidad
 *    - asignarPasajero(Pasajero p)
 *    - liberarHabitacion()
 *
 * 4. Crear subclases:
 *
 *    HabitacionSimple:
 *    - capacidad: 1
 *    - Atributo: tieneVentana
 *
 *    HabitacionDoble:
 *    - capacidad: 2
 *    - Atributos: camasIndividuales (true) o camaDoble (false)
 *
 *    Suite:
 *    - capacidad: 4
 *    - Atributos: tieneJacuzzi, tieneSala, metrosCuadrados
 *
 * 5. Crear VisitorRecaudacion:
 *    - Calcula ingreso total por habitaciones ocupadas
 *    - Considera descuento de pasajeros
 *    - getRecaudacionPorTipo(): por tipo de habitación
 *    - getRecaudacionTotal(): double
 *
 * 6. Crear VisitorOcupacion:
 *    - Calcula porcentaje de ocupación
 *    - getOcupacionPorTipo(): por tipo
 *    - getOcupacionGeneral(): porcentaje total
 *    - getHabitacionesDisponibles(): ArrayList
 *
 * 7. Crear VisitorEstadisticasPasajeros:
 *    - Cuenta pasajeros por tipo
 *    - getPasajerosTotales(): int
 *    - getPasajerosPorTipo(): HashMap
 *
 * 8. Crear VisitorReporteHotel:
 *    - Genera reporte completo del hotel
 *    - Estado de cada habitación
 *    - Ingresos proyectados
 *    - Sugerencias de mejora
 *
 * 9. En el main:
 *    - Crear hotel con diferentes habitaciones
 *    - Asignar pasajeros
 *    - Aplicar visitors
 *    - Generar reporte
 *
 * SALIDA ESPERADA:
 * === HOTEL EIC ===
 *
 * Habitaciones: 20
 * - Simples: 10
 * - Dobles: 7
 * - Suites: 3
 *
 * --- Ocupación ---
 * Simples: 8/10 (80%)
 * Dobles: 5/7 (71%)
 * Suites: 2/3 (67%)
 * TOTAL: 15/20 (75%)
 *
 * Habitaciones disponibles:
 * - Simple #102 (Piso 1)
 * - Simple #105 (Piso 1)
 * - Doble #203 (Piso 2)
 * - Doble #207 (Piso 2)
 * - Suite #301 (Piso 3)
 *
 * --- Recaudación ---
 * Simples: $800/noche (8 × $100)
 * Dobles: $750/noche (5 × $150)
 * Suites: $700/noche (2 × $350)
 *
 * Descuentos aplicados:
 * - Premium (3 pasajeros): -$45
 * - VIP (1 pasajero): -$70
 *
 * RECAUDACIÓN NETA: $2,135/noche
 *
 * --- Pasajeros ---
 * Total: 22 pasajeros
 * - Normal: 18
 * - Premium: 3
 * - VIP: 1
 */

public class Ejercicio47_HotelVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface HotelVisitor

// TODO: Crear clase Pasajero

// TODO: Crear clase abstracta Habitacion y subclases

// TODO: Crear todos los visitors
