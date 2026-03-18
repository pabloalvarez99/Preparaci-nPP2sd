// Ejercicios Extra - Templates y STL
#include <iostream>
#include <type_traits>
#include <string>
using namespace std;

// Ejercicio 1: Metaprogramming - Factorial en tiempo de compilacion
template<int N>
struct Factorial {
    // TODO: static constexpr int valor = N * Factorial<N-1>::valor;
    static constexpr int valor = 0;
};
// TODO: Caso base Factorial<0>::valor = 1
// template<> struct Factorial<0> { static constexpr int valor = 1; };

// Ejercicio 2: SFINAE - Funcion solo para tipos numericos
// TODO: usar enable_if para que solo compile con tipos aritmeticos
template<typename T>
T duplicar(T val) {
    // TODO: retornar val * 2, solo si T es aritmetico
    return val;
}

// Ejercicio 3: Variadic template - Contar argumentos
// TODO: caso base
int contarArgs() { return 0; }
// TODO: caso recursivo con variadic template
template<typename T, typename... Args>
int contarArgs(T primero, Args... resto) {
    // TODO: retornar 1 + contarArgs(resto...)
    return 0;
}

// Ejercicio 4: Variadic template - Sumar todos los argumentos
template<typename T>
T sumarTodo(T val) { return val; }
template<typename T, typename... Args>
T sumarTodo(T primero, Args... resto) {
    // TODO: retornar primero + sumarTodo(resto...)
    return primero;
}

// Ejercicio 5: Type trait custom - detectar si es string
template<typename T>
struct EsString {
    // TODO: static constexpr bool valor = false;
    static constexpr bool valor = false;
};
// TODO: Especializacion para string: valor = true

int main() {
    cout << "Factorial<5>: " << Factorial<5>::valor << endl;
    cout << "duplicar(7): " << duplicar(7) << endl;
    cout << "duplicar(3.14): " << duplicar(3.14) << endl;
    cout << "contarArgs(1,2,3,4): " << contarArgs(1, 2, 3, 4) << endl;
    cout << "sumarTodo(1,2,3,4,5): " << sumarTodo(1, 2, 3, 4, 5) << endl;
    cout << "EsString<int>: " << EsString<int>::valor << endl;
    cout << "EsString<string>: " << EsString<string>::valor << endl;
    return 0;
}
