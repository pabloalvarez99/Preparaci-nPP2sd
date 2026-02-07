package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 152: TARIFA (ESTACIONAMIENTO)
 * ============================================
 *
 * OBJETIVO: Calcular costo por tiempo con tarifas por tramos.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Tarifa con atributos PRIVADOS:
 *    - precioPrimeraHora (double)
 *    - precioHoraSiguiente (double)
 *    - precioDiaCompleto (double) - tope máximo por 24h
 *    - fraccionMinutos (int) - cobrar por bloques de N minutos
 *
 * 2. Implementar:
 *    - Constructor con los 4 parámetros
 *    - Getters
 *    - calcularCosto(int minutosEstadia): double
 *      * Primera hora: precioPrimeraHora
 *      * Siguientes horas: redondear hacia arriba por fraccionMinutos, multiplicar por precioHoraSiguiente
 *      * Si supera 24h: considerar tope diaCompleto por cada 24h + resto
 *    - calcularCosto(int horas, int minutos): sobrecarga
 *    - getDescripcion(): String con precios
 *
 * 3. En el main:
 *    - Tarifa: primera hora 1000, siguiente 500, día 5000, fracción 15 min
 *    - Calcular 45 min, 2h 30min, 25 horas
 *
 * SALIDA ESPERADA:
 * 45 min: $1,000
 * 2h 30min: $1,000 + 2*500 = $2,000
 * 25 horas: $5,000 + $1,000 = $6,000
 */

public class Ejercicio152_Tarifa {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Tarifa
