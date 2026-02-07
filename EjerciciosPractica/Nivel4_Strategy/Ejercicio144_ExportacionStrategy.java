package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 144: STRATEGY DE EXPORTACIÓN
 * ============================================
 *
 * OBJETIVO: Strategy para exportar datos en distintos formatos.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ExportacionStrategy con:
 *    - String exportar(String[][] datos)
 *    - String getExtension()
 *    - String getNombreFormato()
 *
 * 2. Crear implementaciones (datos = tabla String[][]):
 *
 *    ExportarCSV: "nombre,edad\nJuan,25\nMaria,30"
 *
 *    ExportarJSON (simulado): "[{\"nombre\":\"Juan\",\"edad\":25},...]"
 *
 *    ExportarXML (simulado): "<datos><fila><nombre>Juan</nombre>..."
 *
 *    ExportarHTML: "<table><tr><th>nombre</th>...<td>Juan</td>..."
 *
 * 3. Crear clase Exportador (Contexto):
 *    - ExportacionStrategy estrategia
 *    - setEstrategia(ExportacionStrategy s)
 *    - exportar(String[][] datos): delega
 *
 * 4. En el main:
 *    - Crear tabla 2x2, exportar a CSV y HTML
 *
 * SALIDA ESPERADA:
 * === CSV ===
 * nombre,edad
 * Juan,25
 *
 * === HTML ===
 * <table><tr><th>nombre</th><th>edad</th></tr>...
 */

public class Ejercicio144_ExportacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ExportacionStrategy e implementaciones

// TODO: Crear clase Exportador (Contexto)
