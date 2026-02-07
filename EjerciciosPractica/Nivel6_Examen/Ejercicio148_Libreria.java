package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 148: LIBRERÍA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Libros, préstamos, multas y reportes en librería/biblioteca.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Item con:
 *     - id, titulo, disponible (boolean)
 *     - accept(ItemVisitor v)
 *     - Método abstracto double getPrecioReposicion()
 *     - Método abstracto String getTipoItem()
 *
 * 1.2 Subclases:
 *     Libro: autor, isbn, getTipoItem() "Libro"
 *     Revista: numero, getTipoItem() "Revista"
 *     DVD: duracionMin, getTipoItem() "DVD"
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 ItemFactory: Formato "tipo|id|titulo|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (MULTA)
 * ========================================
 *
 * 3.1 Interface MultaStrategy: double calcular(int diasAtraso, Item item)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorValorReposicionTotal
 * 4.2 VisitorConteoPorTipo
 * 4.3 VisitorItemsDisponibles
 * 4.4 VisitorItemMasValioso
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaLibreria: cargar items, setMulta, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === LIBRERÍA ===
 * Items: 120
 * Valor reposición total: $2,500,000
 * Disponibles: 85
 */

public class Ejercicio148_Libreria {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Item + subclases, Factory, MultaStrategy, Visitor, SistemaLibreria
