package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 173: IMPUESTOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes conceptos impositivos con base y tasa.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Impuesto con:
 *    - nombre, baseImponible, tasaPorcentaje
 *    - Método abstracto double getMontoImpuesto()
 *    - Método abstracto String getTipoImpuesto()
 *
 * 2. Crear subclases:
 *    - IVA: getMontoImpuesto() = base * tasa/100
 *    - IRPF: tramos (simplificado), getMontoImpuesto() según base
 *    - ImpuestoEspecifico: getMontoImpuesto() = base * tasa
 *    - Timbre: montoFijo + porcentaje, getMontoImpuesto()
 *
 * 3. Crear clase Declaracion con:
 *    - ArrayList<Impuesto> impuestos
 *    - agregar(Impuesto i)
 *    - getTotalImpuestos(): suma getMontoImpuesto()
 *    - getPorTipo(String tipo): ArrayList
 *    - getMayorImpuesto(): el de mayor getMontoImpuesto()
 *
 * 4. En el main:
 *    - Declaración con IVA, IRPF, timbre
 *
 * SALIDA ESPERADA:
 * === DECLARACIÓN ===
 * Total impuestos: $1,250,000
 * Por tipo: IVA 1 | IRPF 1 | Timbre 1
 * Mayor: IRPF $800,000
 */

public class Ejercicio173_Impuesto {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Impuesto y subclases

// TODO: Crear clase Declaracion
