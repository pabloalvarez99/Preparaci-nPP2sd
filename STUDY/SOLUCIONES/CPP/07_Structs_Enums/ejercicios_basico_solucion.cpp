// Solucion Basico - Structs y Enums
#include <iostream>
#include <string>
#include <cmath>
using namespace std;

struct Punto { double x, y; };
struct Persona { string nombre; int edad; };
struct Fecha { int dia, mes, anio; };
enum DiaSemana { Lunes, Martes, Miercoles, Jueves, Viernes, Sabado, Domingo };

Punto crearPunto(double x, double y) {
    return {x, y};
}

double distancia(Punto a, Punto b) {
    return sqrt((b.x-a.x)*(b.x-a.x) + (b.y-a.y)*(b.y-a.y));
}

Persona crearPersona(string nombre, int edad) {
    return {nombre, edad};
}

string nombreDia(DiaSemana d) {
    switch(d) {
        case Lunes: return "Lunes";
        case Martes: return "Martes";
        case Miercoles: return "Miercoles";
        case Jueves: return "Jueves";
        case Viernes: return "Viernes";
        case Sabado: return "Sabado";
        case Domingo: return "Domingo";
        default: return "Desconocido";
    }
}

bool fechaValida(Fecha f) {
    return f.dia >= 1 && f.dia <= 31 && f.mes >= 1 && f.mes <= 12;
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
