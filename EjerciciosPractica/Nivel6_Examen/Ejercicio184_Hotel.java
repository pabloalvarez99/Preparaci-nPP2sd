package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 184: HOTEL (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Habitaciones, reservas, tarifas y reportes.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Habitacion con:
 *     - numero, capacidad, precioBase, ocupada
 *     - accept(HabitacionVisitor v)
 *     - Método abstracto double getPrecioNoche()
 *     - Método abstracto String getTipoHabitacion()
 *
 * 1.2 Subclases: Standard, Suite, Familiar, Presidencial
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 HabitacionFactory: "tipo|numero|capacidad|precio|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (Temporada)
 * ========================================
 *
 * 3.1 Interface TemporadaStrategy: double getFactorPrecio()
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosPotenciales
 * 4.2 VisitorConteoPorTipo
 * 4.3 VisitorCapacidadTotal
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaHotel: cargar habitaciones, setTemporada, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === HOTEL ===
 * Habitaciones: 30
 * Ingresos potenciales: $2,500,000
 * Capacidad total: 80 personas
 */

public class Ejercicio184_Hotel {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Habitacion + subclases, Factory, TemporadaStrategy, Visitor, SistemaHotel
