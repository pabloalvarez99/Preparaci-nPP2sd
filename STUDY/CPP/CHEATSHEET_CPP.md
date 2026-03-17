# Cheatsheet C++ — Sintaxis para los ejercicios

Referencia rápida de la sintaxis que necesitas para resolver los ejercicios. Todo en un solo lugar.

---

## 1. Estructura básica de un programa

```cpp
#include <iostream>   // para cout y cin

int main() {
    // tu código aquí
    return 0;         // 0 = programa terminó bien
}
```

**Compilar y ejecutar (terminal):**
```bash
g++ -std=c++17 -o Ejercicio01 Ejercicio01_HolaMundo.cpp
./Ejercicio01          # Linux/Mac
Ejercicio01.exe        # Windows
```

---

## 2. Imprimir y leer (entrada/salida)

```cpp
#include <iostream>
#include <string>      // para std::string
#include <iomanip>     // para setprecision, setw

// Imprimir
std::cout << "Texto";
std::cout << variable;
std::cout << "Valor: " << x << std::endl;   // endl = nueva línea
std::cout << "O con \\n\n";                  // \n también cambia de línea

// Varias cosas en una línea
std::cout << "a=" << a << " b=" << b << std::endl;

// Formato numérico (decimales)
double x = 3.14159;
std::cout << std::fixed << std::setprecision(2) << x;   // 3.14

// Ancho fijo
std::cout << std::setw(5) << 42;

// Leer
int n;
std::cin >> n;           // lee un número (se para en espacio o Enter)

std::string nombre;
std::cin >> nombre;      // lee una sola palabra
std::getline(std::cin, nombre);   // lee toda la línea (incluye espacios)

// Si usas cin >> antes de getline, puede quedar el Enter en el buffer:
std::cin.ignore();       // descarta un carácter (el Enter)
std::getline(std::cin, nombre);
```

---

## 3. Variables y tipos

```cpp
// Tipos básicos
int    edad = 20;
double precio = 19.99;
char   letra = 'A';
bool   activo = true;    // true o false (se imprimen como 1 y 0)

// Constantes
const double PI = 3.14159265359;
const int MAX = 100;

// Declarar sin valor (contiene “basura” hasta que asignes)
int x;
x = 5;

// Tamaño en bytes (útil para ejercicios de tipos)
sizeof(int);    // ej. 4
sizeof(double);
```

---

## 4. Operadores

**Aritméticos:** `+` `-` `*` `/` `%` (resto de división entera)

```cpp
int a = 10, b = 3;
a + b;   // 13
a - b;   // 7
a * b;   // 30
a / b;   // 3   (división ENTERA si ambos son int)
a % b;   // 1   (solo para enteros)

double x = 10.0, y = 3.0;
x / y;   // 3.333... (división real)
```

**Asignación:** `=` `+=` `-=` `*=` `/=` `%=`

```cpp
int n = 5;
n += 3;   // n = 8
n -= 1;   // n = 7
```

**Incremento / decremento:**
```cpp
int i = 5;
i++;      // i pasa a 6; la expresión i++ devuelve el valor ANTES (5)
++i;      // i pasa a 7; la expresión ++i devuelve el valor DESPUÉS (7)
i--;      // decrementa
--i;
```

**Comparación:** `==` `!=` `<` `>` `<=` `>=`

**Lógicos:** `&&` (y), `||` (o), `!` (no)

```cpp
if (a > 0 && b > 0) { }    // ambos positivos
if (a > 0 || b > 0) { }    // al menos uno positivo
if (!(a > 0)) { }          // a no es positivo
```

**Ternario (if en una línea):**
```cpp
int mayor = (a > b) ? a : b;
std::string tipo = (edad >= 18) ? "adulto" : "menor";
```

**Conversión de tipos (casting):**
```cpp
double d = 9.7;
int i = static_cast<int>(d);   // i = 9 (trunca)

int a = 5, b = 2;
double r = static_cast<double>(a) / b;   // r = 2.5

char c = 'A';
int codigo = static_cast<int>(c);   // 65 (ASCII)
```

---

## 5. Condicionales (if / switch)

```cpp
// if - else if - else
if (condicion) {
    // se ejecuta si condicion es true
} else if (otra_condicion) {
    // opcional
} else {
    // si ninguna se cumple
}

// Ejemplo
if (edad < 18)
    std::cout << "Menor";
else if (edad >= 65)
    std::cout << "Adulto mayor";
else
    std::cout << "Adulto";

// switch (solo para valores enteros o char)
switch (opcion) {
    case 1:
        std::cout << "Opcion 1";
        break;      // ¡importante! si no pones break, sigue al siguiente case
    case 2:
        std::cout << "Opcion 2";
        break;
    default:
        std::cout << "Invalido";
        break;
}
```

