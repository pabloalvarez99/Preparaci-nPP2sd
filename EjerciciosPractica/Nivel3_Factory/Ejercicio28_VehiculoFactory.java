package Nivel3_Factory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 28: VEHÍCULO FACTORY DESDE CSV
 * ============================================
 *
 * OBJETIVO: Factory más complejo con múltiples atributos desde CSV.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Vehiculo con:
 *    - Atributos: vin, marca, modelo, anio, precio
 *    - Método abstracto getTipo(): String
 *    - Método abstracto calcularSeguro(): double
 *    - Método abstracto getCapacidadPasajeros(): int
 *    - toString()
 *
 * 2. Crear subclases:
 *
 *    Sedan:
 *    - Atributo adicional: numPuertas
 *    - getTipo(): "Sedan"
 *    - calcularSeguro(): precio * 0.03
 *    - getCapacidadPasajeros(): 5
 *
 *    SUV:
 *    - Atributos: traccion4x4 (boolean), capacidadCarga
 *    - getTipo(): "SUV"
 *    - calcularSeguro(): precio * 0.04 (más si es 4x4)
 *    - getCapacidadPasajeros(): 7
 *
 *    Pickup:
 *    - Atributos: capacidadCaja (toneladas), esDobleCapita
 *    - getTipo(): "Pickup"
 *    - calcularSeguro(): precio * 0.035
 *    - getCapacidadPasajeros(): 2 o 5 según doble cabina
 *
 *    Deportivo:
 *    - Atributos: velocidadMaxima, caballosFuerza
 *    - getTipo(): "Deportivo"
 *    - calcularSeguro(): precio * 0.06 (alto riesgo)
 *    - getCapacidadPasajeros(): 2
 *
 *    Electrico:
 *    - Atributos: autonomiaKm, tiempoCargaHoras
 *    - getTipo(): "Eléctrico"
 *    - calcularSeguro(): precio * 0.025 (descuento eco)
 *    - getCapacidadPasajeros(): 5
 *
 * 3. Crear archivo vehiculos.csv:
 *    vin,marca,modelo,anio,precio,tipo,extra1,extra2
 *
 *    VIN001,Toyota,Corolla,2023,25000,sedan,4
 *    VIN002,Ford,Explorer,2022,45000,suv,true,500
 *    VIN003,Chevrolet,Silverado,2023,38000,pickup,1.5,true
 *    VIN004,Porsche,911,2023,120000,deportivo,320,450
 *    VIN005,Tesla,Model3,2024,55000,electrico,500,8
 *
 * 4. Crear clase VehiculoFactory con:
 *    - crearVehiculo(String[] datos): Vehiculo
 *    - cargarFlota(String rutaCSV): ArrayList<Vehiculo>
 *
 * 5. Crear clase Concesionario con:
 *    - ArrayList<Vehiculo> inventario
 *    - cargarInventario(String rutaCSV)
 *    - getVehiculosPorTipo(String tipo): ArrayList
 *    - getVehiculosPorRangoPrecio(double min, double max): ArrayList
 *    - getCostoTotalSeguros(): double
 *    - getVehiculoMasCaro(): Vehiculo
 *    - getCapacidadTotalPasajeros(): int
 *    - generarReporte()
 *
 * 6. En el main:
 *    - Cargar inventario desde CSV
 *    - Mostrar todos los vehículos
 *    - Generar reporte completo
 *
 * SALIDA ESPERADA:
 * === CARGANDO INVENTARIO ===
 * Archivo: vehiculos.csv
 *
 * [1] VIN001 - Toyota Corolla 2023 (Sedan) - $25,000
 * [2] VIN002 - Ford Explorer 2022 (SUV 4x4) - $45,000
 * ...
 *
 * Total vehículos cargados: 10
 *
 * === REPORTE DE INVENTARIO ===
 *
 * Por tipo:
 * - Sedan: 3 vehículos ($75,000 total)
 * - SUV: 2 vehículos ($90,000 total)
 * - Pickup: 2 vehículos ($76,000 total)
 * - Deportivo: 1 vehículo ($120,000)
 * - Eléctrico: 2 vehículos ($110,000 total)
 *
 * Valor total inventario: $471,000
 * Costo anual seguros: $15,850
 * Capacidad total pasajeros: 47
 *
 * Vehículo más caro: Porsche 911 ($120,000)
 * Vehículo más barato: Toyota Corolla ($25,000)
 */

public class Ejercicio28_VehiculoFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Vehiculo

// TODO: Crear Sedan, SUV, Pickup, Deportivo, Electrico

// TODO: Crear VehiculoFactory

// TODO: Crear clase Concesionario
