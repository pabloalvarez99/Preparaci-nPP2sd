// Ejercicios Extra - Structs y Enums
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Union que almacena int o float, con enum para saber el tipo
enum class TipoDato { Entero, Flotante };
union Valor { int i; float f; };
struct DatoFlexible { TipoDato tipo; Valor val; };

// Retorna el valor como string segun su tipo
string valorAString(DatoFlexible d) {
    // TODO: si tipo==Entero usar val.i, si Flotante usar val.f
    return "";
}

// Ejercicio 2: Struct con bitfield para almacenar permisos (lectura, escritura, ejecucion)
struct Permisos {
    unsigned int lectura : 1;
    unsigned int escritura : 1;
    unsigned int ejecucion : 1;
};

// Retorna string "rwx" segun permisos activos (- si no tiene)
string permisosAString(Permisos p) {
    // TODO: construir string tipo "rw-" o "r-x"
    return "";
}

// Ejercicio 3: Struct que actua como "par generico" usando void*
struct Par { string clave; string valor; };

// Busca en array de Pares y retorna el valor, o "no encontrado"
string buscarPar(Par arr[], int n, string clave) {
    // TODO: busqueda lineal por clave
    return "no encontrado";
}

// Ejercicio 4: Flyweight - enum como indice a datos compartidos
enum class TipoArbol { Roble, Pino, Abedul };
struct ArbolData { string nombre; string textura; };

// Retorna los datos del tipo de arbol (simula flyweight)
ArbolData obtenerDatos(TipoArbol t) {
    // TODO: retornar datos segun el tipo (datos "compartidos")
    return {"", ""};
}

int main() {
    DatoFlexible d = {TipoDato::Entero, {.i = 42}};
    cout << "valor: " << valorAString(d) << endl;
    Permisos p = {1, 1, 0};
    cout << "permisos: " << permisosAString(p) << endl;
    Par pares[] = {{"nombre","Ana"}, {"edad","25"}};
    cout << "buscar: " << buscarPar(pares, 2, "edad") << endl;
    cout << "arbol: " << obtenerDatos(TipoArbol::Pino).nombre << endl;
    return 0;
}
