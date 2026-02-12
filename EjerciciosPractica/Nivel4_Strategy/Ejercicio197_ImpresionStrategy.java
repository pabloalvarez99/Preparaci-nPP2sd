package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 197: STRATEGY DE IMPRESIÓN (FORMATO)
 * ============================================
 *
 * OBJETIVO: Strategy para formatear salida de un objeto (ej. reporte).
 *
 * INSTRUCCIONES:
 * 1. Crear interface ImpresionStrategy con:
 *    - String formatear(String titulo, String[] lineas)
 *    - String getNombreFormato()
 *
 * 2. Crear implementaciones:
 *    - FormatoSimple: "titulo\nlinea1\nlinea2"
 *    - FormatoCaja: bordes con *, título centrado
 *    - FormatoNumerado: "1. linea1\n2. linea2"
 *    - FormatoHTML: "<h1>titulo</h1><ul><li>...</li></ul>"
 *    - FormatoJSON: "{\"titulo\":\"...\", \"lineas\":[...]}"
 *
 * 3. Crear clase Reporte (Contexto):
 *    - titulo, ArrayList<String> lineas
 *    - ImpresionStrategy estrategia
 *    - setFormato(ImpresionStrategy s)
 *    - String imprimir()
 *
 * 4. En el main:
 *    - Reporte con 3 líneas, imprimir en Simple y en Caja
 *
 * SALIDA ESPERADA:
 * === SIMPLE ===
 * Reporte Ventas
 * Item 1
 * Item 2
 *
 * === CAJA ===
 * ******************
 * * Reporte Ventas *
 * ******************
 * * Item 1         *
 * * Item 2         *
 */

public class Ejercicio197_ImpresionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ImpresionStrategy e implementaciones

// TODO: Crear clase Reporte (Contexto)
