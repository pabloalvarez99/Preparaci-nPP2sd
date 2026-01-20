package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 60: SISTEMA BANCARIO (FINAL)
 * ============================================
 *
 * Tiempo estimado: 120 minutos
 * Patrones: Factory + Strategy + Visitor + Singleton
 * Ejercicio integrador más completo.
 *
 * CONTEXTO:
 * Banco con cuentas, clientes, transacciones y reportes.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * Cliente:
 * - id, nombre, rfc, direccion, telefono
 * - tipoCliente ("personal", "empresarial", "premium")
 * - ArrayList<Cuenta> cuentas
 *
 * Cuenta (abstracta):
 * - numeroCuenta, cliente, saldo, fechaApertura
 * - ArrayList<Transaccion> movimientos
 * - InteresStrategy estrategiaInteres
 * - getTipoCuenta(): abstracto
 * - getLimiteDiario(): abstracto
 *
 * Subclases:
 *
 * CuentaAhorro:
 * - tasaInteresAnual, retirosMes
 * - Límite retiros: 6/mes
 * - Genera intereses
 *
 * CuentaCorriente:
 * - sobregiroPermitido, comisionMensual
 * - Sin límite operaciones
 * - Cobra comisiones
 *
 * CuentaInversion:
 * - plazoMeses, tasaFija, penalizacionRetiro
 * - Mayor rendimiento, menor liquidez
 *
 * CuentaNomina:
 * - empresa, limiteSobregiro (2 quincenas)
 * - Sin comisiones
 *
 * Transaccion:
 * - id, fecha, tipo, monto, descripcion
 * - cuentaOrigen, cuentaDestino (si aplica)
 * - estado
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * CuentaFactory: crea cuentas según tipo
 * TransaccionFactory: crea transacciones
 *
 * Cargar desde:
 * - clientes.csv
 * - cuentas.csv
 * - transacciones.csv
 *
 * ========================================
 * PARTE 3: STRATEGY (INTERÉS)
 * ========================================
 *
 * Interface InteresStrategy:
 * - calcularInteres(double saldo, int dias): double
 * - getTasaAnual(): double
 * - getDescripcion(): String
 *
 * Implementaciones (SINGLETON):
 *
 * InteresSimple:
 * - interes = saldo * tasa * dias/365
 *
 * InteresCompuesto:
 * - interes = saldo * (1 + tasa/12)^meses - saldo
 *
 * InteresPlazoFijo:
 * - Mayor tasa pero penalización por retiro
 *
 * InteresEscalonado:
 * - Tasa aumenta según saldo
 * - <10k: 2%, <50k: 4%, <100k: 6%, >100k: 8%
 *
 * ========================================
 * PARTE 4: STRATEGY (COMISIONES)
 * ========================================
 *
 * Interface ComisionStrategy:
 * - calcularComision(Transaccion t): double
 * - aplicaA(String tipoTransaccion): boolean
 *
 * - ComisionTransferencia: 1% (max $100)
 * - ComisionRetiroATM: $15 red propia, $35 otra
 * - ComisionChequera: $5 por cheque
 * - SinComision: para premium
 *
 * ========================================
 * PARTE 5: VISITOR
 * ========================================
 *
 * VisitorBalance:
 * - Saldo total del banco
 * - Por tipo de cuenta
 * - Por sucursal
 *
 * VisitorInteresesGenerados:
 * - Total intereses pagados
 * - Por tipo cuenta
 * - Proyección anual
 *
 * VisitorComisionesRecaudadas:
 * - Total comisiones
 * - Por tipo transacción
 * - Ingresos vs egresos
 *
 * VisitorMovimientosSospechosos:
 * - Transacciones grandes (>$100k)
 * - Muchas transacciones mismo día
 * - Patrones inusuales
 *
 * VisitorRentabilidadCliente:
 * - Clientes más rentables
 * - Clientes que cuestan (comisiones < costos)
 * - Sugerencias de upgrade/downgrade
 *
 * ========================================
 * PARTE 6: SISTEMA
 * ========================================
 *
 * Banco (SINGLETON):
 * - Gestión de clientes y cuentas
 * - Procesamiento de transacciones
 * - Generación de reportes
 * - Menú completo
 *
 * Operaciones:
 * - Abrir cuenta
 * - Depósito/Retiro
 * - Transferencia
 * - Consulta saldo
 * - Estado de cuenta
 * - Aplicar intereses (fin de mes)
 * - Reportes gerenciales
 */

public class Ejercicio60_Banco {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

        /*
         * ╔══════════════════════════════════════╗
         * ║        BANCO NACIONAL                ║
         * ║     Sistema de Gestión v2.0          ║
         * ╚══════════════════════════════════════╝
         *
         * Clientes: 1,500
         * Cuentas: 3,200
         * - Ahorro: 1,800
         * - Corriente: 900
         * - Inversión: 300
         * - Nómina: 200
         *
         * Balance total: $125,000,000
         * Intereses pagados (mes): $450,000
         * Comisiones cobradas (mes): $180,000
         *
         * ════════════════════════════════════════
         *
         * MENÚ PRINCIPAL
         * 1. Gestión de Clientes
         * 2. Gestión de Cuentas
         * 3. Transacciones
         * 4. Consultas
         * 5. Reportes Gerenciales
         * 6. Cierre de Mes
         * 0. Salir
         *
         * Seleccione opción: _
         */
    }
}
