# 05 - Arrays y Strings en C++

## Conceptos clave
- Arrays estaticos (C-style), `std::array`, `std::vector`
- C-strings vs `std::string` y sus metodos
- Iteracion, busqueda, manipulacion de secuencias

## Ejemplo rapido
```cpp
#include <iostream>
#include <vector>
#include <string>
using namespace std;

int main() {
    int arr[] = {3, 1, 4, 1, 5};            // array C-style
    vector<int> v = {10, 20, 30};            // vector dinamico
    v.push_back(40);

    string s = "Hola Mundo";
    cout << s.substr(0, 4) << endl;          // "Hola"
    cout << s.find("Mundo") << endl;         // 5

    for (int x : v) cout << x << " ";       // 10 20 30 40
}
```

## Archivos
| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| basico.cpp | Basico | sumaArray, promedio, maximo, invertirString, contarVocales |
| intermedio.cpp | Intermedio | ordenar, duplicados, busqueda binaria, subcadena, split |
| avanzado.cpp | Avanzado | rotar, merge, anagrama, compresion RLE, palindromo |
| extra.cpp | Extra | transpuesta, busqueda patron, longest prefix, atoi manual |
| ejercicios.cpp | Mixto | 7 funciones de todos los niveles |
| integracion.cpp | Proyecto | Gestor de contactos |
