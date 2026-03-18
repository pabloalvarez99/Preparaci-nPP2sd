// Solucion Extra - Clases y OOP
#include <iostream>
#include <cstring>
using namespace std;

class ArchivoRAII {
    string nombre;
    bool abierto;
public:
    ArchivoRAII(string n) : nombre(n), abierto(true) {
        cout << "Abriendo " << nombre << endl;
    }
    ~ArchivoRAII() {
        if (abierto) { abierto = false; cout << "Cerrando " << nombre << endl; }
    }
    void escribir(string texto) {
        if (abierto) cout << "Escribiendo: " << texto << endl;
    }
    bool estaAbierto() const { return abierto; }
};

class MiString {
    char* data;
    int len;
public:
    MiString(const char* s = "") : len(strlen(s)), data(new char[strlen(s)+1]) {
        strcpy(data, s);
    }
    MiString(const MiString& otro) : len(otro.len), data(new char[otro.len+1]) {
        strcpy(data, otro.data);
    }
    MiString(MiString&& otro) noexcept : data(otro.data), len(otro.len) {
        otro.data = nullptr; otro.len = 0;
    }
    MiString& operator=(const MiString& otro) {
        if (this != &otro) {
            delete[] data;
            len = otro.len; data = new char[len+1]; strcpy(data, otro.data);
        }
        return *this;
    }
    MiString& operator=(MiString&& otro) noexcept {
        if (this != &otro) {
            delete[] data;
            data = otro.data; len = otro.len;
            otro.data = nullptr; otro.len = 0;
        }
        return *this;
    }
    ~MiString() { delete[] data; }
    int size() const { return len; }
    const char* c_str() const { return data ? data : ""; }
};

class Pizza {
    string masa, salsa, topping;
public:
    Pizza& conMasa(string m) { masa = m; return *this; }
    Pizza& conSalsa(string s) { salsa = s; return *this; }
    Pizza& conTopping(string t) { topping = t; return *this; }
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
