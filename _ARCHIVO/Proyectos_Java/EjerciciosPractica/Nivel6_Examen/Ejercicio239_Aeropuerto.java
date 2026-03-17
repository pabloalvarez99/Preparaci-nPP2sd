package Nivel6_Examen;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 239: AEROPUERTO (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Vuelos, pasajeros, tarifas y estadísticas.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Pasajero con:
 *     - id, nombre, vuelo, asiento
 *     - accept(PasajeroVisitor v)
 *     - Método abstracto double getTarifa()
 *     - Método abstracto String getTipoPasajero()
 *
 * 1.2 Subclases: Economico, Ejecutivo, PrimeraClase, Infantil
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 PasajeroFactory: "tipo|id|nombre|vuelo|asiento|tarifa"
 *
 * ========================================
 * PARTE 3: STRATEGY (Impuesto/recargo)
 * ========================================
 *
 * 3.1 Interface RecargoStrategy: double aplicar(Pasajero p)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosTotales
 * 4.2 VisitorPasajerosPorVuelo
 * 4.3 VisitorConteoPorTipo
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaAeropuerto: cargar pasajeros, setRecargo, ejecutar visitors.
 *
 * SALIDA ESPERADA:
 * === AEROPUERTO ===
 * Pasajeros: 300
 * Ingresos: $X
 * Por tipo: Económico 200 | Ejecutivo 80 | Primera 20
 */

public class Ejercicio239_Aeropuerto {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Pasajero + subclases, Factory, RecargoStrategy, Visitor, SistemaAeropuerto
