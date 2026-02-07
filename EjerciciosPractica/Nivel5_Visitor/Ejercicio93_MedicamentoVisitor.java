package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 93: VISITOR DE MEDICAMENTOS
 * ============================================
 *
 * OBJETIVO: Visitor para inventario y estadísticas de medicamentos.
 *
 * INSTRUCCIONES:
 * 1. Crear interface MedicamentoVisitor con:
 *    - void visit(Analgesico a)
 *    - void visit(Antibiotico a)
 *    - void visit(Vitamina v)
 *    - void visit(Antiacido a)
 *    - void visit(Cronico c)
 *
 * 2. Crear clase abstracta Medicamento con:
 *    - id, nombre, precio, stock, requiereReceta (boolean)
 *    - accept(MedicamentoVisitor v)
 *    - Método abstracto String getCategoria()
 *    - Método abstracto int getDiasValidez()
 *
 * 3. Crear subclases:
 *    - Analgesico: getCategoria() "Analgésico", getDiasValidez() 365
 *    - Antibiotico: getCategoria() "Antibiótico", getDiasValidez() 180
 *    - Vitamina: getCategoria() "Vitamina", getDiasValidez() 365
 *    - Antiacido: getCategoria() "Antiácido", getDiasValidez() 365
 *    - Cronico: getCategoria() "Crónico", getDiasValidez() 90
 *
 * 4. Crear VisitorValorInventario:
 *    - Suma precio * stock
 *
 * 5. Crear VisitorStockBajo:
 *    - Umbral (ej. 10), getMedicamentosBajoStock(int umbral)
 *
 * 6. Crear VisitorRequierenReceta:
 *    - Lista los que tienen requiereReceta == true
 *
 * 7. Crear VisitorConteoPorCategoria:
 *    - Cuenta por getCategoria()
 *
 * 8. Crear VisitorMedicamentoMasCaro:
 *    - El de mayor precio (o mayor precio*stock)
 *
 * 9. En el main:
 *    - Lista con 2 analgésicos, 1 antibiótico, 2 vitaminas, 1 crónico
 *    - Aplicar visitors
 *
 * SALIDA ESPERADA:
 * === FARMACIA - VISITORS ===
 * Valor inventario: $1,250,000
 * Con stock bajo (min 10): Paracetamol (5), Ibuprofeno (8)
 * Requieren receta: Amoxicilina, Metformina
 * Por categoría: Analgésico 2 | Antibiótico 1 | Vitamina 2 | Crónico 1
 * Medicamento más caro: Metformina - $15,000
 */

public class Ejercicio93_MedicamentoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface MedicamentoVisitor

// TODO: Crear clase abstracta Medicamento y subclases

// TODO: Crear VisitorValorInventario, VisitorStockBajo, VisitorRequierenReceta, VisitorConteoPorCategoria, VisitorMedicamentoMasCaro
