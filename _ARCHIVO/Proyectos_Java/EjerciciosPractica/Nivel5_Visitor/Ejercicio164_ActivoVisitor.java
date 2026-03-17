package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 164: VISITOR DE ACTIVOS (CONTABILIDAD)
 * ============================================
 *
 * OBJETIVO: Visitor para activos fijos, inventario e intangibles.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ActivoVisitor con:
 *    - void visit(ActivoFijo a)
 *    - void visit(Inventario a)
 *    - void visit(ActivoIntangible a)
 *
 * 2. Crear clase abstracta Activo con:
 *    - id, nombre, valor, depreciado (boolean)
 *    - accept(ActivoVisitor v)
 *    - Método abstracto double getValorLibros()
 *    - Método abstracto String getTipoActivo()
 *
 * 3. Crear subclases:
 *    - ActivoFijo: vidaUtilAnios, getValorLibros() = valor - depreciación acumulada
 *    - Inventario: cantidad, valorUnitario, getValorLibros() = cantidad * valorUnitario
 *    - ActivoIntangible: getValorLibros() = valor (o amortizado)
 *
 * 4. Crear VisitorValorTotal: suma getValorLibros()
 * 5. Crear VisitorConteoPorTipo
 * 6. Crear VisitorActivoMayorValor
 * 7. Crear VisitorSoloDepreciados
 *
 * 8. En el main:
 *    - Lista con 2 fijos, 1 inventario, 1 intangible
 *
 * SALIDA ESPERADA:
 * === ACTIVOS ===
 * Valor total libros: $85,000,000
 * Por tipo: Fijo 2 | Inventario 1 | Intangible 1
 * Mayor valor: Activo Fijo Maquinaria ($50,000,000)
 */

public class Ejercicio164_ActivoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ActivoVisitor y clase abstracta Activo + subclases

// TODO: Crear visitors valor total, conteo, mayor valor, depreciados
