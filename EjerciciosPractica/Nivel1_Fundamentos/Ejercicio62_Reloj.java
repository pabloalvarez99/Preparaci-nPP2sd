package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 62: RELOJ DIGITAL
 * ============================================
 *
 * OBJETIVO: Practicar encapsulación de estado y métodos que modifican datos.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Reloj con atributos PRIVADOS:
 *    - horas (int) 0-23
 *    - minutos (int) 0-59
 *    - segundos (int) 0-59
 *    - formato24h (boolean)
 *
 * 2. Implementar:
 *    - Constructor vacío: 00:00:00, formato 24h
 *    - Constructor(horas, minutos, segundos): validar rangos
 *    - getHoraFormateada(): "HH:MM:SS" o "hh:MM:SS AM/PM" según formato
 *    - avanzarUnSegundo(): incrementa segundos (y minutos/horas si aplica)
 *    - retrocederUnSegundo(): decrementa (y ajusta minutos/horas)
 *    - setFormato24h(boolean): cambia formato
 *    - esMedianoche(): true si 00:00:00
 *    - esMediodia(): true si 12:00:00 (en 24h sería 12:00:00)
 *    - toString(): hora formateada
 *
 * 3. En el main:
 *    - Crear reloj en 23:59:58
 *    - Avanzar 5 segundos y mostrar hora
 *    - Crear reloj 12:00:00, mostrar en 12h y en 24h
 *    - Probar retroceder desde 00:00:01
 *
 * SALIDA ESPERADA:
 * Inicial: 23:59:58
 * +5 segundos: 00:00:03
 *
 * Mediodía 24h: 12:00:00
 * Mediodía 12h: 12:00:00 PM
 *
 * 00:00:01 - 1 seg = 00:00:00 (medianoche)
 */

public class Ejercicio62_Reloj {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Reloj
