// Ejercicios Mix - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1 (basico): Retorna "positivo", "negativo" o "cero"
string signo(int n) {
    // TODO: usa if/else if/else
    return "";
}

// Ejercicio 2 (basico): Retorna la suma de numeros pares de 1 a n
int sumaPares(int n) {
    // TODO: usa for con if o incrementa de 2 en 2
    return 0;
}

// Ejercicio 3 (intermedio): Retorna n elevado a la potencia exp (iterativo)
long potencia(int base, int exp) {
    // TODO: multiplica base por si mismo exp veces
    return 0;
}

// Ejercicio 4 (intermedio): Retorna la cantidad de digitos de n
int contarDigitos(int n) {
    // TODO: divide entre 10 mientras n > 0
    return 0;
}

// Ejercicio 5 (avanzado): Retorna true si el string es palindromo
bool esPalindromo(string s) {
    // TODO: compara caracteres desde ambos extremos
    return false;
}

// Ejercicio 6 (avanzado): Retorna el MCD de a y b (algoritmo de Euclides)
int mcd(int a, int b) {
    // TODO: mientras b != 0, r = a%b, a=b, b=r
    return 0;
}

// Ejercicio 7 (extra): Invierte los digitos de un entero positivo
int invertirNumero(int n) {
    // TODO: extrae digitos con %10 y construye el inverso
    return 0;
}

int main() {
    cout << "signo(-5): " << signo(-5) << endl;
    cout << "signo(0): " << signo(0) << endl;
    cout << "pares hasta 10: " << sumaPares(10) << endl;
    cout << "2^10: " << potencia(2, 10) << endl;
    cout << "digitos 12345: " << contarDigitos(12345) << endl;
    cout << "'ana' palindromo: " << esPalindromo("ana") << endl;
    cout << "'hola' palindromo: " << esPalindromo("hola") << endl;
    cout << "mcd(12,8): " << mcd(12, 8) << endl;
    cout << "invertir 12345: " << invertirNumero(12345) << endl;
    return 0;
}