---

## 6. Bucles (for / while / do-while)

```cpp
// for (inicio; condición; paso)
for (int i = 0; i < 10; i++) {
    std::cout << i << " ";
}

for (int i = 10; i >= 1; i--) {
    std::cout << i << " ";   // cuenta regresiva
}

// while (mientras se cumpla la condición)
while (std::cin >> n && n != 0) {
    suma += n;
}

// do-while (al menos una vez)
do {
    std::cout << "Escribe 1-10: ";
    std::cin >> n;
} while (n < 1 || n > 10);

// Salir antes de tiempo
break;     // sale del for/while/switch
continue;  // salta a la siguiente iteración del bucle
```

---

## 7. Funciones

```cpp
// Declarar: tipo nombre(tipo1 param1, tipo2 param2);

// Función que devuelve un valor
int suma(int a, int b) {
    return a + b;
}

double promedio(int arr[], int tam) {
    int s = 0;
    for (int i = 0; i < tam; i++) s += arr[i];
    return static_cast<double>(s) / tam;
}

// Función que no devuelve nada
void saludar() {
    std::cout << "Hola\n";
}

// Paso por REFERENCIA (la función puede modificar el original)
void intercambiar(int& x, int& y) {
    int temp = x;
    x = y;
    y = temp;
}

// Pasar array (siempre “por referencia”; el tamaño se pasa aparte)
void duplicar(int arr[], int tam) {
    for (int i = 0; i < tam; i++)
        arr[i] *= 2;
}

// Llamadas
int r = suma(3, 5);      // r = 8
saludar();
intercambiar(a, b);
duplicar(datos, 5);
```

---

## 8. Arrays (tablas fijas)

```cpp
// Declarar e inicializar
int arr[5];                    // 5 enteros (basura)
int arr[5] = {10, 20, 30, 40, 50};
int arr[] = {1, 2, 3};         // tamaño 3

// Acceder
arr[0] = 100;    // primer elemento
arr[4] = 99;     // último si tamaño 5

// Recorrer
for (int i = 0; i < 5; i++) {
    std::cout << arr[i] << " ";
}

// Pasar a función
void f(int arr[], int tam) {
    for (int i = 0; i < tam; i++) { ... }
}
int datos[10];
f(datos, 10);
```

---

## 9. std::string

```cpp
#include <string>

std::string s = "hola";
std::string t = " mundo";
std::string u = s + t;      // "hola mundo"

s.size();       // o s.length()  -> número de caracteres
s.empty();      // true si está vacío
s.clear();      // deja s vacío

s[0];           // primer carácter
s.substr(0, 4); // desde posición 0, 4 caracteres -> "hola"
s.find("mun");  // posición donde aparece (o std::string::npos si no)

// Invertir (con iteradores)
std::string inv(s.rbegin(), s.rend());

// Comparar
if (s == t) { }
if (s != t) { }
```

---

## 10. std::vector (lista dinámica)

```cpp
#include <vector>

std::vector<int> v;           // vacío
std::vector<int> v = {10, 20, 30};

v.push_back(40);              // añadir al final
v.size();                     // cantidad de elementos
v[0]; v.front();              // primer elemento
v[v.size()-1]; v.back();      // último

// Recorrer por índice
for (size_t i = 0; i < v.size(); i++)
    std::cout << v[i];

// Recorrer por valor (copia)
for (int x : v)
    std::cout << x;

// Recorrer por referencia (sin copiar)
for (const int& x : v)
    std::cout << x;

// Ordenar (ascendente)
#include <algorithm>
std::sort(v.begin(), v.end());

// Ordenar descendente
std::sort(v.begin(), v.end(), std::greater<int>());
```

---

## 11. Punteros

```cpp
int x = 42;
int* p = &x;       // p apunta a x (& = dirección de)

*p = 100;          // *p = valor apuntado; ahora x = 100
std::cout << *p;   // 100

// Puntero nulo (no apunta a nada)
int* q = nullptr;
if (q != nullptr) {
    std::cout << *q;   // solo usar *q si no es nullptr
}

// Punteros y arrays
int arr[5] = {1, 2, 3, 4, 5};
int* p = arr;      // p apunta a arr[0]
*(p + 2);          // igual que arr[2]
p[2];              // igual que arr[2]
```

**Puntero a struct/clase:**
```cpp
struct Punto { double x; double y; };
Punto p = {3.0, 4.0};
Punto* ptr = &p;
ptr->x = 5.0;      // (*ptr).x es lo mismo
std::cout << ptr->y;
```

**Const y punteros:**
```cpp
const int* p1 = &x;   // no se puede hacer *p1 = 5; sí p1 = &otro;
int* const p2 = &x;   // no se puede p2 = &otro; sí *p2 = 5;
```

---

