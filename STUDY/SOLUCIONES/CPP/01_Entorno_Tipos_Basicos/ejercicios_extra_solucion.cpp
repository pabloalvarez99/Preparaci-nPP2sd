// Solucion Extra - Entorno y Tipos Basicos
#include <iostream>
#include <string>
#include <climits>
#include <bitset>
using namespace std;

string aBinario(unsigned char n) {
    return bitset<8>(n).to_string();
}

bool esLittleEndian() {
    int num = 1;
    char* ptr = reinterpret_cast<char*>(&num);
    return *ptr == 1;
}

int bitsEnInt() {
    return sizeof(int) * CHAR_BIT;
}

int rangoUnsignedChar() {
    return UCHAR_MAX - 0 + 1;
}

int main() {
    cout << "42 en binario: " << aBinario(42) << endl;
    cout << "255 en binario: " << aBinario(255) << endl;
    cout << "es little-endian: " << esLittleEndian() << endl;
    cout << "bits en int: " << bitsEnInt() << endl;
    cout << "rango unsigned char: " << rangoUnsignedChar() << endl;
    return 0;
}
