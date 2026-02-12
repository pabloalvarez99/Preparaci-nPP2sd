package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 244: EXPORTADORES (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes exportadores de datos (tabla a texto, HTML, CSV).
 *
 * INSTRUCCIONES:
 * 1. Crear interface Exportador con:
 *    - String exportar(ArrayList<ArrayList<String>> tabla)
 *    - String getFormato()
 *
 * 2. Crear implementaciones:
 *    - ExportadorTexto: filas con " | " entre celdas
 *    - ExportadorHTML: <table><tr><td>...</td></tr></table>
 *    - ExportadorCSV: líneas con comas
 *
 * 3. Crear clase TablaDatos con:
 *    - ArrayList<ArrayList<String>> filas
 *    - agregarFila(ArrayList<String> fila)
 *    - exportar(Exportador e): delegar a e.exportar(filas)
 *
 * 4. En el main:
 *    - Tabla 2x2, exportar con texto y CSV
 *
 * SALIDA ESPERADA:
 * Texto: A | B
 *       C | D
 * CSV: A,B
 *      C,D
 */

public class Ejercicio244_Exportador {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Exportador e implementaciones

// TODO: Crear clase TablaDatos
