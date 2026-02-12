package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 223: RELOJ (HORAS, MINUTOS, SEGUNDOS)
 * ============================================
 *
 * OBJETIVO: Clase Reloj con validación y formato 24h.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Reloj con atributos PRIVADOS:
 *    - horas (0-23), minutos (0-59), segundos (0-59)
 *
 * 2. Implementar:
 *    - Constructor(int h, int m, int s): validar rangos
 *    - getHoras(), getMinutos(), getSegundos()
 *    - avanzarSegundo(): incrementar con acarreo (23:59:59 -> 00:00:00)
 *    - retrocederSegundo(): decrementar con acarreo
 *    - segundosDesdeMedianoche(): h*3600 + m*60 + s
 *    - diferenciaSegundos(Reloj otro): this - otro (puede ser negativo)
 *    - toString(): "HH:MM:SS" (dos dígitos)
 *    - equals(Reloj otro): misma hora
 *
 * 3. En el main:
 *    - Reloj 23:59:59, avanzar 1 seg -> 00:00:00
 *    - Mostrar segundos desde medianoche
 *
 * SALIDA ESPERADA:
 * 23:59:59 -> avanzar -> 00:00:00
 * Segundos desde medianoche: 86399
 */

public class Ejercicio223_Reloj {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Reloj
