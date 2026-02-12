/*
 * ============================================
 * EJERCICIO 52: MÚLTIPLES CLASES DERIVADAS
 * ============================================
 *
 * OBJETIVO: Varias clases derivadas de la misma base con diferentes comportamientos.
 *
 * INSTRUCCIONES:
 * 1. Clase base Vehiculo con protected: std::string marca; y virtual void describir() const { cout << "Vehiculo " << marca; }
 * 2. Coche : public Vehiculo (constructor que asigne marca), override describir() -> "Coche " << marca
 * 3. Moto : public Vehiculo, override describir() -> "Moto " << marca
 * 4. En main: Vehiculo* v1 = new Coche("Toyota"); Vehiculo* v2 = new Moto("Yamaha"); v1->describir(); v2->describir(); delete v1; delete v2;
 *
 * SALIDA ESPERADA:
 * Coche Toyota
 * Moto Yamaha
 */

#include <iostream>
#include <string>

// TODO: Vehiculo, Coche, Moto; polimorfismo en main

int main() {
    // TODO: Crear por puntero base, describir, delete

    return 0;
}
