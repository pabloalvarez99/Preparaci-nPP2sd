/*
 * ============================================
 * EJERCICIO 36: EJERCICIO INTEGRADOR
 * ============================================
 *
 * OBJETIVO: Juntar herencia, polimorfismo y STL en un mini-sistema.
 *
 * INSTRUCCIONES:
 * 1. Clase abstracta Forma con virtual double area() const = 0; y virtual std::string nombre() const = 0;
 * 2. Rectangulo y Circulo que implementan area() y nombre().
 * 3. En main: std::vector<Forma*> formas; formas.push_back(new Rectangulo(3,4)); formas.push_back(new Circulo(2));
 * 4. Recorrer el vector e imprimir "nombre: area = X" para cada forma.
 * 5. Calcular e imprimir el área total. Liberar memoria.
 *
 * SALIDA ESPERADA:
 * Rectangulo: area = 12
 * Circulo: area = 12.5664
 * Area total: 24.5664
 */

#include <iostream>
#include <vector>
#include <string>
#include <cmath>

// TODO: Forma (abstracta), Rectangulo, Circulo; vector<Forma*>

int main() {
    // TODO: Crear formas, listar, área total, delete

    return 0;
}
