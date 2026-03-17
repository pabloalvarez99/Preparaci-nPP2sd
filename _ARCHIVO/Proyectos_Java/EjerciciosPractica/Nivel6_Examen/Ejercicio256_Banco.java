package Nivel6_Examen;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 256: BANCO (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Cuentas, movimientos, tipos de cuenta y comisiones.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Cuenta con:
 *     - id, titular, saldo, activa
 *     - accept(CuentaVisitor v)
 *     - Método abstracto double getComisionRetiro()
 *     - Método abstracto String getTipoCuenta()
 *
 * 1.2 Subclases: CajaAhorro, CuentaCorriente, CuentaInversion
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 CuentaFactory: "tipo|id|titular|saldo|activa|extra"
 *
 * ========================================
 * PARTE 3: STRATEGY (Interés)
 * ========================================
 *
 * 3.1 Interface InteresStrategy: double calcular(Cuenta c)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorSaldoTotal
 * 4.2 VisitorCuentasActivas
 * 4.3 VisitorConteoPorTipo
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaBanco: cargar cuentas, setInteres, ejecutar visitors.
 *
 * SALIDA ESPERADA:
 * === BANCO ===
 * Cuentas: 1000
 * Saldo total: $X
 * Activas: 950
 */

public class Ejercicio256_Banco {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Cuenta + subclases, Factory, InteresStrategy, Visitor, SistemaBanco
