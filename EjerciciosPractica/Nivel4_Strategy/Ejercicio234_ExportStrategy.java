package Nivel4_Strategy;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 234: STRATEGY DE EXPORTACIÓN
 * ============================================
 *
 * OBJETIVO: Exportar lista de strings en distintos formatos.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ExportStrategy con:
 *    - String exportar(ArrayList<String> datos)
 *    - String getExtension()
 *
 * 2. Crear implementaciones:
 *    - CSVStrategy: línea por línea, campos separados por coma
 *    - JSONStrategy: ["item1","item2"] (formato JSON array simple)
 *    - XMLStrategy: <items><item>X</item></items>
 *    - LineasStrategy: una línea por ítem, sin formato especial
 *
 * 3. Crear clase Exportador (Contexto):
 *    - ExportStrategy estrategia
 *    - setEstrategia(ExportStrategy s)
 *    - exportar(ArrayList<String> datos)
 *
 * 4. En el main:
 *    - Lista ["A","B","C"] en CSV y JSON
 *
 * SALIDA ESPERADA:
 * CSV: A,B,C
 * JSON: ["A","B","C"]
 */

public class Ejercicio234_ExportStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ExportStrategy e implementaciones

// TODO: Crear clase Exportador (Contexto)
