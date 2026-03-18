// Ejercicios Extra - Clases y OOP
#include <iostream>
#include <cstring>
using namespace std;

// Ejercicio 1: RAII - Clase que maneja recurso automaticamente
class ArchivoRAII {
    string nombre;
    bool abierto;
public:
    // TODO: constructor abre archivo (simular con flag)
    ArchivoRAII(string n) : nombre(n), abierto(false) {}
    // TODO: destructor cierra archivo (imprimir mensaje)
    ~ArchivoRAII() {}
    // TODO: escribir(string) - solo si esta abierto
    void escribir(string texto) {}
    bool estaAbierto() const { return abierto; }
};

// Ejercicio 2: Rule of Five - Clase MiString
class MiString {
    char* data;
    int len;
public:
    // TODO: constructor desde const char*
    MiString(const char* s = "") : data(nullptr), len(0) {}
    // TODO: copy constructor (deep copy)
    MiString(const MiString& otro) : data(nullptr), len(0) {}
    // TODO: move constructor
    MiString(MiString&& otro) noexcept : data(nullptr), len(0) {}
    // TODO: copy assignment operator
    MiString& operator=(const MiString& otro) { return *this; }
    // TODO: move assignment operator
    MiString& operator=(MiString&& otro) noexcept { return *this; }
    ~MiString() { delete[] data; }
    int size() const { return len; }
    const char* c_str() const { return data ? data : ""; }
};

// Ejercicio 3: Builder pattern simple
class Pizza {
    string masa, salsa, topping;
public:
    // TODO: metodos builder que retornan referencia a this
    Pizza& conMasa(string m) { /* TODO */ return *this; }
    Pizza& conSalsa(string s) { /* TODO */ return *this; }
    Pizza& conTopping(string t) { /* TODO */ return *this; }
    void mostrar() const {
        cout << "Pizza: " << masa << ", " << salsa << ", " << topping << endl;
    }
};

int main() {
    { ArchivoRAII f("test.txt"); f.escribir("hola"); }
    cout << "archivo cerrado automaticamente" << endl;
    MiString s1("Hola");
    MiString s2 = s1;
    cout << "s1: " << s1.c_str() << " s2: " << s2.c_str() << endl;
    MiString s3 = move(s1);
    cout << "s3: " << s3.c_str() << " s1 size: " << s1.size() << endl;
    Pizza().conMasa("fina").conSalsa("tomate").conTopping("queso").mostrar();
    return 0;
}
