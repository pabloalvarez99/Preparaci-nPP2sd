package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 52: TIENDA ONLINE (EXAMEN COMPLETO)
 * ============================================
 *
 * Tiempo estimado: 90 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * E-commerce con productos, categorías, carritos y reportes.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * Producto (abstracta):
 * - id, nombre, precio, stock, marca, categoria
 * - getImpuesto(): double abstracto
 * - getTiempoGarantia(): int abstracto (meses)
 *
 * Subclases:
 * - Electronico: voltaje, garantiaExtendida → impuesto 16%, garantía 12 meses
 * - Ropa: talla, color, material → impuesto 8%, garantía 1 mes
 * - Alimento: fechaCaducidad, calorias → impuesto 0%, garantía 0
 * - Mueble: dimensiones, peso, material → impuesto 16%, garantía 6 meses
 * - Libro: autor, editorial, paginas → impuesto 0%, garantía 0
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * ProductoFactory:
 * - Carga desde productos.csv
 * - Formato: tipo,nombre,precio,stock,marca,categoria,extras...
 *
 * ========================================
 * PARTE 3: STRATEGY (ENVÍO)
 * ========================================
 *
 * Interface EnvioStrategy:
 * - calcularCosto(Carrito c, String destino): double
 * - getTiempoEntrega(): int (días)
 * - getNombre(): String
 *
 * Implementaciones:
 * - EnvioGratis: >$500 compra, 7-10 días
 * - EnvioEstandar: peso * $0.5 + distancia * $0.1, 5-7 días
 * - EnvioExpress: costo doble, 1-2 días
 * - EnvioInternacional: costo x3 + aduanas 20%, 15-30 días
 *
 * ========================================
 * PARTE 4: STRATEGY (DESCUENTO)
 * ========================================
 *
 * Interface DescuentoStrategy:
 * - aplicar(double subtotal): double
 * - getDescripcion(): String
 *
 * Implementaciones:
 * - SinDescuento
 * - CuponPorcentaje: X% off
 * - CuponMontoFijo: $X off
 * - DescuentoPrimeraCompra: 15%
 * - DescuentoVIP: 20%
 *
 * ========================================
 * PARTE 5: VISITOR
 * ========================================
 *
 * VisitorInventario:
 * - Valor total por categoría
 * - Productos bajo stock
 * - Productos más vendidos
 *
 * VisitorImpuestos:
 * - Total impuestos por categoría
 * - Productos exentos vs gravados
 *
 * VisitorReporteVentas:
 * - Ventas del día/semana/mes
 * - Productos más vendidos
 * - Categorías más rentables
 *
 * ========================================
 * PARTE 6: SISTEMA
 * ========================================
 *
 * Tienda:
 * - Cargar catálogo
 * - Crear carrito
 * - Agregar productos
 * - Aplicar cupón
 * - Seleccionar envío
 * - Procesar compra
 * - Generar reportes
 */

public class Ejercicio52_TiendaOnline {

    public static void main(String[] args) {
        // TODO: Implementar

        /*
         * === TIENDA ONLINE ===
         *
         * Catálogo cargado: 50 productos
         *
         * Tu carrito:
         * [1] Laptop HP ($999) x1
         * [2] Camiseta Nike ($35) x2
         * [3] Libro "Java" ($45) x1
         *
         * Subtotal: $1,114.00
         * Descuento VIP (20%): -$222.80
         * Impuestos: $159.84
         * Envío Express: $25.00
         *
         * TOTAL: $1,076.04
         * Entrega estimada: 2 días
         */
    }
}
