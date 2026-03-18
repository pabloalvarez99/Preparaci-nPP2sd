// Ejercicios Avanzado - Templates y STL
#include <iostream>
#include <vector>
#include <string>
#include <algorithm>
#include <numeric>
#include <queue>
using namespace std;

// Ejercicio 1: Template imprimir generico, con especializacion para string
template<typename T>
string formatear(T val) {
    // TODO: retornar to_string(val)
    return "";
}
// TODO: Especializacion para string que retorne entre comillas: "valor"
// template<> string formatear<string>(string val) { ... }

// Ejercicio 2: Template con dos tipos diferentes - Pair custom
template<typename K, typename V>
struct Par {
    K clave;
    V valor;
    Par(K k, V v) : clave(k), valor(v) {}
    // TODO: metodo toString() que retorne "clave: valor"
    string toString() { return ""; }
};

// Ejercicio 3: Ordenar vector con comparator custom (por valor absoluto)
vector<int> ordenarPorAbsoluto(vector<int> v) {
    // TODO: usar sort con lambda comparator por abs()
    return v;
}

// Ejercicio 4: Priority queue con comparator custom (menor primero)
int extraerMenor(vector<int> &nums) {
    // TODO: crear priority_queue<int, vector<int>, greater<int>>, insertar todos, retornar top
    return 0;
}

// Ejercicio 5: Pipeline transform + accumulate (sumar cuadrados)
int sumaCuadrados(vector<int> &v) {
    // TODO: transform para crear vector de cuadrados, luego accumulate para sumar
    return 0;
}

int main() {
    cout << "formatear(42): " << formatear(42) << endl;
    cout << "formatear(3.14): " << formatear(3.14) << endl;
    // cout << "formatear(hola): " << formatear(string("hola")) << endl;

    Par<string, int> p("edad", 25);
    cout << "par: " << p.toString() << endl;

    vector<int> v = {3, -7, 2, -1, 5};
    auto ord = ordenarPorAbsoluto(v);
    cout << "por absoluto: ";
    for (int x : ord) cout << x << " ";
    cout << endl;

    vector<int> nums = {5, 2, 8, 1, 9};
    cout << "menor: " << extraerMenor(nums) << endl;

    vector<int> datos = {1, 2, 3, 4};
    cout << "suma cuadrados: " << sumaCuadrados(datos) << endl;
    return 0;
}
