package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 73: VISITOR DE DOCUMENTOS
 * ============================================
 *
 * OBJETIVO: Patrón Visitor para operaciones sobre jerarquía de documentos.
 *
 * INSTRUCCIONES:
 * 1. Crear interface DocumentoVisitor con:
 *    - void visit(Texto txt)
 *    - void visit(PDF pdf)
 *    - void visit(HojaCalculo h)
 *    - void visit(Imagen img)
 *
 * 2. Crear interface Documento con:
 *    - void accept(DocumentoVisitor v)
 *    - String getTitulo()
 *    - long getTamanioBytes()
 *
 * 3. Crear clases que implementan Documento:
 *    - Texto: titulo, tamanioBytes, numeroLineas
 *    - PDF: titulo, tamanioBytes, numeroPaginas
 *    - HojaCalculo: titulo, tamanioBytes, numeroCeldas
 *    - Imagen: titulo, tamanioBytes, ancho, alto (píxeles)
 *
 * 4. Crear VisitorTamanioTotal:
 *    - Acumula getTamanioBytes() de todos
 *    - getTamanioTotal(): long
 *    - getTamanioEnMB(): double
 *
 * 5. Crear VisitorContadorPorTipo:
 *    - Cuenta Texto, PDF, HojaCalculo, Imagen
 *    - getResumen(): String con conteo por tipo
 *
 * 6. Crear VisitorMayorTamanio:
 *    - Encuentra el documento con mayor tamanioBytes
 *    - getDocumentoMayor(): Documento
 *
 * 7. Crear VisitorListado:
 *    - Imprime cada documento con titulo, tipo y tamaño formateado
 *
 * 8. En el main:
 *    - Crear ArrayList<Documento> con 2 textos, 1 PDF, 1 hoja, 2 imágenes
 *    - Aplicar cada visitor
 *    - Mostrar resultados
 *
 * SALIDA ESPERADA:
 * === VISITOR TAMAÑO TOTAL ===
 * Tamaño total: 15.3 MB
 *
 * === CONTADOR POR TIPO ===
 * Texto: 2 | PDF: 1 | Hoja de cálculo: 1 | Imagen: 2
 *
 * === MAYOR TAMAÑO ===
 * Documento mayor: informe.pdf (8.2 MB)
 *
 * === LISTADO ===
 * 1. notas.txt - Texto - 12 KB
 * 2. informe.pdf - PDF - 8.2 MB
 * ...
 */

public class Ejercicio73_DocumentoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface DocumentoVisitor y Documento

// TODO: Crear clases Texto, PDF, HojaCalculo, Imagen

// TODO: Crear VisitorTamanioTotal, VisitorContadorPorTipo, VisitorMayorTamanio, VisitorListado
