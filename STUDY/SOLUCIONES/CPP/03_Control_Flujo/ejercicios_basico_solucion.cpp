// Solucion Basico - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

bool esPar(int n) {
    return n % 2 == 0;
}

bool esPositivo(int n) {
    return n > 0;
}

int mayorDeDos(int a, int b) {
    if (a >= b) return a;
    return b;
}

string clasificarNota(int nota) {
    if (nota < 50) return "Suspenso";
    else if (nota < 70) return "Aprobado";
    else if (nota < 90) return "Notable";
    else return "Sobresaliente";
}

int sumaHastaN(int n) {
    int suma = 0;
    for (int i = 1; i <= n; i++) suma += i;
    return suma;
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
