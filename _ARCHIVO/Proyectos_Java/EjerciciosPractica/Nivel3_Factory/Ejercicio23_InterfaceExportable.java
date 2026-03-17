package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 23: INTERFACE EXPORTABLE
 * ============================================
 *
 * OBJETIVO: Implementar múltiples formatos de exportación.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Reporte con:
 *    - Atributos: titulo, fecha, autor, ArrayList<String> datos
 *    - Constructor, getters
 *    - agregarDato(String dato)
 *
 * 2. Crear interface Exportable con:
 *    - String exportar(Reporte reporte)
 *    - String getExtension()
 *    - String getMimeType()
 *    - String getNombre()
 *
 * 3. Crear clase ExportadorPDF implementa Exportable:
 *    - exportar(): retorna formato simulado PDF
 *      "=== PDF DOCUMENT ===\n[titulo]\nAutor: [autor]\n..."
 *    - getExtension(): ".pdf"
 *    - getMimeType(): "application/pdf"
 *
 * 4. Crear clase ExportadorExcel implementa Exportable:
 *    - exportar(): retorna formato CSV simulando Excel
 *      "titulo,fecha,autor\n[valores]\nDatos:\ndato1\ndato2\n..."
 *    - getExtension(): ".xlsx"
 *    - getMimeType(): "application/vnd.ms-excel"
 *
 * 5. Crear clase ExportadorJSON implementa Exportable:
 *    - exportar(): retorna formato JSON
 *      {"titulo": "...", "fecha": "...", "datos": [...]}
 *    - getExtension(): ".json"
 *    - getMimeType(): "application/json"
 *
 * 6. Crear clase ExportadorXML implementa Exportable:
 *    - exportar(): retorna formato XML
 *      <reporte><titulo>...</titulo>...</reporte>
 *    - getExtension(): ".xml"
 *    - getMimeType(): "application/xml"
 *
 * 7. Crear clase ExportadorHTML implementa Exportable:
 *    - exportar(): retorna HTML
 *      <html><body><h1>titulo</h1>...</body></html>
 *    - getExtension(): ".html"
 *    - getMimeType(): "text/html"
 *
 * 8. Crear clase GestorExportacion con:
 *    - exportarTodos(Reporte reporte, ArrayList<Exportable> exportadores)
 *    - Simula guardar archivo con nombre: reporte_fecha.extension
 *
 * 9. En el main:
 *    - Crear un reporte con datos de ventas
 *    - Exportar en todos los formatos
 *    - Mostrar preview de cada exportación
 *
 * SALIDA ESPERADA:
 * === EXPORTANDO REPORTE ===
 *
 * Formato: PDF
 * Archivo: reporte_2024-01-15.pdf
 * Preview:
 * === PDF DOCUMENT ===
 * Reporte de Ventas Enero 2024
 * Autor: Juan Pérez
 * Fecha: 2024-01-15
 * ---
 * Ventas Q1: $50,000
 * Ventas Q2: $65,000
 * ...
 *
 * Formato: JSON
 * Archivo: reporte_2024-01-15.json
 * Preview:
 * {
 *   "titulo": "Reporte de Ventas Enero 2024",
 *   "autor": "Juan Pérez",
 *   "fecha": "2024-01-15",
 *   "datos": [
 *     "Ventas Q1: $50,000",
 *     "Ventas Q2: $65,000"
 *   ]
 * }
 *
 * ... (otros formatos)
 *
 * Exportación completada: 5 archivos generados
 */

public class Ejercicio23_InterfaceExportable {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Reporte

// TODO: Crear interface Exportable

// TODO: Crear ExportadorPDF, ExportadorExcel, ExportadorJSON, ExportadorXML, ExportadorHTML

// TODO: Crear clase GestorExportacion
