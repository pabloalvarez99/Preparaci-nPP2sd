// Soluciones Extra - Arrays y Strings
#include <iostream>
#include <vector>
#include <string>
using namespace std;

vector<vector<int>> transponer(vector<vector<int>> &mat) {
    int filas = mat.size(), cols = mat[0].size();
    vector<vector<int>> resultado(cols, vector<int>(filas));
    for (int i = 0; i < filas; i++)
        for (int j = 0; j < cols; j++)
            resultado[j][i] = mat[i][j];
    return resultado;
}

int buscarPatron(string texto, string patron) {
    int n = texto.length(), m = patron.length();
    for (int i = 0; i <= n - m; i++) {
        int j = 0;
        while (j < m && texto[i + j] == patron[j]) j++;
        if (j == m) return i;
    }
    return -1;
}

string longestCommonPrefix(vector<string> &strs) {
    if (strs.empty()) return "";
    string prefijo = strs[0];
    for (int i = 1; i < (int)strs.size(); i++) {
        int j = 0;
        while (j < (int)prefijo.length() && j < (int)strs[i].length()
               && prefijo[j] == strs[i][j]) j++;
        prefijo = prefijo.substr(0, j);
    }
    return prefijo;
}

int miAtoi(string s) {
    int i = 0, signo = 1;
    long resultado = 0;
    while (i < (int)s.length() && s[i] == ' ') i++;
    if (i < (int)s.length() && (s[i] == '+' || s[i] == '-'))
        signo = (s[i++] == '-') ? -1 : 1;
    while (i < (int)s.length() && s[i] >= '0' && s[i] <= '9') {
        resultado = resultado * 10 + (s[i++] - '0');
        if (resultado * signo > 2147483647) return 2147483647;
        if (resultado * signo < -2147483648) return -2147483648;
    }
    return (int)(resultado * signo);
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
