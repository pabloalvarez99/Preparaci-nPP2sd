// Solucion Intermedio - Structs y Enums
#include <iostream>
#include <string>
using namespace std;

struct Persona { string nombre; int edad; };
struct Rectangulo { double ancho, alto; };
struct Fecha { int dia, mes, anio; };
enum class Color { Rojo, Verde, Azul, Amarillo };

Persona masVieja(Persona arr[], int n) {
    Persona mayor = arr[0];
    for (int i = 1; i < n; i++)
        if (arr[i].edad > mayor.edad) mayor = arr[i];
    return mayor;
}

int buscarPorNombre(Persona arr[], int n, string nombre) {
    for (int i = 0; i < n; i++)
        if (arr[i].nombre == nombre) return i;
    return -1;
}

string colorAString(Color c) {
    switch(c) {
        case Color::Rojo: return "Rojo";
        case Color::Verde: return "Verde";
        case Color::Azul: return "Azul";
        case Color::Amarillo: return "Amarillo";
        default: return "Desconocido";
    }
}

struct Medidas { double area, perimetro; };
Medidas calcular(Rectangulo r) {
    return {r.ancho * r.alto, 2 * (r.ancho + r.alto)};
}

int compararFechas(Fecha f1, Fecha f2) {
    if (f1.anio != f2.anio) return (f1.anio < f2.anio) ? -1 : 1;
    if (f1.mes != f2.mes) return (f1.mes < f2.mes) ? -1 : 1;
    if (f1.dia != f2.dia) return (f1.dia < f2.dia) ? -1 : 1;
    return 0;
}

int main() {
    Persona gente[] = {{"Ana",30}, {"Luis",45}, {"Eva",22}};
    cout << "masVieja: " << masVieja(gente, 3).nombre << endl;
    cout << "buscar Luis: " << buscarPorNombre(gente, 3, "Luis") << endl;
    cout << "color: " << colorAString(Color::Azul) << endl;
    Medidas m = calcular({5, 3});
    cout << "area: " << m.area << " perim: " << m.perimetro << endl;
    cout << "comparar: " << compararFechas({1,1,2025}, {1,6,2025}) << endl;
    return 0;
}
