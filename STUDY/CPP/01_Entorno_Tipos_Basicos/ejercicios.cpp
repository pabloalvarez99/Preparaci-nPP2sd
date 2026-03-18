// Ejercicios Mix - Entorno y Tipos Basicos
#include <iostream>
#include <string>
#include <climits>
using namespace std;

// Ejercicio 1 (basico): Retorna "Hola Mundo"
string holaMundo() {
    // TODO: retorna el string literal
    return "";
}

// Ejercicio 2 (basico): Retorna sizeof(bool)
int tamanoBool() {
    // TODO: usa sizeof
    return 0;
}

// Ejercicio 3 (intermedio): Retorna el char correspondiente al codigo ASCII
char asciiAChar(int codigo) {
    // TODO: haz cast de int a char
    return ' ';
}

// Ejercicio 4 (intermedio): Retorna true si el string esta vacio
bool estaVacio(string texto) {
    // TODO: usa .empty() o .length() == 0
    return false;
}

// Ejercicio 5 (avanzado): Retorna cuantos bytes ocupa un string en memoria
int bytesString(string texto) {
    // TODO: sizeof(string) da el tamano del objeto, no del contenido
    // usa sizeof(char) * texto.length() para el contenido
    return 0;
}

// Ejercicio 6 (avanzado): Retorna true si un int cabe en un short
bool cabeEnShort(int n) {
    // TODO: compara con SHRT_MIN y SHRT_MAX
    return false;
}

// Ejercicio 7 (extra): Retorna la cantidad de tipos primitivos que ocupan 1 byte
// (char, unsigned char, signed char, bool)
int tiposDeUnByte() {
    // TODO: cuenta cuales de esos sizeof == 1
    return 0;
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
