// Solucion Mix - Entorno y Tipos Basicos
#include <iostream>
#include <string>
#include <climits>
using namespace std;

string holaMundo() {
    return "Hola Mundo";
}

int tamanoBool() {
    return sizeof(bool);
}

char asciiAChar(int codigo) {
    return static_cast<char>(codigo);
}

bool estaVacio(string texto) {
    return texto.empty();
}

int bytesString(string texto) {
    return sizeof(char) * texto.length();
}

bool cabeEnShort(int n) {
    return n >= SHRT_MIN && n <= SHRT_MAX;
}

int tiposDeUnByte() {
    int cuenta = 0;
    if (sizeof(char) == 1) cuenta++;
    if (sizeof(unsigned char) == 1) cuenta++;
    if (sizeof(signed char) == 1) cuenta++;
    if (sizeof(bool) == 1) cuenta++;
    return cuenta;
}

int main() {
    cout << holaMundo() << endl;
    cout << "sizeof bool: " << tamanoBool() << endl;
    cout << "ASCII 65: " << asciiAChar(65) << endl;
    cout << "'' vacio: " << estaVacio("") << endl;
    cout << "'hi' vacio: " << estaVacio("hi") << endl;
    cout << "bytes 'hola': " << bytesString("hola") << endl;
    cout << "100 cabe en short: " << cabeEnShort(100) << endl;
    cout << "99999 cabe en short: " << cabeEnShort(99999) << endl;
    cout << "tipos de 1 byte: " << tiposDeUnByte() << endl;
    return 0;
}
