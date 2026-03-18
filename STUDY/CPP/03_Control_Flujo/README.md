# 03 - Control de Flujo

Definicion:
El control de flujo permite tomar decisiones (if/else, switch) y repetir acciones
(for, while, do-while). break y continue modifican la ejecucion de los bucles.

Ejemplo:
```cpp
#include <iostream>
using namespace std;

int main() {
    for (int i = 1; i <= 5; i++) {
        if (i % 2 == 0) cout << i << " es par" << endl;
        else cout << i << " es impar" << endl;
    }
    int opcion = 2;
    switch (opcion) {
        case 1: cout << "Uno"; break;
        case 2: cout << "Dos"; break;
        default: cout << "Otro";
    }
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
