package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 113: FERRETERÍA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Inventario de productos, categorías y ventas en ferretería.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta ProductoFerreteria con:
 *     - codigo, nombre, precioUnitario, stock, categoria
 *     - accept(ProductoVisitor v)
 *     - Método abstracto double getPrecioConIVA()
 *     - Método abstracto String getSubcategoria()
 *
 * 1.2 Subclases:
 *     Herramienta: tipo (manual/electrico), getPrecioConIVA() +19%
 *     Pintura: litros, color, getPrecioConIVA() +19%
 *     Electricidad: voltaje, getPrecioConIVA() +19%
 *     Tuberia: material (pvc/cobre), metros, getPrecioConIVA() +19%
 *     Tornilleria: unidad (caja/bolsa), getPrecioConIVA() +19%
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 ProductoFerreteriaFactory:
 *     Formato: "tipo|codigo|nombre|precio|stock|categoria|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (DESCUENTO)
 * ========================================
 *
 * 3.1 Interface DescuentoFerreteriaStrategy:
 *     - double aplicar(double subtotal, int cantidadItems)
 *     - String getNombre()
 *
 * 3.2 SinDescuento, DescuentoMayorista (5% si cantidad>10), DescuentoContado (3%)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorValorInventario: suma precioUnitario * stock
 * 4.2 VisitorStockBajo: productos con stock < umbral
 * 4.3 VisitorConteoPorSubcategoria
 * 4.4 VisitorProductoMasCaro
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaFerreteria: cargar productos, setDescuento, ejecutarVisitor.
 * App: valor inventario, stock bajo, producto más caro.
 *
 * SALIDA ESPERADA:
 * === FERRETERÍA ===
 * Productos: 25
 * Valor inventario: $4,250,000
 * Stock bajo (min 5): 3 productos
 * Producto más caro: Taladro inalámbrico - $85,000
 */

public class Ejercicio113_Fereteria {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo ProductoFerreteria + subclases
// TODO: ProductoFerreteriaFactory
// TODO: DescuentoFerreteriaStrategy + implementaciones
// TODO: ProductoVisitor + visitors
// TODO: SistemaFerreteria y App
