package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 159: EMISIÓN FACTORY (CONTABILIDAD)
 * ============================================
 *
 * OBJETIVO: Factory que crea asientos/emisiones contables desde línea.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta EmisionContable con:
 *    - numero, fecha, concepto, monto
 *    - Método abstracto String getTipoEmision()
 *    - Método abstracto String getCuentaAfectada()
 *
 * 2. Crear subclases:
 *    - Ingreso: cuenta "Ingresos", getTipoEmision() "Ingreso"
 *    - Gasto: cuenta "Gastos"
 *    - Transferencia: cuentaOrigen, cuentaDestino
 *    - Ajuste: motivo, getTipoEmision() "Ajuste"
 *
 * 3. Crear EmisionFactory:
 *    public static EmisionContable crearDesdeLinea(String linea)
 *    Formato: "tipo|numero|fecha|concepto|monto|extras"
 *
 * 4. Crear clase LibroDiario con:
 *    - ArrayList<EmisionContable> emisiones
 *    - cargarDesdeLineas(String[])
 *    - getTotalIngresos(): suma montos de Ingreso
 *    - getTotalGastos(): suma montos de Gasto
 *    - getPorTipo(String tipo): ArrayList
 *
 * 5. En el main:
 *    - Cargar 5-6 emisiones
 *
 * SALIDA ESPERADA:
 * === LIBRO DIARIO ===
 * Emisiones: 6
 * Total ingresos: $500,000
 * Total gastos: $320,000
 */

public class Ejercicio159_EmisionFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta EmisionContable y subclases

// TODO: Crear EmisionFactory y LibroDiario
