package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 99: CIRCUITO ELÉCTRICO (RESISTENCIAS)
 * ============================================
 *
 * OBJETIVO: Clase que modela resistencia y cálculos básicos.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Resistencia con atributos PRIVADOS:
 *    - valorOhms (double)
 *    - toleranciaPorcentaje (double) - ej. 5.0 para 5%
 *
 * 2. Implementar:
 *    - Constructor(valorOhms, toleranciaPorcentaje): valor > 0, tolerancia 0-100
 *    - Getters
 *    - resistenciaEnSerie(Resistencia otra): R1 + R2 (nueva Resistencia, tolerancia promedio)
 *    - resistenciaEnParalelo(Resistencia otra): (R1*R2)/(R1+R2)
 *    - getValorMinimo(): valor * (1 - tolerancia/100)
 *    - getValorMaximo(): valor * (1 + tolerancia/100)
 *    - getCodigoColores(): String simulado (ej. "Marrón-Negro-Rojo-Dorado") según valor
 *      Simplificado: devolver "R=" + valorOhms + " ±" + tolerancia + "%"
 *    - toString()
 *
 * 3. En el main:
 *    - Crear R1=100Ω ±5%, R2=200Ω ±5%
 *    - Serie: 100+200 = 300Ω
 *    - Paralelo: (100*200)/(100+200) ≈ 66.67Ω
 *    - Mostrar valor mínimo y máximo de R1
 *
 * SALIDA ESPERADA:
 * R1: 100.0 Ω ±5.0% (min: 95.0, max: 105.0)
 * R2: 200.0 Ω ±5.0%
 * Serie: 300.0 Ω
 * Paralelo: 66.67 Ω
 */

public class Ejercicio99_Circuito {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Resistencia
