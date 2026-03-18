# 04 - Funciones en C++

## Conceptos clave
- Declaracion y prototipos de funciones
- Parametros por valor y por referencia (`&`)
- `return`, `void`, parametros por defecto
- Sobrecarga de funciones, `inline`, recursion

## Ejemplo rapido
```cpp
#include <iostream>
using namespace std;

int suma(int a, int b) { return a + b; }           // por valor
void duplicar(int &n) { n *= 2; }                  // por referencia
int potencia(int b, int e = 2) { return (e == 0) ? 1 : b * potencia(b, e-1); }

int main() {
    cout << suma(3, 4) << endl;   // 7
    int x = 5; duplicar(x);
    cout << x << endl;            // 10
    cout << potencia(3) << endl;  // 9 (exponente por defecto = 2)
}
```

## Archivos
| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| basico.cpp | Basico | cuadrado, absoluto, maxDeTres, swap, esVocal |
| intermedio.cpp | Intermedio | factorial, fibonacci, potencia, MCD, contarDigitos |
| avanzado.cpp | Avanzado | sobrecarga, params defecto, templates, puntero a funcion |
| extra.cpp | Extra | memoizacion, variadica, callback, combinaciones |
| ejercicios.cpp | Mixto | 7 funciones de todos los niveles |
| integracion.cpp | Proyecto | Calculadora cientifica |
