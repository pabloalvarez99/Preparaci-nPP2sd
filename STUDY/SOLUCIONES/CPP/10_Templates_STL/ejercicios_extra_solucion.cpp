// Solucion Extra - Templates y STL
#include <iostream>
#include <type_traits>
#include <string>
using namespace std;

// Factorial en tiempo de compilacion
template<int N>
struct Factorial {
    static constexpr int valor = N * Factorial<N-1>::valor;
};
template<>
struct Factorial<0> {
    static constexpr int valor = 1;
};

// SFINAE - solo para tipos aritmeticos
template<typename T, typename = enable_if_t<is_arithmetic_v<T>>>
T duplicar(T val) {
    return val * 2;
}

// Variadic template - contar argumentos
int contarArgs() { return 0; }
template<typename T, typename... Args>
int contarArgs(T primero, Args... resto) {
    return 1 + contarArgs(resto...);
}

// Variadic template - sumar todo
template<typename T>
T sumarTodo(T val) { return val; }
template<typename T, typename... Args>
T sumarTodo(T primero, Args... resto) {
    return primero + sumarTodo(resto...);
}

// Type trait custom
template<typename T>
struct EsString {
    static constexpr bool valor = false;
};
template<>
struct EsString<string> {
    static constexpr bool valor = true;
};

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
