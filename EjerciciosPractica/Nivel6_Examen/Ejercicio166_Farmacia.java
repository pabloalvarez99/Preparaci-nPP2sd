package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 166: FARMACIA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Medicamentos, recetas, stock y descuentos.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Medicamento con:
 *     - id, nombre, precio, stock, requiereReceta
 *     - accept(MedicamentoVisitor v)
 *     - Método abstracto double getPrecioConIVA()
 *     - Método abstracto String getCategoria()
 *
 * 1.2 Subclases: Genérico, Marca, Controlado
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 MedicamentoFactory: "tipo|id|nombre|precio|stock|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (DESCUENTO)
 * ========================================
 *
 * 3.1 Interface DescuentoFarmaciaStrategy: double aplicar(Medicamento m, int cantidad)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorValorInventario
 * 4.2 VisitorStockBajo
 * 4.3 VisitorConteoPorCategoria
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaFarmacia: cargar, setDescuento, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === FARMACIA ===
 * Medicamentos: 50
 * Valor inventario: $3,200,000
 * Stock bajo: 8
 */

public class Ejercicio166_Farmacia {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Medicamento + subclases, Factory, DescuentoFarmaciaStrategy, Visitor, SistemaFarmacia
