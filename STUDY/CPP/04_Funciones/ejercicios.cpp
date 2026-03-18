// Ejercicios Mixtos - Funciones (todos los niveles)
#include <iostream>
#include <string>
using namespace std;

// 1 (Basico): Retorna true si n es par
bool esPar(int n) {
    // TODO: implementar
    return false;
}

// 2 (Basico): Retorna el minimo de dos enteros
int minimo(int a, int b) {
    // TODO: implementar
    return 0;
}

// 3 (Intermedio): Retorna la suma de digitos de n
int sumaDigitos(int n) {
    // TODO: implementar recursivamente (n puede ser negativo)
    return 0;
}

// 4 (Intermedio): Retorna true si n es primo
bool esPrimo(int n) {
    // TODO: implementar
    return false;
}

// 5 (Avanzado): Sobrecarga - convierte a string
string aTexto(int n) {
    // TODO: retornar to_string(n)
    return "";
}
string aTexto(double n) {
    // TODO: retornar to_string(n)
    return "";
}

// 6 (Avanzado): Funcion que modifica dos valores por referencia
// Pone en a el mayor y en b el menor
void ordenar(int &a, int &b) {
    // TODO: implementar
}

// 7 (Extra): Potencia recursiva optimizada (exponenciacion rapida)
long potenciaRapida(long base, int exp) {
    // TODO: si exp par: potencia(base*base, exp/2), sino: base*potencia(base,exp-1)
    return 0;
}

int main() {
    cout << "esPar(4): " << esPar(4) << endl;
    cout << "minimo(8,3): " << minimo(8, 3) << endl;
    cout << "sumaDigitos(1234): " << sumaDigitos(1234) << endl;
    cout << "esPrimo(17): " << esPrimo(17) << endl;
    cout << "aTexto(42): " << aTexto(42) << endl;
    cout << "aTexto(3.14): " << aTexto(3.14) << endl;
    int a = 3, b = 9;
    ordenar(a, b);
    cout << "ordenar(3,9): a=" << a << " b=" << b << endl;
    cout << "potenciaRapida(2,20): " << potenciaRapida(2, 20) << endl;
    return 0;
}
