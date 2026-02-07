package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 125: STRATEGY DE CONVERSIÓN TEMPERATURA
 * ============================================
 *
 * OBJETIVO: Strategy para convertir entre escalas de temperatura.
 *
 * INSTRUCCIONES:
 * 1. Crear interface TemperaturaStrategy con:
 *    - double convertir(double valor)
 *    - String getEscalaOrigen()
 *    - String getEscalaDestino()
 *    - String getSimboloDestino()
 *
 * 2. Crear implementaciones (valor siempre en Celsius internamente):
 *
 *    CelsiusAKelvin:
 *    - convertir: valor + 273.15
 *    - getEscalaOrigen(): "Celsius", getEscalaDestino(): "Kelvin"
 *
 *    CelsiusAFahrenheit:
 *    - convertir: valor * 9/5 + 32
 *
 *    FahrenheitACelsius:
 *    - recibir valor en F, convertir a C: (valor - 32) * 5/9
 *
 *    KelvinACelsius:
 *    - convertir: valor - 273.15
 *
 * 3. Crear clase Termometro (Contexto):
 *    - TemperaturaStrategy estrategia (origen puede ser fijo "Celsius")
 *    - setEstrategia(TemperaturaStrategy s)
 *    - double convertir(double valorEnOrigen)
 *    - getInfo(): "Convierte de X a Y"
 *
 * 4. En el main:
 *    - 25°C a Kelvin = 298.15
 *    - 25°C a Fahrenheit = 77
 *    - 98.6°F a Celsius ≈ 37
 *
 * SALIDA ESPERADA:
 * 25.0 °C = 298.15 K
 * 25.0 °C = 77.0 °F
 * 98.6 °F = 37.0 °C
 */

public class Ejercicio125_TemperaturaStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface TemperaturaStrategy e implementaciones

// TODO: Crear clase Termometro (Contexto)
