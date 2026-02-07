package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 121: INTERFACE COBRABLE
 * ============================================
 *
 * OBJETIVO: Interface para servicios que se pueden cobrar.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Cobrable con:
 *    - double getMontoBase()
 *    - double getMontoConImpuesto()
 *    - String getDescripcion()
 *    - String getCategoria()
 *
 * 2. Crear clases que implementan Cobrable:
 *    - ConsultaMedica: especialidad, getMontoConImpuesto() = base (sin IVA)
 *    - ExamenLab: tipo, getMontoConImpuesto() = base * 1.19
 *    - Medicamento: nombre, cantidad, precioUnitario
 *    - Cirugia: tipo, complejidad (1-3), getMontoConImpuesto() = base * factor
 *    - Hospitalizacion: dias, precioPorDia
 *
 * 3. Crear clase Factura con:
 *    - ArrayList<Cobrable> items
 *    - agregarItem(Cobrable c)
 *    - getSubtotal(): suma getMontoBase()
 *    - getTotal(): suma getMontoConImpuesto()
 *    - getPorCategoria(String cat): filtra items
 *    - getItemsMayorA(double monto): items con getMontoConImpuesto() > monto
 *
 * 4. En el main:
 *    - Crear factura con 1 consulta, 2 exámenes, 3 medicamentos
 *    - Mostrar subtotal y total
 *
 * SALIDA ESPERADA:
 * === FACTURA ===
 * Items: 6
 * Subtotal: $125,000
 * Total (con impuestos): $138,500
 * Por categoría Consulta: 1 | Examen: 2 | Medicamento: 3
 */

public class Ejercicio121_InterfaceCobrable {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Cobrable e implementaciones

// TODO: Crear clase Factura
