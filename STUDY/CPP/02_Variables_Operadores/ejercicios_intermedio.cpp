// Ejercicios Intermedio - Variables y Operadores
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Retorna el resultado correcto de 2+3*4 (precedencia)
int precedencia() {
    // TODO: retorna 2 + 3 * 4 sin parentesis (la multiplicacion va primero)
    return 0;
}

// Ejercicio 2: Convierte Fahrenheit a Celsius usando static_cast
double fahrenheitACelsius(int f) {
    // TODO: (f - 32) * 5.0 / 9.0, usa static_cast<double>
    return 0.0;
}

// Ejercicio 3: Retorna el AND bit a bit de dos enteros
int andBitABit(int a, int b) {
    // TODO: usa operador &
    return 0;
}

// Ejercicio 4: Incrementa el valor y retorna (post-incremento simulado)
// Retorna el valor ANTES de incrementar
int postIncremento(int n) {
    // TODO: guarda n, incrementa, retorna el original
    return 0;
}

// Ejercicio 5: Retorna "par" o "impar" usando operador ternario
string parOImpar(int n) {
    // TODO: usa n % 2 == 0 ? "par" : "impar"
    return "";
}

int main() {
    cout << "2+3*4: " << precedencia() << endl;
    cout << "212F a C: " << fahrenheitACelsius(212) << endl;
    cout << "6 & 3: " << andBitABit(6, 3) << endl;
    cout << "post-inc 5: " << postIncremento(5) << endl;
    cout << "7 es: " << parOImpar(7) << endl;
    cout << "4 es: " << parOImpar(4) << endl;
    return 0;
}
