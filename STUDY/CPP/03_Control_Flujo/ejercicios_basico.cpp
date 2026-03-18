// Ejercicios Basico - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Retorna true si n es par
bool esPar(int n) {
    // TODO: usa n % 2 == 0
    return false;
}

// Ejercicio 2: Retorna true si n es positivo (mayor que 0)
bool esPositivo(int n) {
    // TODO: compara con 0
    return false;
}

// Ejercicio 3: Retorna el mayor de dos enteros
int mayorDeDos(int a, int b) {
    // TODO: usa if/else
    return 0;
}

// Ejercicio 4: Retorna la clasificacion de una nota (0-100)
// "Suspenso" (<50), "Aprobado" (50-69), "Notable" (70-89), "Sobresaliente" (90-100)
string clasificarNota(int nota) {
    // TODO: usa if/else if
    return "";
}

// Ejercicio 5: Retorna la suma de 1 hasta n (inclusive)
int sumaHastaN(int n) {
    // TODO: usa un bucle for
    return 0;
}

int main() {
    cout << "4 es par: " << esPar(4) << endl;
    cout << "7 es par: " << esPar(7) << endl;
    cout << "5 es positivo: " << esPositivo(5) << endl;
    cout << "mayor(3,8): " << mayorDeDos(3, 8) << endl;
    cout << "nota 85: " << clasificarNota(85) << endl;
    cout << "nota 45: " << clasificarNota(45) << endl;
    cout << "suma 1-10: " << sumaHastaN(10) << endl;
    return 0;
}
