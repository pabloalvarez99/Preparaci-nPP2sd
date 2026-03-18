// Ejercicios Avanzado - Funciones
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1a: Sobrecarga - suma de dos enteros
int suma(int a, int b) {
    // TODO: implementar
    return 0;
}

// Ejercicio 1b: Sobrecarga - suma de dos doubles
double suma(double a, double b) {
    // TODO: implementar
    return 0.0;
}

// Ejercicio 1c: Sobrecarga - suma de tres enteros
int suma(int a, int b, int c) {
    // TODO: implementar
    return 0;
}

// Ejercicio 2: Funcion con parametros por defecto
// Genera un saludo: "Hola, <nombre>! Tienes <edad> anios."
// Si no se pasa edad, usar 0; si no se pasa nombre, usar "Mundo"
string saludo(string nombre = "Mundo", int edad = 0) {
    // TODO: implementar retornando el string formateado
    return "";
}

// Ejercicio 3: Template - retorna el mayor de dos valores (cualquier tipo)
template <typename T>
T mayor(T a, T b) {
    // TODO: implementar
    return a;
}

// Ejercicio 4: Aplica una funcion (puntero a funcion) a un valor
int aplicar(int (*func)(int), int valor) {
    // TODO: llamar func con valor y retornar el resultado
    return 0;
}

int doble(int n) { return n * 2; }
int triple(int n) { return n * 3; }

int main() {
    cout << "suma(3,4): " << suma(3, 4) << endl;
    cout << "suma(1.5,2.5): " << suma(1.5, 2.5) << endl;
    cout << "suma(1,2,3): " << suma(1, 2, 3) << endl;
    cout << "saludo(): " << saludo() << endl;
    cout << "saludo(\"Pablo\",25): " << saludo("Pablo", 25) << endl;
    cout << "mayor(7,3): " << mayor(7, 3) << endl;
    cout << "mayor(2.1,5.9): " << mayor(2.1, 5.9) << endl;
    cout << "aplicar(doble,5): " << aplicar(doble, 5) << endl;
    cout << "aplicar(triple,5): " << aplicar(triple, 5) << endl;
    return 0;
}
