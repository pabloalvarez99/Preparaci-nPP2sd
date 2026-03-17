package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 122: VEHÍCULO FACTORY (EXTENDIDO)
 * ============================================
 *
 * OBJETIVO: Factory que crea vehículos desde línea con más tipos.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Vehiculo con:
 *    - patente, marca, modelo, año
 *    - Método abstracto double getConsumoPorKm()
 *    - Método abstracto String getTipoVehiculo()
 *
 * 2. Crear subclases:
 *    - Auto: puertas, consumo 0.08
 *    - SUV: traccion4x4, consumo 0.12
 *    - Camion: capacidadCarga, consumo 0.25
 *    - Moto: cilindrada, consumo 0.04
 *    - BicicletaElectrica: autonomiaKm, consumo 0 (electricidad)
 *
 * 3. Crear VehiculoFactory:
 *    public static Vehiculo crearDesdeLinea(String linea)
 *    Formato: "tipo|patente|marca|modelo|año|extras..."
 *    tipo: AUTO, SUV, CAMION, MOTO, BICI
 *
 * 4. Crear clase Flota con:
 *    - ArrayList<Vehiculo> vehiculos
 *    - cargarDesdeLineas(String[] lineas)
 *    - getConsumoTotalEstimado(double km): suma getConsumoPorKm() * km
 *    - getPorTipo(String tipo): ArrayList
 *    - getVehiculoMasEficiente(): menor getConsumoPorKm()
 *
 * 5. En el main:
 *    - Cargar 6-8 vehículos desde líneas
 *    - Consumo total para 100 km
 *
 * SALIDA ESPERADA:
 * === FLOTA ===
 * Vehículos: 8
 * Consumo estimado 100 km: 6.5 litros (equivalente)
 * Más eficiente: Moto Honda (0.04 L/km)
 */

public class Ejercicio122_VehiculoFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Vehiculo y subclases

// TODO: Crear VehiculoFactory y Flota
