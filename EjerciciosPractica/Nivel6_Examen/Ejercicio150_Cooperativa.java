package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 150: COOPERATIVA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Socios, aportes, préstamos y dividendos en cooperativa.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Socio con:
 *     - id, nombre, antiguedadAnios, aporteAcumulado
 *     - accept(SocioVisitor v)
 *     - Método abstracto double getCuotaMensual()
 *     - Método abstracto String getTipoSocio()
 *
 * 1.2 Subclases:
 *     SocioActivo: getCuotaMensual() fija
 *     SocioHonorario: getCuotaMensual() 0
 *     SocioJuvenil: getCuotaMensual() 50% descuento
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 SocioFactory: "tipo|id|nombre|antiguedad|aporte|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (DIVIDENDO)
 * ========================================
 *
 * 3.1 Interface DividendoStrategy: double calcular(Socio s, double utilidadTotal)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorAporteTotal
 * 4.2 VisitorConteoPorTipo
 * 4.3 VisitorSocioMayorAporte
 * 4.4 VisitorIngresosCuotas
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaCooperativa: cargar socios, setDividendo, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === COOPERATIVA ===
 * Socios: 80
 * Aporte total: $125,000,000
 * Ingresos cuotas: $4,800,000
 */

public class Ejercicio150_Cooperativa {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Socio + subclases, Factory, DividendoStrategy, Visitor, SistemaCooperativa
