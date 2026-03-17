package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 46: VISITOR MAYOR CONSUMO (TIPO EXAMEN)
 * ============================================
 *
 * OBJETIVO: Replicar exactamente el estilo de tu examen de vehículos.
 *
 * INSTRUCCIONES:
 * 1. Crear interface VehiculoVisitor con:
 *    - void visit(Auto a)
 *    - void visit(SUV s)
 *    - void visit(Camioneta c)
 *
 * 2. Crear clase abstracta Vehiculo:
 *    - Atributos: vin, marca, modelo, eficiencia (km/litro)
 *    - accept(VehiculoVisitor v)
 *
 * 3. Crear subclases:
 *
 *    Auto:
 *    - Atributo: cilindrada
 *    - Factor consumo: 1.0
 *
 *    SUV:
 *    - Atributo: traccion4x4, capacidadCarga
 *    - Factor consumo: 1.3 (1.5 si es 4x4)
 *
 *    Camioneta:
 *    - Atributo: capacidadCaja, dobleRodado
 *    - Factor consumo: 1.8 (2.0 si doble rodado)
 *
 * 4. Crear clase RegistroConsumo:
 *    - Atributos: distanciaKm, modoUso ("eco", "normal", "sport")
 *    - Factor modo: eco=0.8, normal=1.0, sport=1.3
 *
 * 5. Para cada vehículo:
 *    - ArrayList<RegistroConsumo> registros
 *    - Método calcularConsumoTotal(): suma de (distancia/eficiencia * factores)
 *
 * 6. Crear VisitorMayorConsumo:
 *    - Encuentra el vehículo con MAYOR consumo por TIPO
 *    - Atributos: autoMayorConsumo, suvMayorConsumo, camionetaMayorConsumo
 *    - Cada visit() compara y actualiza si es mayor
 *
 *    Métodos:
 *    - getAutoMayorConsumo(): Auto
 *    - getSUVMayorConsumo(): SUV
 *    - getCamionetaMayorConsumo(): Camioneta
 *    - getMayorConsumoGeneral(): Vehiculo (el mayor de todos)
 *
 * 7. Crear VisitorConsumoPromedio:
 *    - Calcula promedio de consumo por tipo
 *    - getPromedioPorTipo(): HashMap
 *
 * 8. Crear VisitorReporteFlota:
 *    - Genera reporte completo de la flota
 *    - Incluye: consumo por vehículo, totales, promedios
 *
 * 9. En el main:
 *    - Cargar vehículos desde archivo
 *    - Cada vehículo con varios registros de consumo
 *    - Aplicar visitors
 *    - Mostrar vehículo con mayor consumo por tipo
 *
 * SALIDA ESPERADA:
 * === ANÁLISIS DE FLOTA ===
 *
 * Vehículos cargados: 10
 * - Autos: 4
 * - SUVs: 3
 * - Camionetas: 3
 *
 * --- Consumo por Vehículo ---
 * [AUTO] Toyota Corolla: 450 litros
 *   - Registro 1: 500km normal = 33.3L
 *   - Registro 2: 800km eco = 42.6L
 *   ...
 *
 * [SUV] Ford Explorer (4x4): 890 litros
 *   - Registro 1: 400km sport = 65.0L
 *   ...
 *
 * --- MAYOR CONSUMO POR TIPO ---
 *
 * 🚗 Auto con mayor consumo:
 *    Honda Civic - 520 litros
 *
 * 🚙 SUV con mayor consumo:
 *    Ford Explorer - 890 litros
 *
 * 🛻 Camioneta con mayor consumo:
 *    Chevrolet Silverado - 1,250 litros
 *
 * 🏆 MAYOR CONSUMO GENERAL:
 *    Chevrolet Silverado (Camioneta) - 1,250 litros
 *
 * --- PROMEDIOS ---
 * Autos: 380 litros promedio
 * SUVs: 650 litros promedio
 * Camionetas: 980 litros promedio
 */

public class Ejercicio46_VehiculoMayorConsumo {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface VehiculoVisitor

// TODO: Crear clase abstracta Vehiculo y subclases

// TODO: Crear clase RegistroConsumo

// TODO: Crear VisitorMayorConsumo, VisitorConsumoPromedio, VisitorReporteFlota