## 12. Referencias

```cpp
int a = 10;
int& ref = a;      // ref es un “alias” de a
ref = 20;          // ahora a = 20

// En funciones (evita copiar y permite modificar)
void duplicar(int& n) { n *= 2; }
duplicar(a);       // a pasa a 40
```

---

## 13. Memoria dinámica (new / delete)

```cpp
// Un solo valor
int* p = new int(7);
std::cout << *p;
delete p;
p = nullptr;

// Array de tamaño variable
int n;
std::cin >> n;
int* arr = new int[n];
for (int i = 0; i < n; i++)
    std::cin >> arr[i];
// ... usar arr ...
delete[] arr;      // [] para arrays
arr = nullptr;
```

---

## 14. Clases (estructura básica)

```cpp
class MiClase {
private:
    int valor;           // solo accesible desde dentro
    std::string nombre;

public:
    // Constructor (mismo nombre que la clase)
    MiClase() : valor(0), nombre("") { }
    MiClase(int v, const std::string& n) : valor(v), nombre(n) { }

    // Getters y setters
    int getValor() const { return valor; }
    void setValor(int v) { valor = v; }
    std::string getNombre() const { return nombre; }

    // Métodos
    void incrementar() { valor++; }
    double calcular() const { return valor * 2.0; }

    // Destructor (liberar recursos)
    ~MiClase() { /* delete[] si hay new */ }
};

// Usar
MiClase obj;
MiClase obj2(5, "test");
obj.setValor(10);
std::cout << obj.getValor();
```

---

## 15. this y encadenamiento

```cpp
class Contador {
    int valor;
public:
    Contador& sumar(int n) {
        valor += n;
        return *this;   // devuelve el propio objeto
    }
};
// Uso: c.sumar(5).sumar(3);
```

---

## 16. Función amiga (friend)

```cpp
class Secreto {
    int x;
public:
    Secreto(int n) : x(n) { }
    friend void mostrar(const Secreto& s);
};
void mostrar(const Secreto& s) {
    std::cout << s.x;   // puede acceder a private
}
```

---

## 17. static (miembro compartido)

```cpp
class Contador {
    static int total;   // una sola copia para todos los objetos
public:
    Contador() { total++; }
    ~Contador() { total--; }
    static int getTotal() { return total; }
};
int Contador::total = 0;   // definir fuera de la clase
```

---

## 18. Herencia

```cpp
class Base {
protected:
    int id;
public:
    Base(int i) : id(i) { }
};

class Derivada : public Base {
    std::string nombre;
public:
    Derivada(int i, const std::string& n) : Base(i), nombre(n) { }
};
```

---

## 19. Polimorfismo (virtual / override)

```cpp
class Animal {
public:
    virtual void hablar() const {
        std::cout << "Sonido\n";
    }
    virtual ~Animal() { }   // destructor virtual si hay herencia
};

class Perro : public Animal {
public:
    void hablar() const override {
        std::cout << "Guau!\n";
    }
};

// Uso con puntero a base
Animal* a = new Perro();
a->hablar();   // imprime "Guau!" gracias a virtual
delete a;
```

---

## 20. Clase abstracta (método virtual puro)

```cpp
class Figura {
public:
    virtual double area() const = 0;    // = 0 significa "puro"
    virtual ~Figura() { }
};
// No se pueden crear objetos: Figura f;  // error
// Solo punteros a clases derivadas que implementen area()
```

---

## 21. override y final

```cpp
class Derivada : public Base {
public:
    void f() override { }   // asegura que estás sobreescribiendo un virtual
};

class Final : public Derivada {
public:
    void f() override final { }   // nadie puede volver a override f
};
```

---

## 22. Imprimir objetos (operator<<)

```cpp
class Punto {
    double x, y;
public:
    // ...
    friend std::ostream& operator<<(std::ostream& os, const Punto& p) {
        os << "(" << p.x << ", " << p.y << ")";
        return os;
    }
};
// Uso: std::cout << p;
```

---

## 23. Constructor de copia

```cpp
class Vec {
    int* datos;
    int tam;
public:
    Vec(const Vec& otro) {
        tam = otro.tam;
        datos = new int[tam];
        for (int i = 0; i < tam; i++)
            datos[i] = otro.datos[i];
    }
    ~Vec() { delete[] datos; }
};
```

---

## Resumen de includes útiles

```cpp
#include <iostream>   // cout, cin
#include <string>     // std::string
#include <vector>     // std::vector
#include <algorithm>  // std::sort
#include <iomanip>    // setprecision, setw
#include <cmath>      // sqrt, pow (si hace falta)
```

Usa este cheatsheet junto con las instrucciones de cada ejercicio. Si algo no compila, revisa que los tipos y la sintaxis coincidan con estos ejemplos.
