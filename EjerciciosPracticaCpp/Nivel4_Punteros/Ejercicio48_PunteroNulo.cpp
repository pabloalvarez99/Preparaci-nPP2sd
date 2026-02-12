/*
 * ============================================
 * EJERCICIO 48: PUNTERO NULO Y COMPROBACIÓN
 * ============================================
 *
 * OBJETIVO: Inicializar con nullptr y comprobar antes de usar.
 *
 * INSTRUCCIONES:
 * 1. int* p = nullptr; (o NULL en C antiguo). No hacer *p sin asignar antes.
 * 2. Comprobar: if (p != nullptr) { usar *p; } else { cout << "Puntero nulo\n"; }
 * 3. Asignar p = new int(99); usar *p; luego delete p; p = nullptr; (buena práctica).
 * 4. Evitar "doble delete": solo delete si p != nullptr; tras delete poner p = nullptr.
 *
 * SALIDA ESPERADA:
 * Puntero nulo
 * Tras new: *p = 99
 */

#include <iostream>

int main() {
    // TODO: Implementar aquí

    return 0;
}
