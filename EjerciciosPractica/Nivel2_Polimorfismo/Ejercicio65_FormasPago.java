package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 65: FORMAS DE PAGO (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Colección polimórfica con comportamientos distintos por tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface FormaPago con:
 *    - double calcularCosto(double montoBase)
 *    - String getNombre()
 *    - String getDescripcion()
 *
 * 2. Crear implementaciones:
 *
 *    Efectivo:
 *    - Sin recargo (costo = montoBase)
 *    - getNombre(): "Efectivo"
 *
 *    TarjetaDebito:
 *    - Recargo 1.5%
 *    - getNombre(): "Débito"
 *
 *    TarjetaCredito:
 *    - Recargo 3% + atributo cuotas (1-24)
 *    - Si cuotas > 1: recargo adicional 2% por cada cuota después de la primera
 *    - getNombre(): "Crédito"
 *
 *    Transferencia:
 *    - Recargo fijo $10
 *    - getNombre(): "Transferencia"
 *
 *    BilleteraDigital:
 *    - Recargo 0.5%, descripción con nombre de app (MercadoPago, etc.)
 *
 * 3. Crear clase Carrito con:
 *    - ArrayList<FormaPago> formasDisponibles
 *    - agregarFormaPago(FormaPago f)
 *    - simularCompra(double monto): para cada forma muestra nombre y costo final
 *    - getFormaMasEconomica(double monto): retorna la que da menor costo
 *
 * 4. En el main:
 *    - Crear carrito con todas las formas de pago
 *    - Simular compra de $1000
 *    - Mostrar forma más económica
 *
 * SALIDA ESPERADA:
 * === SIMULACIÓN COMPRA $1000 ===
 * Efectivo: $1000.00
 * Débito: $1015.00
 * Crédito (3 cuotas): $1039.00
 * Transferencia: $1010.00
 * BilleteraDigital (MercadoPago): $1005.00
 *
 * Forma más económica: Efectivo ($1000.00)
 */

public class Ejercicio65_FormasPago {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface FormaPago e implementaciones

// TODO: Crear clase Carrito
