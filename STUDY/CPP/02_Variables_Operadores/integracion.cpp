// Integracion - Mini Conversor de Unidades
// Usa variables, constantes y operadores para convertir unidades
#include <iostream>
#include <string>
using namespace std;

// Convierte kilometros a millas (1 km = 0.621371 mi)
double kmAMillas(double km) {
    // TODO: multiplica por la constante de conversion
    return 0.0;
}

// Convierte millas a kilometros
double millasAKm(double millas) {
    // TODO: divide por la constante o multiplica por 1.60934
    return 0.0;
}

// Convierte Celsius a Fahrenheit
double celsiusAFahrenheit(double c) {
    // TODO: F = C * 9.0/5.0 + 32
    return 0.0;
}

// Convierte Fahrenheit a Celsius
double fahrenheitACelsius(double f) {
    // TODO: C = (F - 32) * 5.0/9.0
    return 0.0;
}

// Convierte kilogramos a libras (1 kg = 2.20462 lb)
double kgALibras(double kg) {
    // TODO: multiplica por la constante
    return 0.0;
}

// Convierte libras a kilogramos
double librasAKg(double lb) {
    // TODO: divide por 2.20462
    return 0.0;
}

int main() {
    cout << "=== Conversor de Unidades ===" << endl;
    cout << "10 km = " << kmAMillas(10) << " mi" << endl;
    cout << "5 mi = " << millasAKm(5) << " km" << endl;
    cout << "100 C = " << celsiusAFahrenheit(100) << " F" << endl;
    cout << "212 F = " << fahrenheitACelsius(212) << " C" << endl;
    cout << "75 kg = " << kgALibras(75) << " lb" << endl;
    cout << "150 lb = " << librasAKg(150) << " kg" << endl;
    return 0;
}
