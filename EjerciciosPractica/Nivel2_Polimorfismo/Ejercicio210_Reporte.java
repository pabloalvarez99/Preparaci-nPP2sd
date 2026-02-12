package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 210: REPORTES (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes formatos de reporte (texto, HTML, CSV).
 *
 * INSTRUCCIONES:
 * 1. Crear interface Reporte con:
 *    - String generar(String titulo, ArrayList<String> lineas)
 *    - String getFormato()
 *    - String getExtension()
 *
 * 2. Crear implementaciones:
 *    - ReporteTexto: título + líneas con " - "
 *    - ReporteHTML: <h1>titulo</h1><ul><li>...</li></ul>
 *    - ReporteCSV: titulo como primera línea, lineas con comas si hay
 *
 * 3. Crear clase GeneradorReportes con:
 *    - Reporte estrategia (polimórfico)
 *    - setFormato(Reporte r)
 *    - generarReporte(titulo, lineas)
 *    - imprimir(Reporte r, titulo, lineas): usa r.generar y muestra
 *
 * 4. En el main:
 *    - Mismo contenido en texto y HTML
 *
 * SALIDA ESPERADA:
 * --- Reporte texto ---
 * Ventas 2024 - Item A - Item B
 * --- Reporte HTML ---
 * <h1>Ventas 2024</h1><ul>...
 */

public class Ejercicio210_Reporte {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Reporte e implementaciones

// TODO: Crear clase GeneradorReportes
