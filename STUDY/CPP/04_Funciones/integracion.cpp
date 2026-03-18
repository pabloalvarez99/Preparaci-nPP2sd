// Proyecto Integracion - Calculadora Cientifica
// Combina: funciones, sobrecarga, recursion, parametros por referencia
#include <iostream>
#include <cmath>
using namespace std;

// Suma dos doubles
double calcular(double a, double b, char op) {
    // TODO: implementar +, -, *, / (division segura: si b==0 retorna 0)
    return 0;
}

// Factorial (usado para combinaciones y permutaciones)
long factorial(int n) {
    // TODO: implementar recursivamente
    return 0;
}

// Potencia recursiva
double potencia(double base, int exp) {
    // TODO: implementar (soportar exponentes negativos)
    return 0;
}

// Guarda el ultimo resultado en una variable por referencia
void guardarResultado(double resultado, double &memoria) {
    // TODO: copiar resultado a memoria
}

// Muestra el menu y lee la opcion (retorna la opcion elegida)
int menu() {
    cout << "\n=== Calculadora Cientifica ===" << endl;
    cout << "1. Operacion basica (+,-,*,/)" << endl;
    cout << "2. Potencia" << endl;
    cout << "3. Factorial" << endl;
    cout << "4. Ver memoria" << endl;
    cout << "0. Salir" << endl;
    cout << "Opcion: ";
    int op;
    cin >> op;
    return op;
}

int main() {
    // TODO: bucle principal que use menu(), lea datos, llame las funciones
    // y guarde resultados en memoria
    // Ejemplo de flujo:
    //   opcion 1 -> leer a, b, operador -> calcular -> mostrar -> guardar
    //   opcion 2 -> leer base, exp -> potencia -> mostrar -> guardar
    //   opcion 3 -> leer n -> factorial -> mostrar -> guardar
    //   opcion 4 -> mostrar memoria
    //   opcion 0 -> salir
    cout << "TODO: implementar bucle principal" << endl;
    return 0;
}
