package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 237: VISITOR DE FORMULARIO
 * ============================================
 *
 * OBJETIVO: Visitor para campos de formulario (texto, número, checkbox, select).
 *
 * INSTRUCCIONES:
 * 1. Crear interface FormularioVisitor con:
 *    - void visit(CampoTexto c)
 *    - void visit(CampoNumero c)
 *    - void visit(Checkbox c)
 *    - void visit(Select c)
 *
 * 2. Crear clase abstracta Campo con:
 *    - id, etiqueta, valor (String), requerido
 *    - accept(FormularioVisitor v)
 *    - Método abstracto String getTipo()
 *
 * 3. Crear subclases: CampoTexto, CampoNumero, Checkbox (boolean), Select (opciones)
 *
 * 4. Crear VisitorValidar: campos requeridos no vacíos
 * 5. Crear VisitorContarPorTipo
 * 6. Crear VisitorExportarValores: mapa id -> valor
 *
 * 7. En el main:
 *    - Formulario con nombre (texto), edad (número), acepta (checkbox)
 *
 * SALIDA ESPERADA:
 * Campos: 3
 * Válido: true/false según valores
 */

public class Ejercicio237_FormularioVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface FormularioVisitor y Campo + subclases

// TODO: Crear visitors Validar, Contar, ExportarValores
