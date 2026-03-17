package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 103: INTERFACE MEDIBLE
 * ============================================
 *
 * OBJETIVO: Interface para objetos con medidas (área, perímetro, etc.).
 *
 * INSTRUCCIONES:
 * 1. Crear interface Medible con:
 *    - double getArea()
 *    - double getPerimetro()
 *    - String getUnidad()
 *    - String getDescripcion()
 *
 * 2. Crear clases que implementan Medible:
 *    - Cuadrado: lado, getUnidad() "m²" / "m"
 *    - Circulo: radio
 *    - TrianguloEquilatero: lado
 *    - Rectangulo: base, altura
 *    - HexagonoRegular: lado (área = 3*sqrt(3)/2 * lado²)
 *
 * 3. Crear clase InventarioMedibles con:
 *    - ArrayList<Medible> elementos
 *    - agregar(Medible m)
 *    - getAreaTotal(): suma getArea()
 *    - getPerimetroTotal(): suma getPerimetro()
 *    - getMayorArea(): el de mayor getArea()
 *    - getPorUnidad(String unidad): filtra (todos pueden ser "m²")
 *    - listarTodos(): descripción, área, perímetro
 *
 * 4. En el main:
 *    - Crear inventario con 2 cuadrados, 1 círculo, 1 rectángulo
 *    - Mostrar área total y perímetro total
 *    - Elemento con mayor área
 *
 * SALIDA ESPERADA:
 * === INVENTARIO MEDIBLES ===
 * Área total: 45.78 m²
 * Perímetro total: 38.28 m
 * Mayor área: Círculo radio=3.0 (28.27 m²)
 */

public class Ejercicio103_InterfaceMedible {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Medible e implementaciones

// TODO: Crear clase InventarioMedibles
