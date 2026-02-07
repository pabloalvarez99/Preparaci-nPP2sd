package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 130: SUPERMERCADO (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Productos, categorías, descuentos y reportes de supermercado.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta ProductoSuper con:
 *     - codigo, nombre, precioBase, categoria, stock
 *     - accept(ProductoVisitor v)
 *     - Método abstracto double getPrecioFinal()
 *     - Método abstracto String getSubcategoria()
 *
 * 1.2 Subclases:
 *     Perecedero: fechaVencimiento, getPrecioFinal() con descuento si próximo a vencer
 *     NoPerecedero: getPrecioFinal() = precioBase
 *     Bebida: conAlcohol, getPrecioFinal() + impuesto si alcohol
 *     Limpieza: getPrecioFinal() = precioBase
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 ProductoSuperFactory:
 *     Formato: "tipo|codigo|nombre|precio|categoria|stock|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (DESCUENTO)
 * ========================================
 *
 * 3.1 Interface DescuentoSuperStrategy:
 *     - double aplicar(ProductoSuper p, int cantidad)
 *     - String getNombre()
 *
 * 3.2 SinDescuento, DosPorUno, Porcentaje (10%), PorCantidad (3+ con 15%)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorValorInventario: suma precio * stock
 * 4.2 VisitorStockBajo: stock < umbral
 * 4.3 VisitorConteoPorCategoria
 * 4.4 VisitorProductoMasCaro
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaSupermercado: cargar productos, setDescuento, ejecutarVisitor.
 * App: valor inventario, stock bajo, producto más caro.
 *
 * SALIDA ESPERADA:
 * === SUPERMERCADO ===
 * Productos: 45
 * Valor inventario: $8,500,000
 * Stock bajo: 5 productos
 * Producto más caro: Whisky - $25,000
 */

public class Ejercicio130_Supermercado {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo ProductoSuper + subclases
// TODO: ProductoSuperFactory
// TODO: DescuentoSuperStrategy + implementaciones
// TODO: ProductoVisitor + visitors
// TODO: SistemaSupermercado y App
