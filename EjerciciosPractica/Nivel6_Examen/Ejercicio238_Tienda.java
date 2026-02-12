package Nivel6_Examen;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 238: TIENDA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Productos, categorías, descuentos y reportes.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Producto con:
 *     - id, nombre, precioBase, stock
 *     - accept(ProductoVisitor v)
 *     - Método abstracto double getPrecioVenta()
 *     - Método abstracto String getCategoria()
 *
 * 1.2 Subclases: Electronico, Ropa, Alimento, Hogar
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 ProductoFactory: "tipo|id|nombre|precio|stock|extra"
 *
 * ========================================
 * PARTE 3: STRATEGY (Descuento por categoría)
 * ========================================
 *
 * 3.1 Interface DescuentoStrategy: double aplicar(Producto p)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorValorInventario
 * 4.2 VisitorProductosBajoStock (stock < umbral)
 * 4.3 VisitorConteoPorCategoria
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaTienda: cargar productos, setDescuento, ejecutar visitors.
 *
 * SALIDA ESPERADA:
 * === TIENDA ===
 * Productos: 500
 * Valor inventario: $X
 * Bajo stock: 20
 */

public class Ejercicio238_Tienda {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Producto + subclases, Factory, DescuentoStrategy, Visitor, SistemaTienda
