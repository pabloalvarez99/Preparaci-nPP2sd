package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 22: INTERFACE PAGABLE
 * ============================================
 *
 * OBJETIVO: Implementar comportamiento común de pago con diferentes implementaciones.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Pagable con:
 *    - boolean procesarPago(double monto)
 *    - double getComision() // porcentaje de comisión
 *    - String getTipoPago()
 *    - boolean requiereAutorizacion()
 *    - String getMascara() // últimos 4 dígitos o similar
 *
 * 2. Crear clase TarjetaCredito implementa Pagable:
 *    - Atributos: numero, titular, fechaVencimiento, cvv, limiteCredito, saldoUtilizado
 *    - procesarPago(): verifica límite disponible
 *    - getComision(): 3.5%
 *    - requiereAutorizacion(): true si monto > 1000
 *    - getMascara(): "**** **** **** 1234"
 *
 * 3. Crear clase TarjetaDebito implementa Pagable:
 *    - Atributos: numero, titular, saldoCuenta
 *    - procesarPago(): verifica saldo suficiente
 *    - getComision(): 1.5%
 *    - requiereAutorizacion(): false
 *
 * 4. Crear clase Efectivo implementa Pagable:
 *    - Atributos: montoRecibido
 *    - procesarPago(): verifica monto >= precio
 *    - getComision(): 0%
 *    - getCambio(): montoRecibido - precio
 *    - requiereAutorizacion(): false
 *
 * 5. Crear clase Transferencia implementa Pagable:
 *    - Atributos: cuentaOrigen, cuentaDestino, banco
 *    - procesarPago(): siempre requiere confirmación
 *    - getComision(): 0.5%
 *    - requiereAutorizacion(): true
 *
 * 6. Crear clase PayPal implementa Pagable:
 *    - Atributos: email, saldoCuenta
 *    - procesarPago(): verifica saldo
 *    - getComision(): 4.0%
 *    - requiereAutorizacion(): true si monto > 500
 *
 * 7. Crear clase ProcesadorPagos con:
 *    - ArrayList<Transaccion> historial
 *    - procesar(Pagable metodoPago, double monto): realiza pago
 *    - getTotalComisiones(): suma de comisiones cobradas
 *    - getTransaccionesPorTipo(String tipo): filtra historial
 *    - generarReporte(): imprime resumen
 *
 * 8. En el main:
 *    - Simular 10 pagos con diferentes métodos
 *    - Incluir algunos pagos fallidos
 *    - Generar reporte final
 *
 * SALIDA ESPERADA:
 * === PROCESANDO PAGOS ===
 *
 * Pago #1: $150.00 con Tarjeta Crédito (**** 4532)
 * Comisión: $5.25
 * Estado: APROBADO
 *
 * Pago #2: $2000.00 con Tarjeta Crédito (**** 4532)
 * ⚠️ Requiere autorización...
 * Estado: APROBADO
 *
 * Pago #3: $500.00 con Efectivo
 * Recibido: $600.00
 * Cambio: $100.00
 * Estado: APROBADO
 *
 * Pago #4: $1500.00 con Tarjeta Débito (**** 8876)
 * Estado: RECHAZADO (saldo insuficiente)
 *
 * ...
 *
 * === REPORTE FINAL ===
 * Total transacciones: 10
 * Aprobadas: 8
 * Rechazadas: 2
 *
 * Monto total procesado: $5,750.00
 * Total comisiones: $125.50
 *
 * Por tipo de pago:
 * - Tarjeta Crédito: 3 ($2,500.00)
 * - Tarjeta Débito: 2 ($800.00)
 * - Efectivo: 2 ($950.00)
 * - Transferencia: 2 ($1,200.00)
 * - PayPal: 1 ($300.00)
 */

public class Ejercicio22_InterfacePagable {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Pagable

// TODO: Crear clases TarjetaCredito, TarjetaDebito, Efectivo, Transferencia, PayPal

// TODO: Crear clase Transaccion (para historial)

// TODO: Crear clase ProcesadorPagos
