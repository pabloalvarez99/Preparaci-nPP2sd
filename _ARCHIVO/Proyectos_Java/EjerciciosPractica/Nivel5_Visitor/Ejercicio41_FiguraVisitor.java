package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 41: VISITOR DE FIGURAS (BÁSICO)
 * ============================================
 *
 * OBJETIVO: Entender el patrón Visitor básico.
 *
 * CONCEPTO CLAVE:
 * El patrón Visitor permite agregar operaciones a objetos
 * sin modificar sus clases. Útil cuando:
 * - Tienes una jerarquía de clases estable
 * - Necesitas agregar operaciones frecuentemente
 * - Las operaciones dependen del tipo concreto
 *
 * ESTRUCTURA:
 * - Visitor (interface): define visit() para cada tipo
 * - ConcreteVisitor: implementa la operación específica
 * - Element (interface): define accept(Visitor)
 * - ConcreteElement: implementa accept() llamando visitor.visit(this)
 *
 * INSTRUCCIONES:
 * 1. Crear interface Visitor con:
 *    - void visit(Circulo c)
 *    - void visit(Cuadrado c)
 *    - void visit(Rectangulo r)
 *    - void visit(Triangulo t)
 *
 * 2. Crear interface ElementoVisitable con:
 *    - void accept(Visitor v)
 *
 * 3. Crear clase abstracta Figura implements ElementoVisitable:
 *    - Atributo: color
 *    - Métodos abstractos: getArea(), getPerimetro(), getNombre()
 *
 * 4. Crear subclases que implementan accept():
 *
 *    Circulo:
 *    - Atributo: radio
 *    - accept(Visitor v) { v.visit(this); }
 *
 *    Cuadrado:
 *    - Atributo: lado
 *    - accept(Visitor v) { v.visit(this); }
 *
 *    (igual para Rectangulo y Triangulo)
 *
 * 5. Crear VisitorAreaTotal implements Visitor:
 *    - Atributo: double areaTotal = 0
 *    - Cada visit() suma el área al total
 *    - getAreaTotal(): retorna el acumulado
 *
 * 6. Crear VisitorPerimetroTotal implements Visitor:
 *    - Similar pero para perímetro
 *
 * 7. Crear VisitorContador implements Visitor:
 *    - Cuenta cuántas figuras de cada tipo hay
 *    - Atributos: contCirculos, contCuadrados, etc.
 *    - getResumen(): String con el conteo
 *
 * 8. Crear VisitorMayorArea implements Visitor:
 *    - Encuentra la figura con mayor área
 *    - Atributos: Figura mayor, double areaMayor
 *    - getMayor(): Figura
 *
 * 9. En el main:
 *    - Crear ArrayList<Figura> con varias figuras
 *    - Aplicar cada visitor
 *    - Mostrar resultados
 *
 * SALIDA ESPERADA:
 * === PATRÓN VISITOR: FIGURAS ===
 *
 * Figuras creadas:
 * 1. Círculo rojo (radio=5)
 * 2. Cuadrado azul (lado=4)
 * 3. Rectángulo verde (6x3)
 * 4. Círculo amarillo (radio=3)
 * 5. Triángulo naranja (base=5, altura=4)
 *
 * --- Aplicando VisitorAreaTotal ---
 * Visitando Círculo... área = 78.54
 * Visitando Cuadrado... área = 16.0
 * Visitando Rectángulo... área = 18.0
 * Visitando Círculo... área = 28.27
 * Visitando Triángulo... área = 10.0
 * ÁREA TOTAL: 150.81
 *
 * --- Aplicando VisitorContador ---
 * Círculos: 2
 * Cuadrados: 1
 * Rectángulos: 1
 * Triángulos: 1
 *
 * --- Aplicando VisitorMayorArea ---
 * Figura con mayor área: Círculo rojo (78.54)
 */

public class Ejercicio41_FiguraVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Visitor

// TODO: Crear interface ElementoVisitable

// TODO: Crear clase abstracta Figura y subclases

// TODO: Crear VisitorAreaTotal, VisitorPerimetroTotal, VisitorContador, VisitorMayorArea
