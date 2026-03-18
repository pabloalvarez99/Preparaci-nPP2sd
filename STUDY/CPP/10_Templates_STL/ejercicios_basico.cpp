// Ejercicios Basico - Templates y STL
#include <iostream>
#include <vector>
#include <map>
#include <algorithm>
using namespace std;

// Ejercicio 1: Template que retorna el mayor de dos valores
template<typename T>
T mayor(T a, T b) {
    // TODO: retornar el mayor de a y b
    return a;
}

// Ejercicio 2: Template que intercambia dos valores por referencia
template<typename T>
void intercambiar(T &a, T &b) {
    // TODO: intercambiar a y b sin usar std::swap
}

// Ejercicio 3: Recibe un vector<int>, lo ordena con sort y retorna el menor
int menorOrdenado(vector<int> v) {
    // TODO: ordenar v con sort() y retornar el primer elemento
    return 0;
}

// Ejercicio 4: Insertar pares clave-valor en un map y retornar valor de una clave
int buscarEnMapa(map<string,int> &m, string clave) {
    // TODO: retornar m[clave], o -1 si no existe (usar find)
    return -1;
}

// Ejercicio 5: Contar elementos de un vector usando iteradores (no .size())
template<typename T>
int contarElementos(vector<T> &v) {
    // TODO: recorrer con iteradores y contar
    return 0;
}

int main() {
    cout << "mayor(3,5): " << mayor(3, 5) << endl;
    cout << "mayor(3.2,1.5): " << mayor(3.2, 1.5) << endl;

    int a = 10, b = 20;
    intercambiar(a, b);
    cout << "intercambiar(10,20): a=" << a << " b=" << b << endl;

    vector<int> v = {5, 2, 8, 1, 9};
    cout << "menorOrdenado: " << menorOrdenado(v) << endl;

    map<string,int> m = {{"alfa",1}, {"beta",2}};
    cout << "buscar 'beta': " << buscarEnMapa(m, "beta") << endl;
    cout << "buscar 'gamma': " << buscarEnMapa(m, "gamma") << endl;

    cout << "contarElementos: " << contarElementos(v) << endl;
    return 0;
}
