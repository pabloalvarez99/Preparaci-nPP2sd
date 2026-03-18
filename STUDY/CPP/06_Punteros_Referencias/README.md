# 06 - Punteros y Referencias en C++

## Conceptos clave
- Punteros (`*`), referencias (`&`), `nullptr`
- Aritmetica de punteros, `new`/`delete`
- Arrays dinamicos, `unique_ptr`, `shared_ptr`

## Ejemplo rapido
```cpp
#include <iostream>
#include <memory>
using namespace std;

int main() {
    int x = 42;
    int *ptr = &x;             // puntero a x
    int &ref = x;              // referencia a x
    cout << *ptr << endl;      // 42 (desreferencia)
    ref = 100;
    cout << x << endl;         // 100 (modificado via referencia)

    int *arr = new int[3]{1,2,3};  // array dinamico
    delete[] arr;

    auto sp = make_unique<int>(99); // smart pointer
    cout << *sp << endl;            // 99
}
```

## Archivos
| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| basico.cpp | Basico | swap punteros, puntero array, sizeof, referencia, null check |
| intermedio.cpp | Intermedio | array dinamico, copiar, func pointer, aritmetica, const ref |
| avanzado.cpp | Avanzado | linked list, unique_ptr, shared_ptr, double pointer |
| extra.cpp | Extra | smart ptr custom, arena allocator, ptr miembro, weak_ptr |
| ejercicios.cpp | Mixto | 7 funciones de todos los niveles |
| integracion.cpp | Proyecto | Mini lista enlazada CRUD |
