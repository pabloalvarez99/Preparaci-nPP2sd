// Ejercicios Extra - Entorno y Tipos Basicos
#include <iostream>
#include <string>
#include <climits>
#include <bitset>
using namespace std;

// Ejercicio 1: Retorna la representacion binaria de un byte (8 bits) como string
string aBinario(unsigned char n) {
    // TODO: usa bitset<8> y .to_string()
    return "";
}

// Ejercicio 2: Retorna true si el sistema es little-endian
bool esLittleEndian() {
    // TODO: crea un int=1, mira el primer byte con puntero a char
    return false;
}

// Ejercicio 3: Retorna el numero de bits en un tipo int
int bitsEnInt() {
    // TODO: sizeof(int) * 8 o usa CHAR_BIT
    return 0;
}

// Ejercicio 4: Retorna el rango total de unsigned char (max - min + 1)
int rangoUnsignedChar() {
    // TODO: UCHAR_MAX - 0 + 1
    return 0;
}

int main() {
    cout << "42 en binario: " << aBinario(42) << endl;
    cout << "255 en binario: " << aBinario(255) << endl;
    cout << "es little-endian: " << esLittleEndian() << endl;
    cout << "bits en int: " << bitsEnInt() << endl;
    cout << "rango unsigned char: " << rangoUnsignedChar() << endl;
    return 0;
}
