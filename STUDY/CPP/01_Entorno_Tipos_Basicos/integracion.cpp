// Integracion - Mini Calculadora de Tipos
// Usa todos los tipos basicos para una calculadora simple
#include <iostream>
#include <string>
using namespace std;

// Suma dos enteros y retorna el resultado
int sumar(int a, int b) {
    // TODO: retorna a + b
    return 0;
}

// Divide dos doubles y retorna el resultado (si b es 0, retorna 0.0)
double dividir(double a, double b) {
    // TODO: verifica division por cero, luego divide
    return 0.0;
}

// Retorna true si el resultado es positivo
bool resultadoPositivo(double resultado) {
    // TODO: compara con 0
    return false;
}

// Formatea el resultado como string: "Resultado: X"
string formatear(double resultado) {
    // TODO: concatena "Resultado: " con to_string(resultado)
    return "";
}

// Retorna el caracter de la operacion segun codigo: 1=+, 2=-, 3=*, 4=/
char simboloOperacion(int codigo) {
    // TODO: usa if o switch para retornar el char correcto
    return '?';
}

int main() {
    cout << "=== Mini Calculadora ===" << endl;
    cout << "5 + 3 = " << sumar(5, 3) << endl;
    cout << "10.0 / 3.0 = " << dividir(10.0, 3.0) << endl;
    cout << "10.0 / 0.0 = " << dividir(10.0, 0.0) << endl;
    cout << "es positivo 5.5: " << resultadoPositivo(5.5) << endl;
    cout << formatear(42.5) << endl;
    cout << "operacion 1: " << simboloOperacion(1) << endl;
    cout << "operacion 4: " << simboloOperacion(4) << endl;
    return 0;
}
