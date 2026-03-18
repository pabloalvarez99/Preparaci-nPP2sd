// Ejercicios Extra - Arrays y Strings
#include <iostream>
#include <vector>
#include <string>
using namespace std;

// Ejercicio 1: Transponer una matriz NxM representada como vector de vectores
vector<vector<int>> transponer(vector<vector<int>> &mat) {
    // TODO: filas se convierten en columnas y viceversa
    return {};
}

// Ejercicio 2: Busqueda de patron naive - retorna indice de primera ocurrencia o -1
int buscarPatron(string texto, string patron) {
    // TODO: implementar sin usar find()
    return -1;
}

// Ejercicio 3: Longest common prefix de un vector de strings
string longestCommonPrefix(vector<string> &strs) {
    // TODO: retorna el prefijo comun mas largo
    return "";
}

// Ejercicio 4: Convierte string a entero (atoi manual)
// Manejar: espacios iniciales, signo +/-, caracteres no numericos
int miAtoi(string s) {
    // TODO: implementar conversion manual
    return 0;
}

int main() {
    vector<vector<int>> mat = {{1,2,3},{4,5,6}};
    auto t = transponer(mat);
    cout << "transponer 2x3 -> 3x2:" << endl;
    for (auto &fila : t) {
        for (int x : fila) cout << x << " ";
        cout << endl;
    }

    cout << "buscarPatron(\"hola mundo\",\"mundo\"): "
         << buscarPatron("hola mundo", "mundo") << endl;

    vector<string> strs = {"flower", "flow", "flight"};
    cout << "longestCommonPrefix: " << longestCommonPrefix(strs) << endl;

    cout << "miAtoi(\"  -42abc\"): " << miAtoi("  -42abc") << endl;
    return 0;
}
