package Nivel6_Examen;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 257: HOTEL (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Habitaciones, reservas, temporada y precios.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Habitacion con:
 *     - id, numero, capacidad, precioBase
 *     - accept(HabitacionVisitor v)
 *     - Método abstracto double getPrecioNoche()
 *     - Método abstracto String getTipoHabitacion()
 *
 * 1.2 Subclases: Standard, Suite, Familiar, Premium
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 HabitacionFactory: "tipo|id|numero|capacidad|precioBase"
 *
 * ========================================
 * PARTE 3: STRATEGY (Temporada)
 * ========================================
 *
 * 3.1 Interface TemporadaStrategy: double aplicar(Habitacion h)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorOcupacionMaxima (capacidad total)
 * 4.2 VisitorIngresosEstimados (precio * noches simuladas)
 * 4.3 VisitorConteoPorTipo
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaHotel: cargar habitaciones, setTemporada, ejecutar visitors.
 *
 * SALIDA ESPERADA:
 * === HOTEL ===
 * Habitaciones: 50
 * Capacidad total: 120
 * Ingresos (alta temporada): $X
 */

public class Ejercicio257_Hotel {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Habitacion + subclases, Factory, TemporadaStrategy, Visitor, SistemaHotel
