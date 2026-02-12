package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 235: VISITOR DE MENÚ (NAVEGACIÓN)
 * ============================================
 *
 * OBJETIVO: Visitor para elementos de menú (ítem, submenú, separador).
 *
 * INSTRUCCIONES:
 * 1. Crear interface MenuVisitor con:
 *    - void visit(ItemMenu i)
 *    - void visit(Submenu s)
 *    - void visit(Separador sep)
 *
 * 2. Crear clase abstracta ElementoMenu con:
 *    - id, etiqueta (String)
 *    - accept(MenuVisitor v)
 *    - Método abstracto String getTipo()
 *
 * 3. Crear subclases:
 *    - ItemMenu: accion (String), habilitado
 *    - Submenu: ArrayList<ElementoMenu> hijos
 *    - Separador: sin hijos
 *
 * 4. Crear VisitorContarItems: solo cuenta ItemMenu (no separadores)
 * 5. Crear VisitorImprimirRuta: imprime ruta jerárquica (ej. Archivo > Abrir)
 * 6. Crear VisitorListarHabilitados
 *
 * 7. En el main:
 *    - Menú Archivo (Abrir, Cerrar, ---, Salir), Editar (Deshacer)
 *
 * SALIDA ESPERADA:
 * Items: 5
 * Habilitados: 5
 */

public class Ejercicio235_MenuVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface MenuVisitor y ElementoMenu + subclases

// TODO: Crear visitors Contar, ImprimirRuta, ListarHabilitados
