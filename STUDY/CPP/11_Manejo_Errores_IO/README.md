# 11 - Manejo de Errores e I/O

## Conceptos clave
- `try`, `catch`, `throw` y jerarquia de excepciones
- Excepciones personalizadas heredando de `std::exception`
- `noexcept`, RAII para seguridad de excepciones
- `fstream`: `ifstream`, `ofstream`, `getline`, modos de archivo
- `stringstream` para parseo, I/O binario

## Ejemplo rapido
```cpp
#include <iostream>
#include <fstream>
#include <stdexcept>
using namespace std;

double dividir(double a, double b) {
    if (b == 0) throw runtime_error("Division por cero");
    return a / b;
}

int main() {
    try {
        cout << dividir(10, 3) << endl;
        cout << dividir(10, 0) << endl;
    } catch (runtime_error &e) {
        cerr << "Error: " << e.what() << endl;
    }
    ofstream out("datos.txt");
    out << "Hola archivo" << endl;
    out.close();
}
```

## Archivos
| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| ejercicios_basico.cpp | Basico | try/catch, excepcion custom, leer/escribir archivo, stringstream |
| ejercicios_intermedio.cpp | Intermedio | herencia excepcion, validar input, copiar archivo, contar palabras, CSV |
| ejercicios_avanzado.cpp | Avanzado | RAII, nested try/catch, I/O binario, serializar vector |
| ejercicios_extra.cpp | Extra | jerarquia excepciones, logger, transacciones, buffer archivo |
| ejercicios.cpp | Mixto | 7 funciones de todos los niveles |
| integracion.cpp | Proyecto | Sistema de logs con excepciones, rotacion y filtros |
