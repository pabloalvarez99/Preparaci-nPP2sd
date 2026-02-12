package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 199: VISITOR DE VEHÍCULOS (FLOTA)
 * ============================================
 *
 * OBJETIVO: Visitor para vehículos por tipo y consumo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface VehiculoVisitor con:
 *    - void visit(Auto a)
 *    - void visit(SUV s)
 *    - void visit(Camion c)
 *    - void visit(Moto m)
 *
 * 2. Crear clase abstracta Vehiculo con:
 *    - patente, marca, modelo, consumoPorKm
 *    - accept(VehiculoVisitor v)
 *    - Método abstracto String getTipoVehiculo()
 *
 * 3. Crear subclases: Auto, SUV, Camion, Moto
 *
 * 4. Crear VisitorConsumoTotal: suma consumoPorKm * kmRecorridos (pasados o fijos)
 * 5. Crear VisitorConteoPorTipo
 * 6. Crear VisitorVehiculoMayorConsumo
 * 7. Crear VisitorPatentesPorMarca: agrupa por marca
 *
 * 8. En el main:
 *    - Flota con 2 autos, 1 SUV, 1 camión, 2 motos
 *
 * SALIDA ESPERADA:
 * === FLOTA ===
 * Consumo total (100 km): 8.5 L
 * Por tipo: Auto 2 | SUV 1 | Camión 1 | Moto 2
 * Mayor consumo: Camión (5.0 L/100km)
 */

public class Ejercicio199_VehiculoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface VehiculoVisitor y clase abstracta Vehiculo + subclases

// TODO: Crear visitors consumo, conteo, mayor consumo, por marca
