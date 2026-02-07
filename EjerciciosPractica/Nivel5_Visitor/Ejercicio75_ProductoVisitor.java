package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 75: VISITOR DE PRODUCTOS (INVENTARIO)
 * ============================================
 *
 * OBJETIVO: Visitor para reportes y estadísticas sobre productos por tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ProductoVisitor con:
 *    - void visit(Electronico e)
 *    - void visit(Ropa r)
 *    - void visit(Alimento a)
 *    - void visit(Libro l)
 *    - void visit(Juguete j)
 *
 * 2. Crear clase abstracta Producto con:
 *    - id, nombre, precioBase, stock
 *    - accept(ProductoVisitor v) abstracto
 *    - Método abstracto double getPrecioConImpuesto()
 *    - Método abstracto String getCategoria()
 *
 * 3. Crear subclases:
 *    - Electronico: garantiaMeses, getPrecioConImpuesto(): +18%
 *    - Ropa: talla, material, getPrecioConImpuesto(): +10%
 *    - Alimento: fechaVencimiento, getPrecioConImpuesto(): +5%
 *    - Libro: autor, isbn, getPrecioConImpuesto(): sin impuesto (0%)
 *    - Juguete: edadMinima, getPrecioConImpuesto(): +15%
 *
 * 4. Crear VisitorValorInventario:
 *    - Suma precioBase * stock de cada producto
 *    - getValorTotal(): double
 *
 * 5. Crear VisitorImpuestosTotales:
 *    - Suma (getPrecioConImpuesto() - precioBase) * stock por producto
 *    - getTotalImpuestos(): double
 *
 * 6. Crear VisitorProductosBajoStock:
 *    - Umbral mínimo (ej. 5)
 *    - getProductosBajoStock(int umbral): ArrayList<Producto>
 *
 * 7. Crear VisitorConteoPorCategoria:
 *    - Cuenta productos por categoría
 *    - getResumen(): String
 *
 * 8. En el main:
 *    - Crear inventario con 2 electrónicos, 1 ropa, 2 alimentos, 1 libro, 1 juguete
 *    - Aplicar cada visitor
 *    - Mostrar valor inventario, impuestos, productos bajo stock, conteo
 *
 * SALIDA ESPERADA:
 * === VALOR INVENTARIO ===
 * Valor total (precio base x stock): $15,420.00
 *
 * === IMPUESTOS ===
 * Total impuestos en inventario: $1,850.40
 *
 * === PRODUCTOS BAJO STOCK (mín 5) ===
 * - Mouse Logitech (stock: 3)
 * - Camiseta Nike (stock: 2)
 *
 * === POR CATEGORÍA ===
 * Electrónico: 2 | Ropa: 1 | Alimento: 2 | Libro: 1 | Juguete: 1
 */

public class Ejercicio75_ProductoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ProductoVisitor

// TODO: Crear clase abstracta Producto y subclases

// TODO: Crear VisitorValorInventario, VisitorImpuestosTotales, VisitorProductosBajoStock, VisitorConteoPorCategoria
