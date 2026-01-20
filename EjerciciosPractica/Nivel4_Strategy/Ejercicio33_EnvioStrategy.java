package Nivel4_Strategy;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 33: STRATEGY DE ENVÍO
 * ============================================
 *
 * OBJETIVO: Strategy con cálculos basados en múltiples factores.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Paquete con:
 *    - Atributos: peso (kg), largo, ancho, alto (cm), valorDeclarado
 *    - getVolumen(): largo * ancho * alto
 *    - getPesoVolumetrico(): volumen / 5000
 *    - getPesoFacturable(): máximo entre peso real y volumétrico
 *
 * 2. Crear interface EnvioStrategy con:
 *    - double calcularCosto(Paquete p, String destino)
 *    - int getTiempoEntrega() // días
 *    - String getNombre()
 *    - boolean incluyeSeguro()
 *    - boolean incluyeRastreo()
 *
 * 3. Crear implementaciones:
 *
 *    EnvioEstandar:
 *    - Costo: pesoFacturable * 15 + distancia * 0.5
 *    - Tiempo: 5-7 días
 *    - Sin seguro, sin rastreo
 *
 *    EnvioExpress:
 *    - Costo: pesoFacturable * 25 + distancia * 1.0
 *    - Tiempo: 2-3 días
 *    - Con rastreo, sin seguro
 *
 *    EnvioPremium:
 *    - Costo: pesoFacturable * 40 + distancia * 1.5
 *    - Tiempo: 1 día
 *    - Con seguro, con rastreo
 *    - Incluye seguro del 2% del valor declarado
 *
 *    EnvioEconomico:
 *    - Costo: pesoFacturable * 8 + tarifa fija 50
 *    - Tiempo: 10-15 días
 *    - Sin extras
 *
 *    EnvioInternacional:
 *    - Costo: pesoFacturable * 50 + arancel 20%
 *    - Tiempo: 15-30 días según destino
 *    - Con rastreo
 *
 * 4. Crear clase Envio con:
 *    - Atributos: Paquete, origen, destino, EnvioStrategy estrategia
 *    - getCostoTotal()
 *    - getResumen()
 *
 * 5. Crear clase Paqueteria con:
 *    - ArrayList<Envio> enviosPendientes
 *    - crearEnvio(Paquete p, String origen, String destino)
 *    - seleccionarMetodo(EnvioStrategy e)
 *    - cotizarTodosMetodos(): muestra precio de cada opción
 *    - confirmarEnvio()
 *
 * 6. En el main:
 *    - Crear paquete con dimensiones y peso
 *    - Cotizar con todas las estrategias
 *    - Seleccionar una y confirmar
 *
 * SALIDA ESPERADA:
 * === COTIZACIÓN DE ENVÍO ===
 *
 * Paquete:
 * - Peso real: 5.0 kg
 * - Dimensiones: 40x30x20 cm
 * - Peso volumétrico: 4.8 kg
 * - Peso facturable: 5.0 kg
 * - Valor declarado: $5,000.00
 *
 * Origen: Ciudad de México
 * Destino: Guadalajara (500 km)
 *
 * === OPCIONES DE ENVÍO ===
 *
 * 1. Económico
 *    Costo: $90.00
 *    Tiempo: 10-15 días
 *    Rastreo: No | Seguro: No
 *
 * 2. Estándar
 *    Costo: $325.00
 *    Tiempo: 5-7 días
 *    Rastreo: No | Seguro: No
 *
 * 3. Express
 *    Costo: $625.00
 *    Tiempo: 2-3 días
 *    Rastreo: Sí | Seguro: No
 *
 * 4. Premium
 *    Costo: $1,050.00 (incluye seguro $100)
 *    Tiempo: 1 día
 *    Rastreo: Sí | Seguro: Sí
 *
 * Selección: Express
 * Envío confirmado. Guía: PKT-2024-00123
 */

public class Ejercicio33_EnvioStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Paquete

// TODO: Crear interface EnvioStrategy

// TODO: Crear EnvioEstandar, EnvioExpress, EnvioPremium, EnvioEconomico, EnvioInternacional

// TODO: Crear clase Envio

// TODO: Crear clase Paqueteria
