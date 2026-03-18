// Ejercicios Avanzado - Entorno y Tipos Basicos
#include <iostream>
#include <string>
#include <climits>
#include <cmath>
using namespace std;

// Ejercicio 1: Retorna true si sumar 1 a n causa overflow en int
bool causaOverflow(int n) {
    // TODO: compara n con INT_MAX
    return false;
}

// Ejercicio 2: Retorna cuantos decimales de precision tiene float vs double
// Retorna la diferencia de sizeof (sizeof(double) - sizeof(float))
int diferenciaPrecision() {
    // TODO: resta sizeof de ambos tipos
    return 0;
}

// Ejercicio 3: Retorna true si el tipo char es signed en esta plataforma
bool charEsSigned() {
    // TODO: verifica si CHAR_MIN es negativo
    return false;
}

// Ejercicio 4: Retorna la cantidad total de bytes de: int + double + char + bool
int bytesTotales() {
    // TODO: suma sizeof de cada tipo
    return 0;
}

// Ejercicio 5: Retorna true si float puede representar n sin perder precision
bool floatExacto(int n) {
    // TODO: convierte a float y compara de vuelta con el int
    return false;
}

int main() {
    cout << "INT_MAX causa overflow: " << causaOverflow(INT_MAX) << endl;
    cout << "100 causa overflow: " << causaOverflow(100) << endl;
    cout << "dif precision bytes: " << diferenciaPrecision() << endl;
    cout << "char es signed: " << charEsSigned() << endl;
    cout << "bytes totales: " << bytesTotales() << endl;
    cout << "float exacto 16777216: " << floatExacto(16777216) << endl;
    cout << "float exacto 16777217: " << floatExacto(16777217) << endl;
    return 0;
}
