package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 217: VISITOR DE DOCUMENTOS
 * ============================================
 *
 * OBJETIVO: Visitor para elementos de documento (párrafo, imagen, tabla).
 *
 * INSTRUCCIONES:
 * 1. Crear interface DocumentoVisitor con:
 *    - void visit(Parrafo p)
 *    - void visit(Imagen i)
 *    - void visit(Tabla t)
 *
 * 2. Crear clase abstracta ElementoDocumento con:
 *    - id, contenido (String o relevante)
 *    - accept(DocumentoVisitor v)
 *    - Método abstracto String getTipo()
 *
 * 3. Crear subclases: Parrafo, Imagen (url, ancho, alto), Tabla (filas, columnas)
 *
 * 4. Crear VisitorContarPalabras: solo en párrafos (split por espacios)
 * 5. Crear VisitorExportarHTML: genera fragmento HTML por tipo
 * 6. Crear VisitorResumen: cuenta párrafos, imágenes, tablas
 *
 * 7. En el main:
 *    - Documento con 2 párrafos, 1 imagen, 1 tabla
 *
 * SALIDA ESPERADA:
 * Palabras totales: 25
 * Párrafos: 2 | Imágenes: 1 | Tablas: 1
 */

public class Ejercicio217_DocumentoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface DocumentoVisitor y ElementoDocumento + subclases

// TODO: Crear visitors ContarPalabras, ExportarHTML, Resumen
