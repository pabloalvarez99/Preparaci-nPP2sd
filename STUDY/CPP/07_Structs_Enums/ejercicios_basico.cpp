// Ejercicios Basico - Structs y Enums
#include <iostream>
#include <string>
#include <cmath>
using namespace std;

struct Punto { double x, y; };
struct Persona { string nombre; int edad; };
struct Fecha { int dia, mes, anio; };
enum DiaSemana { Lunes, Martes, Miercoles, Jueves, Viernes, Sabado, Domingo };

// Ejercicio 1: Crea y retorna un Punto con las coordenadas dadas
Punto crearPunto(double x, double y) {
    // TODO: retornar un Punto con x e y
    return {0, 0};
}

// Ejercicio 2: Retorna la distancia entre dos puntos
double distancia(Punto a, Punto b) {
    // TODO: usa sqrt((bx-ax)^2 + (by-ay)^2)
    return 0.0;
}

// Ejercicio 3: Crea y retorna una Persona con nombre y edad
Persona crearPersona(string nombre, int edad) {
    // TODO: retornar Persona inicializada
    return {"", 0};
}

// Ejercicio 4: Retorna el nombre del dia (0=Lunes, 6=Domingo)
string nombreDia(DiaSemana d) {
    // TODO: usar switch para retornar el nombre en espanol
    return "";
}

// Ejercicio 5: Retorna true si la fecha es valida (dia 1-31, mes 1-12)
bool fechaValida(Fecha f) {
    // TODO: validar rangos basicos de dia y mes
    return false;
}

int main() {
    Punto p = crearPunto(3, 4);
    cout << "crearPunto(3,4): (" << p.x << "," << p.y << ")" << endl;
    cout << "distancia: " << distancia({0,0}, {3,4}) << endl;
    Persona per = crearPersona("Ana", 25);
    cout << "persona: " << per.nombre << " " << per.edad << endl;
    cout << "dia: " << nombreDia(Lunes) << endl;
    Fecha f = {15, 6, 2025};
    cout << "fechaValida: " << fechaValida(f) << endl;
    return 0;
}
