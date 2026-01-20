package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 56: SISTEMA DE AEROLÍNEA
 * ============================================
 *
 * Tiempo estimado: 90 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Aerolínea con vuelos, aviones, pasajeros y reservaciones.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * Avion (abstracta):
 * - matricula, modelo, capacidad, autonomiaKm
 * - consumoLitrosHora
 * - getTipo(): abstracto
 * - getCostoOperacionHora(): abstracto
 *
 * Subclases:
 * - AvionComercial: clasesDisponibles[], carga
 * - AvionCarga: capacidadToneladas
 * - AvionPrivado: numAsientos (max 20)
 * - AvionRegional: pistaCortaCapaz
 *
 * Vuelo:
 * - codigo, origen, destino, avion
 * - fechaHora, duracionMinutos
 * - ArrayList<Reservacion> reservaciones
 *
 * Pasajero:
 * - id, nombre, pasaporte, nacionalidad
 * - tipoViajero ("frecuente", "business", "regular")
 *
 * Reservacion:
 * - codigo, vuelo, pasajero, clase
 * - precio, estado, equipaje
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * AvionFactory, VueloFactory
 * Cargar flota y itinerario desde archivos
 *
 * ========================================
 * PARTE 3: STRATEGY (PRECIO)
 * ========================================
 *
 * Interface PrecioStrategy:
 * - calcularPrecio(Vuelo v, String clase): double
 * - aplicarDescuento(Pasajero p): double
 *
 * Implementaciones:
 * - PrecioBase: distancia * tarifa + impuestos
 * - PrecioTemporada: alta (+30%), baja (-20%)
 * - PrecioAnticipado: -40% si >30 días antes
 * - PrecioUltimoMinuto: -60% si hay espacio
 *
 * ========================================
 * PARTE 4: STRATEGY (SERVICIO)
 * ========================================
 *
 * Interface ServicioStrategy:
 * - getServicios(): String[]
 * - getCostoAdicional(): double
 *
 * - ServicioEconomico: solo asiento
 * - ServicioTurista: equipaje + comida
 * - ServicioBusiness: todo + lounge + priority
 * - ServicioPrimeraClase: todo premium
 *
 * ========================================
 * PARTE 5: VISITOR
 * ========================================
 *
 * VisitorOcupacionVuelos:
 * - % ocupación por vuelo
 * - Rutas más populares
 * - Vuelos vacíos (alerta)
 *
 * VisitorIngresosDia:
 * - Ventas por ruta
 * - Por clase de servicio
 * - Proyección mensual
 *
 * VisitorFlota:
 * - Horas de vuelo por avión
 * - Mantenimiento pendiente
 * - Eficiencia de flota
 *
 * VisitorPasajeroFrecuente:
 * - Ranking de viajeros
 * - Millas acumuladas
 * - Upgrades disponibles
 */

public class Ejercicio56_Aerolinea {

    public static void main(String[] args) {
        // TODO: Implementar

        /*
         * === AEROLÍNEA SKY ===
         *
         * Flota: 25 aviones
         * Vuelos hoy: 80
         * Pasajeros: 8,500
         *
         * Ocupación promedio: 78%
         * Ingresos del día: $2.5M
         */
    }
}
