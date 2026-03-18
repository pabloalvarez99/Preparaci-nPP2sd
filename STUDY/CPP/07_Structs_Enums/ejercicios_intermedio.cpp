// Ejercicios Intermedio - Structs y Enums
#include <iostream>
#include <string>
using namespace std;

struct Persona { string nombre; int edad; };
struct Rectangulo { double ancho, alto; };
struct Fecha { int dia, mes, anio; };
enum class Color { Rojo, Verde, Azul, Amarillo };

// Ejercicio 1: Retorna la persona mas vieja del array
Persona masVieja(Persona arr[], int n) {
    // TODO: recorrer array y encontrar la de mayor edad
    return {"", 0};
}

// Ejercicio 2: Retorna indice de persona con ese nombre, -1 si no existe
int buscarPorNombre(Persona arr[], int n, string nombre) {
    // TODO: busqueda lineal por nombre
    return -1;
}

// Ejercicio 3: Retorna el nombre del color como string
string colorAString(Color c) {
    // TODO: switch sobre enum class Color
    return "";
}

// Ejercicio 4: Retorna el area y perimetro en un struct
struct Medidas { double area, perimetro; };
Medidas calcular(Rectangulo r) {
    // TODO: area = ancho*alto, perimetro = 2*(ancho+alto)
    return {0, 0};
}

// Ejercicio 5: Retorna -1 si f1<f2, 0 si iguales, 1 si f1>f2
int compararFechas(Fecha f1, Fecha f2) {
    // TODO: comparar anio, luego mes, luego dia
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
