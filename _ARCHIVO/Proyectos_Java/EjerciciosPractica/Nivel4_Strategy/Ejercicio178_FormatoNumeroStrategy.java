package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 178: STRATEGY DE FORMATO NÚMERO
 * ============================================
 *
 * OBJETIVO: Strategy para formatear números (moneda, porcentaje, etc.).
 *
 * INSTRUCCIONES:
 * 1. Crear interface FormatoNumeroStrategy con:
 *    - String formatear(double valor)
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *    - FormatoMoneda: "$1.234,56" o "$1,234.56" según locale (simular CL)
 *    - FormatoPorcentaje: "45,5%"
 *    - FormatoEntero: sin decimales
 *    - FormatoDecimal: N decimales (constructor)
 *    - FormatoCientifico: "1.23E+02"
 *
 * 3. Crear clase Formateador (Contexto):
 *    - FormatoNumeroStrategy estrategia
 *    - setEstrategia(FormatoNumeroStrategy s)
 *    - String formatear(double valor)
 *
 * 4. En el main:
 *    - 1234.5 como moneda y porcentaje
 *
 * SALIDA ESPERADA:
 * 1234.5 -> Moneda: $1.234,50
 * 0.455 -> Porcentaje: 45,5%
 */

public class Ejercicio178_FormatoNumeroStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface FormatoNumeroStrategy e implementaciones

// TODO: Crear clase Formateador (Contexto)
