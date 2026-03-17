package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 255: VISITOR DE RECURSOS (PROYECTO)
 * ============================================
 *
 * OBJETIVO: Visitor para recursos de proyecto (archivo, carpeta, enlace).
 *
 * INSTRUCCIONES:
 * 1. Crear interface RecursoVisitor con:
 *    - void visit(ArchivoRecurso a)
 *    - void visit(CarpetaRecurso c)
 *    - void visit(EnlaceRecurso e)
 *
 * 2. Crear clase abstracta Recurso con:
 *    - nombre, ruta (String)
 *    - accept(RecursoVisitor v)
 *    - Método abstracto String getTipo()
 *
 * 3. Crear subclases:
 *    - ArchivoRecurso: extension, tamaño
 *    - CarpetaRecurso: ArrayList<Recurso> hijos
 *    - EnlaceRecurso: target (String)
 *
 * 4. Crear VisitorTamanioTotal: suma tamaños (carpeta = suma hijos)
 * 5. Crear VisitorContarPorTipo
 * 6. Crear VisitorListarRutas
 *
 * 7. En el main:
 *    - Carpeta con 2 archivos y 1 enlace
 *
 * SALIDA ESPERADA:
 * Tamaño total: 150
 * Archivos: 2 | Carpetas: 1 | Enlaces: 1
 */

public class Ejercicio255_RecursoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface RecursoVisitor y Recurso + subclases

// TODO: Crear visitors Tamanio, Contar, ListarRutas
