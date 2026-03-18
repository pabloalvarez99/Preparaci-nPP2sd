// Solucion Extra - Structs y Enums
#include <iostream>
#include <string>
using namespace std;

enum class TipoDato { Entero, Flotante };
union Valor { int i; float f; };
struct DatoFlexible { TipoDato tipo; Valor val; };

string valorAString(DatoFlexible d) {
    if (d.tipo == TipoDato::Entero) return to_string(d.val.i);
    return to_string(d.val.f);
}

struct Permisos {
    unsigned int lectura : 1;
    unsigned int escritura : 1;
    unsigned int ejecucion : 1;
};

string permisosAString(Permisos p) {
    string s = "";
    s += p.lectura ? 'r' : '-';
    s += p.escritura ? 'w' : '-';
    s += p.ejecucion ? 'x' : '-';
    return s;
}

struct Par { string clave; string valor; };

string buscarPar(Par arr[], int n, string clave) {
    for (int i = 0; i < n; i++)
        if (arr[i].clave == clave) return arr[i].valor;
    return "no encontrado";
}

enum class TipoArbol { Roble, Pino, Abedul };
struct ArbolData { string nombre; string textura; };

ArbolData obtenerDatos(TipoArbol t) {
    switch(t) {
        case TipoArbol::Roble: return {"Roble", "rugosa"};
        case TipoArbol::Pino: return {"Pino", "escamosa"};
        case TipoArbol::Abedul: return {"Abedul", "lisa"};
        default: return {"Desconocido", ""};
    }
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
