package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 44: VISITOR DE PRODUCTOS
 * ============================================
 *
 * OBJETIVO: Visitor para cálculos de inventario.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ProductoVisitor con:
 *    - void visit(Electronico e)
 *    - void visit(Ropa r)
 *    - void visit(Alimento a)
 *    - void visit(Mueble m)
 *
 * 2. Crear clase abstracta Producto:
 *    - Atributos: sku, nombre, precio, stock, categoria
 *    - accept(ProductoVisitor v)
 *    - getValorInventario(): precio * stock
 *
 * 3. Crear subclases:
 *
 *    Electronico:
 *    - Atributos: garantiaMeses, voltaje
 *    - Margen de ganancia: 25%
 *
 *    Ropa:
 *    - Atributos: talla, color, material
 *    - Margen de ganancia: 60%
 *
 *    Alimento:
 *    - Atributos: fechaCaducidad, calorias, esPerecedero
 *    - Margen de ganancia: 15%
 *
 *    Mueble:
 *    - Atributos: material, peso, dimensiones
 *    - Margen de ganancia: 40%
 *
 * 4. Crear VisitorValorInventario:
 *    - Calcula valor total del inventario
 *    - getValorTotal(): double
 *
 * 5. Crear VisitorMargenGanancia:
 *    - Calcula ganancia potencial si se vende todo
 *    - getGananciaPorTipo(): detalle por categoría
 *    - getGananciaTotal(): double
 *
 * 6. Crear VisitorStockBajo:
 *    - Atributo: umbral por tipo (diferentes para cada uno)
 *    - Encuentra productos por debajo del umbral
 *    - getProductosReorden(): ArrayList
 *
 * 7. Crear VisitorCaducidadProxima:
 *    - Solo aplica a Alimentos
 *    - Encuentra productos que caducan en X días
 *    - getProximosACaducar(): ArrayList
 *
 * 8. Crear VisitorReporteVentas:
 *    - Genera reporte con proyección de ventas
 *    - Considera rotación diferente por tipo
 *
 * 9. En el main:
 *    - Crear inventario variado
 *    - Aplicar visitors
 *    - Generar reporte de gestión
 *
 * SALIDA ESPERADA:
 * === ANÁLISIS DE INVENTARIO ===
 *
 * Productos: 25
 *
 * --- Valor del Inventario ---
 * Electrónicos: $45,000 (8 productos)
 * Ropa: $12,000 (10 productos)
 * Alimentos: $5,000 (5 productos)
 * Muebles: $20,000 (2 productos)
 * TOTAL: $82,000
 *
 * --- Margen de Ganancia Potencial ---
 * Electrónicos (25%): $11,250
 * Ropa (60%): $7,200
 * Alimentos (15%): $750
 * Muebles (40%): $8,000
 * GANANCIA POTENCIAL: $27,200
 *
 * --- Productos con Stock Bajo ---
 * ⚠️ Laptop HP (stock: 2, mínimo: 5)
 * ⚠️ Camiseta Nike (stock: 3, mínimo: 10)
 * ⚠️ Leche (stock: 5, mínimo: 20)
 *
 * --- Productos Próximos a Caducar ---
 * 🕐 Yogurt (caduca en 3 días) - stock: 15
 * 🕐 Pan (caduca en 2 días) - stock: 8
 * Valor en riesgo: $150
 */

public class Ejercicio44_ProductoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ProductoVisitor

// TODO: Crear clase abstracta Producto y subclases

// TODO: Crear todos los visitors
