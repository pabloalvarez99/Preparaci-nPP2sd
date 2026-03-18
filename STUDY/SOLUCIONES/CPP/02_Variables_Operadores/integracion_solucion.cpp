// Solucion Integracion - Mini Conversor de Unidades
#include <iostream>
#include <string>
using namespace std;

double kmAMillas(double km) {
    const double KM_A_MI = 0.621371;
    return km * KM_A_MI;
}

double millasAKm(double millas) {
    const double MI_A_KM = 1.60934;
    return millas * MI_A_KM;
}

double celsiusAFahrenheit(double c) {
    return c * 9.0 / 5.0 + 32;
}

double fahrenheitACelsius(double f) {
    return (f - 32) * 5.0 / 9.0;
}

double kgALibras(double kg) {
    const double KG_A_LB = 2.20462;
    return kg * KG_A_LB;
}

double librasAKg(double lb) {
    const double KG_A_LB = 2.20462;
    return lb / KG_A_LB;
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
