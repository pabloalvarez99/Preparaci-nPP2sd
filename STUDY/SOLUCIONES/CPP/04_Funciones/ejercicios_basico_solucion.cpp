// Soluciones Basico - Funciones
#include <iostream>
using namespace std;

int cuadrado(int n) {
    return n * n;
}

int absoluto(int n) {
    return (n < 0) ? -n : n;
}

int maxDeTres(int a, int b, int c) {
    if (a >= b && a >= c) return a;
    if (b >= a && b >= c) return b;
    return c;
}

void intercambiar(int &a, int &b) {
    int temp = a;
    a = b;
    b = temp;
}

bool esVocal(char c) {
    c = tolower(c);
    return (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u');
}

int main() {
    cout << "cuadrado(5): " << cuadrado(5) << endl;
    cout << "absoluto(-7): " << absoluto(-7) << endl;
    cout << "maxDeTres(3,9,5): " << maxDeTres(3, 9, 5) << endl;

    int x = 10, y = 20;
    intercambiar(x, y);
    cout << "intercambiar(10,20): x=" << x << " y=" << y << endl;

    cout << "esVocal('a'): " << esVocal('a') << endl;
    cout << "esVocal('z'): " << esVocal('z') << endl;
    return 0;
}
