# 02 - Variables y Operadores

Definicion:
Las variables almacenan datos en memoria. C++ ofrece const/constexpr para valores
inmutables, y operadores aritmeticos, relacionales, logicos y bit a bit.

Ejemplo:
```cpp
#include <iostream>
using namespace std;

int main() {
    const double PI = 3.14159;
    auto x = 42;          // el compilador deduce int
    int a = 10, b = 3;
    cout << "div: " << a / b << endl;           // 3 (entera)
    cout << "mod: " << a % b << endl;           // 1
    cout << "bit AND: " << (a & b) << endl;     // 2
    cout << "cast: " << static_cast<double>(a) / b << endl;  // 3.333
    return 0;
}
```

Archivos:
- ejercicios.cpp
- ejercicios_basico.cpp
- ejercicios_intermedio.cpp
- ejercicios_avanzado.cpp
- ejercicios_extra.cpp
- integracion.cpp
