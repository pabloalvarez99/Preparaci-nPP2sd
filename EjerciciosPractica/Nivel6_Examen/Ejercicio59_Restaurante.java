package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 59: SISTEMA DE RESTAURANTE
 * ============================================
 *
 * Tiempo estimado: 90 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Restaurante con menú, pedidos, mesas y facturación.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * Plato (abstracta):
 * - id, nombre, descripcion, precio, categoria
 * - tiempoPreparacion, calorias
 * - esDisponible, ingredientes[]
 * - getTipoPlato(): abstracto
 * - getMargenGanancia(): abstracto
 *
 * Subclases:
 * - Entrada: porcion ("individual", "compartir")
 *   → margen 70%
 * - PlatoFuerte: acompanamiento, proteina
 *   → margen 50%
 * - Postre: dulce, tipoPostre
 *   → margen 80%
 * - Bebida: tamanio, esAlcoholica, temperatura
 *   → margen 60%
 * - Menu: ArrayList<Plato> incluidos, descuento
 *   → margen 40%
 *
 * Mesa:
 * - numero, capacidad, zona, ocupada
 * - mesero, pedidoActual
 *
 * Pedido:
 * - id, mesa, fecha, ArrayList<ItemPedido> items
 * - estado ("abierto", "preparando", "servido", "cerrado")
 * - propina
 *
 * ItemPedido:
 * - plato, cantidad, notas, estado
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * PlatoFactory: desde menu.csv
 * Incluye menús del día predefinidos
 *
 * ========================================
 * PARTE 3: STRATEGY (PRECIO)
 * ========================================
 *
 * Interface PrecioStrategy:
 * - calcularPrecio(Plato p, int cantidad): double
 *
 * Implementaciones:
 * - PrecioNormal: precio * cantidad
 * - PrecioHappyHour: -30% en bebidas (17-19h)
 * - PrecioMenuDia: combo con descuento
 * - PrecioGrupo: -10% si >6 personas
 * - Precio2x1: promociones especiales
 *
 * ========================================
 * PARTE 4: STRATEGY (PROPINA)
 * ========================================
 *
 * Interface PropinaStrategy:
 * - calcularPropina(double subtotal): double
 * - getSugerencia(): String
 *
 * - PropinaMexicana: 10-15%
 * - PropinaAmericana: 18-20%
 * - PropinaServicioIncluido: 15% automático
 * - SinPropina: para llevar
 *
 * ========================================
 * PARTE 5: VISITOR
 * ========================================
 *
 * VisitorVentasDia:
 * - Total ventas
 * - Por categoría de plato
 * - Por mesero
 * - Por horario
 *
 * VisitorPlatosPopulares:
 * - Más vendidos
 * - Mejor rentabilidad
 * - Menos vendidos (revisar)
 *
 * VisitorOcupacionMesas:
 * - Rotación de mesas
 * - Tiempos promedio
 * - Zonas más solicitadas
 *
 * VisitorInventarioIngredientes:
 * - Consumo por plato
 * - Ingredientes bajos
 * - Proyección de compras
 */

public class Ejercicio59_Restaurante {

    public static void main(String[] args) {
        // TODO: Implementar

        /*
         * === RESTAURANTE LA BUENA MESA ===
         *
         * Mesas: 20 (capacidad 80 personas)
         * Ocupación actual: 75%
         *
         * Menú: 45 platos
         * Pedidos hoy: 120
         *
         * Ventas del día: $45,000
         * Propinas: $5,400
         *
         * Plato más vendido: Filete Mignon
         * Bebida más vendida: Limonada
         */
    }
}
