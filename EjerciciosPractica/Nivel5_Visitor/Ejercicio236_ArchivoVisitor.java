package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 236: VISITOR DE SISTEMA DE ARCHIVOS
 * ============================================
 *
 * OBJETIVO: Visitor para archivos y carpetas (tamaño, conteo, extensión).
 *
 * INSTRUCCIONES:
 * 1. Crear interface FileSystemVisitor con:
 *    - void visit(Archivo a)
 *    - void visit(Carpeta c)
 *
 * 2. Crear clase abstracta ElementoFS con:
 *    - nombre (String), tamaño (long, 0 para carpeta hasta calcular)
 *    - accept(FileSystemVisitor v)
 *    - Método abstracto long getTamanioTotal()
 *
 * 3. Crear subclases:
 *    - Archivo: extension, tamaño en bytes
 *    - Carpeta: ArrayList<ElementoFS> hijos, getTamanioTotal = suma hijos
 *
 * 4. Crear VisitorTamanioTotal
 * 5. Crear VisitorContarPorTipo: archivos vs carpetas
 * 6. Crear VisitorArchivosPorExtension: agrupa por extensión (.java, .txt)
 *
 * 7. En el main:
 *    - Carpeta con 2 archivos .java (100, 200) y 1 .txt (50)
 *
 * SALIDA ESPERADA:
 * Tamaño total: 350
 * Archivos: 3 | Carpetas: 1
 * .java: 2 | .txt: 1
 */

public class Ejercicio236_ArchivoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface FileSystemVisitor y ElementoFS + subclases

// TODO: Crear visitors Tamanio, Contar, PorExtension
