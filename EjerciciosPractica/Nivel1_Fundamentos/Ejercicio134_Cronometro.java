package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 134: CRONÓMETRO
 * ============================================
 *
 * OBJETIVO: Simular cronómetro con inicio, pausa y tiempo transcurrido.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Cronometro con atributos PRIVADOS:
 *    - tiempoInicio (long) - System.currentTimeMillis() al iniciar
 *    - tiempoPausadoAcumulado (long) - tiempo que estuvo pausado
 *    - pausado (boolean)
 *    - tiempoPausaInicio (long) - cuando se pausó
 *
 * 2. Implementar:
 *    - iniciar(): guarda tiempoInicio, resetea acumulado
 *    - pausar(): si no está pausado, pausado=true, guarda tiempoPausaInicio
 *    - reanudar(): si está pausado, suma (now - tiempoPausaInicio) a tiempoPausadoAcumulado
 *    - getTiempoTranscurridoMs(): (now - tiempoInicio) - tiempoPausadoAcumulado (si no pausado)
 *    - getTiempoTranscurridoSegundos(): getTiempoTranscurridoMs() / 1000.0
 *    - getTiempoFormateado(): "MM:SS.mmm"
 *    - reiniciar(): mismo que iniciar()
 *
 * 3. En el main:
 *    - Crear cronómetro, iniciar, esperar 2 seg (Thread.sleep), pausar 1 seg, reanudar
 *    - Mostrar tiempo formateado
 *
 * SALIDA ESPERADA:
 * Tiempo transcurrido: 00:02.150
 * Después de pausar 1s y reanudar: 00:02.xxx (sin contar la pausa)
 */

public class Ejercicio134_Cronometro {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Cronometro
