package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 32: STRATEGY DE IMPUESTOS
 * ============================================
 *
 * OBJETIVO: Strategy con cálculos financieros variables.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ImpuestoStrategy con:
 *    - double calcular(double montoBase)
 *    - String getNombre()
 *    - double getPorcentaje()
 *    - String getDescripcion()
 *
 * 2. Crear implementaciones:
 *
 *    IVAStrategy:
 *    - calcular(): montoBase * 0.16
 *    - getPorcentaje(): 16.0
 *    - getNombre(): "IVA"
 *
 *    ISRStrategy:
 *    - Atributo: tabla de rangos y porcentajes
 *    - calcular(): según tabla progresiva
 *      * 0 - 10,000: 10%
 *      * 10,001 - 30,000: 15%
 *      * 30,001 - 60,000: 20%
 *      * 60,001+: 30%
 *    - getNombre(): "ISR"
 *
 *    IEPSStrategy:
 *    - calcular(): montoBase * 0.08
 *    - getNombre(): "IEPS"
 *
 *    ExentoStrategy:
 *    - calcular(): 0
 *    - getNombre(): "Exento"
 *
 *    ImportacionStrategy:
 *    - calcular(): montoBase * 0.20 (arancel) + IVA sobre total
 *    - getNombre(): "Importación"
 *
 * 3. Crear clase Producto con:
 *    - Atributos: nombre, precioBase, ImpuestoStrategy estrategia
 *    - getPrecioFinal(): precioBase + estrategia.calcular(precioBase)
 *    - getDesglose(): String con detalle
 *
 * 4. Crear clase CalculadoraFiscal con:
 *    - calcularImpuestos(ArrayList<Producto> productos)
 *    - getResumenPorTipo(): agrupa por tipo de impuesto
 *    - getTotalRecaudado(): suma de impuestos
 *
 * 5. En el main:
 *    - Crear productos con diferentes estrategias
 *    - Calcular impuestos
 *    - Mostrar resumen fiscal
 *
 * SALIDA ESPERADA:
 * === CÁLCULO DE IMPUESTOS ===
 *
 * Producto: Laptop
 * Precio base: $15,000.00
 * Impuesto: IVA (16%)
 * Impuesto calculado: $2,400.00
 * Precio final: $17,400.00
 *
 * Producto: Medicina
 * Precio base: $500.00
 * Impuesto: Exento
 * Impuesto calculado: $0.00
 * Precio final: $500.00
 *
 * Producto: iPhone Importado
 * Precio base: $20,000.00
 * Impuesto: Importación (20% + IVA)
 * Arancel: $4,000.00
 * IVA sobre total: $3,840.00
 * Impuesto total: $7,840.00
 * Precio final: $27,840.00
 *
 * === RESUMEN FISCAL ===
 * Total productos: 5
 * Base imponible: $50,000.00
 * Total impuestos: $12,640.00
 *
 * Por tipo:
 * - IVA: $4,800.00
 * - Importación: $7,840.00
 * - Exento: $0.00
 */

public class Ejercicio32_ImpuestoStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ImpuestoStrategy

// TODO: Crear IVAStrategy, ISRStrategy, IEPSStrategy, ExentoStrategy, ImportacionStrategy

// TODO: Crear clase Producto

// TODO: Crear clase CalculadoraFiscal
