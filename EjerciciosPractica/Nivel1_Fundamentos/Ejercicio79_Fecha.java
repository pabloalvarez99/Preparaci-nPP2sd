package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 79: CLASE FECHA (SIMPLE)
 * ============================================
 *
 * OBJETIVO: Encapsulación y validación de fechas (día, mes, año).
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Fecha con atributos PRIVADOS:
 *    - dia (int), mes (int), anio (int)
 *
 * 2. Implementar:
 *    - Constructor(dia, mes, anio): validar rangos (mes 1-12, día según mes)
 *    - Getters (sin setters que invaliden; opcional setter que valide)
 *    - esValida(): retorna true si la fecha es coherente
 *    - esBisiesto(): true si año bisiesto (divisible por 4, excepto 100, salvo 400)
 *    - getDiasEnMes(): retorna 28/29/30/31 según mes y año
 *    - esAnteriorA(Fecha otra): true si this es antes que otra
 *    - esPosteriorA(Fecha otra): true si this es después
 *    - diasEntre(Fecha otra): diferencia en días (valor absoluto, simplificado)
 *    - toString(): "dd/mm/aaaa"
 *    - toStringCorto(): "d/m/aa" (sin ceros a la izquierda)
 *
 * 3. En el main:
 *    - Crear fechas: 15/03/2024, 29/02/2024, 31/12/2023
 *    - Mostrar si son válidas y si 2024 es bisiesto
 *    - Comparar dos fechas (anterior/posterior)
 *    - Mostrar días del mes para febrero 2024
 *
 * SALIDA ESPERADA:
 * 15/03/2024 - Válida
 * 29/02/2024 - Válida (año bisiesto)
 * Febrero 2024 tiene 29 días
 * 15/03/2024 es anterior a 31/12/2024: true
 */

public class Ejercicio79_Fecha {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Fecha
