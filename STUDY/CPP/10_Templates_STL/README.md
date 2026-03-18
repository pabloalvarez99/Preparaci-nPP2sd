# 10 - Templates y STL

## Conceptos clave
- Templates de funcion y de clase (`template<typename T>`)
- Especializacion de templates
- Contenedores STL: `vector`, `map`, `set`, `queue`, `stack`
- Iteradores y algoritmos: `sort`, `find`, `transform`, `accumulate`

## Ejemplo rapido
```cpp
#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

template<typename T>
T mayor(T a, T b) { return (a > b) ? a : b; }

int main() {
    cout << mayor(3, 7) << endl;        // 7
    cout << mayor(3.14, 2.7) << endl;   // 3.14
    vector<int> v = {5, 2, 8, 1};
    sort(v.begin(), v.end());
    for (int x : v) cout << x << " ";   // 1 2 5 8
}
```

## Archivos
| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| ejercicios_basico.cpp | Basico | template max, swap, vector+sort, map, iteradores |
| ejercicios_intermedio.cpp | Intermedio | template Stack, busqueda binaria, remove_if, map agrupacion, set ops |
| ejercicios_avanzado.cpp | Avanzado | especializacion string, multi-tipo, custom comparator, transform+accumulate |
| ejercicios_extra.cpp | Extra | metaprogramming factorial, SFINAE, variadic templates, type traits |
| ejercicios.cpp | Mixto | 7 funciones de todos los niveles |
| integracion.cpp | Proyecto | Gestor de estudiantes generico con templates y STL |
