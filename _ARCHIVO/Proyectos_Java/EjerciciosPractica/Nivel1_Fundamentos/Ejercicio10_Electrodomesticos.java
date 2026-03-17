package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 10: ELECTRODOMÉSTICOS
 * ============================================
 *
 * OBJETIVO: Practicar herencia con atributos específicos por subclase
 *           y cálculos personalizados.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Electrodomestico con:
 *    - Atributos protegidos: marca, modelo, precio, consumoWatts
 *    - Constructor con parámetros
 *    - Getters
 *    - Método abstracto calcularConsumoMensual(int horasUso): double (kWh)
 *    - Método calcularCostoMensual(int horasUso, double preciokWh): double
 *    - toString()
 *
 * 2. Crear clase Lavadora extends Electrodomestico:
 *    - Atributos: capacidadKg (double), revolucionesPorMinuto (int)
 *    - calcularConsumoMensual: (consumoWatts * horasUso) / 1000
 *    - Método lavar(String tipoCarga): imprime lavando [tipoCarga]
 *
 * 3. Crear clase Televisor extends Electrodomestico:
 *    - Atributos: pulgadas (int), resolucion (String: "HD", "FHD", "4K")
 *    - calcularConsumoMensual: igual fórmula pero multiplicar x1.2 si es 4K
 *    - Método encender(), apagar()
 *
 * 4. Crear clase Refrigerador extends Electrodomestico:
 *    - Atributos: litros (int), tieneCongelador (boolean)
 *    - calcularConsumoMensual: consumoWatts * 24 * 30 / 1000 (siempre encendido)
 *      * Si tiene congelador, multiplicar x 1.3
 *    - Nota: horasUso se ignora porque siempre está encendido
 *
 * 5. Crear clase AireAcondicionado extends Electrodomestico:
 *    - Atributos: btu (int), tipoInverter (boolean)
 *    - calcularConsumoMensual: (consumoWatts * horasUso) / 1000
 *      * Si es inverter, consumo es 30% menor
 *    - Método enfriar(int temperatura): "Enfriando a [temp]°C"
 *
 * 6. En el main:
 *    - Crear cada electrodoméstico con datos realistas
 *    - Calcular consumo mensual con uso típico:
 *      * Lavadora: 20 horas/mes
 *      * TV: 150 horas/mes
 *      * Refrigerador: siempre encendido
 *      * Aire: 120 horas/mes
 *    - Usar precio kWh = $0.15
 *    - Mostrar consumo y costo de cada uno
 *    - Calcular costo total mensual
 *
 * SALIDA ESPERADA:
 * === LAVADORA ===
 * Samsung WF45 - $800.0
 * Capacidad: 15.0 kg | RPM: 1200
 * Consumo mensual: 10.0 kWh
 * Costo mensual: $1.50
 *
 * === TELEVISOR ===
 * LG OLED55 - $1500.0
 * 55" | Resolución: 4K
 * Consumo mensual: 27.0 kWh
 * Costo mensual: $4.05
 *
 * === REFRIGERADOR ===
 * Whirlpool WRT519 - $1200.0
 * Capacidad: 500 litros | Congelador: Sí
 * Consumo mensual: 140.4 kWh
 * Costo mensual: $21.06
 *
 * === AIRE ACONDICIONADO ===
 * Carrier Inverter - $1000.0
 * 12000 BTU | Inverter: Sí
 * Consumo mensual: 126.0 kWh
 * Costo mensual: $18.90
 *
 * COSTO TOTAL MENSUAL: $45.51
 */

public class Ejercicio10_Electrodomesticos {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Electrodomestico

// TODO: Crear clase Lavadora extends Electrodomestico

// TODO: Crear clase Televisor extends Electrodomestico

// TODO: Crear clase Refrigerador extends Electrodomestico

// TODO: Crear clase AireAcondicionado extends Electrodomestico
