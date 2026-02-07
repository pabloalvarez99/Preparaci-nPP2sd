package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 149: AGENCIA DE VIAJES (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Paquetes turísticos, destinos, precios y comisiones.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta PaqueteTuristico con:
 *     - id, destino, precioBase, duracionDias
 *     - accept(PaqueteVisitor v)
 *     - Método abstracto double getPrecioFinal()
 *     - Método abstracto String getTipoPaquete()
 *
 * 1.2 Subclases:
 *     Playa: estrellasHotel, getPrecioFinal() con all-inclusive opcional
 *     Aventura: actividades, getPrecioFinal()
 *     Cultural: museosIncluidos, getPrecioFinal()
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 PaqueteTuristicoFactory: "tipo|id|destino|precio|dias|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (COMISIÓN)
 * ========================================
 *
 * 3.1 Interface ComisionStrategy: double calcular(PaqueteTuristico p)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosTotal
 * 4.2 VisitorConteoPorTipo
 * 4.3 VisitorPaqueteMasCaro
 * 4.4 VisitorPorDestino
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaAgencia: cargar paquetes, setComision, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === AGENCIA ===
 * Paquetes: 15
 * Ingresos: $45,000,000
 * Más caro: Aventura Patagonia - $5,200,000
 */

public class Ejercicio149_AgenciaViajes {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo PaqueteTuristico + subclases, Factory, ComisionStrategy, Visitor, SistemaAgencia
