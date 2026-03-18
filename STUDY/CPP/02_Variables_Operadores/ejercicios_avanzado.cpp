// Ejercicios Avanzado - Variables y Operadores
#include <iostream>
#include <string>
#include <climits>
using namespace std;

// Ejercicio 1: Intercambia dos enteros usando XOR (sin variable temporal)
// Retorna a despues del swap (que deberia ser el valor original de b)
int swapXOR(int a, int b) {
    // TODO: a ^= b; b ^= a; a ^= b; retorna a
    return 0;
}

// Ejercicio 2: Retorna true si sumar a + b causaria overflow en int
bool sumaOverflow(int a, int b) {
    // TODO: si b > 0 y a > INT_MAX - b, o si b < 0 y a < INT_MIN - b
    return false;
}

// Ejercicio 3: Aplica todos los operadores compuestos a n: +=5, -=2, *=3, /=2
// Retorna el resultado final
int operadoresCompuestos(int n) {
    // TODO: aplica en orden +=5, -=2, *=3, /=2
    return 0;
}

// Ejercicio 4: Cuenta cuantos bits estan en 1 en un unsigned int
int contarBitsUno(unsigned int n) {
    // TODO: itera desplazando bits y contando con & 1
    return 0;
}

// Ejercicio 5: Retorna la potencia de 2 mas cercana >= n
unsigned int potencia2Siguiente(unsigned int n) {
    // TODO: usa operaciones de bits para encontrarla
    return 0;
}

int main() {
    cout << "swap(3,7) a=: " << swapXOR(3, 7) << endl;
    cout << "overflow INT_MAX+1: " << sumaOverflow(INT_MAX, 1) << endl;
    cout << "overflow 5+3: " << sumaOverflow(5, 3) << endl;
    cout << "compuestos(10): " << operadoresCompuestos(10) << endl;
    cout << "bits en 1 de 7: " << contarBitsUno(7) << endl;
    cout << "bits en 1 de 255: " << contarBitsUno(255) << endl;
    cout << "pot2 >= 5: " << potencia2Siguiente(5) << endl;
    cout << "pot2 >= 8: " << potencia2Siguiente(8) << endl;
    return 0;
}
