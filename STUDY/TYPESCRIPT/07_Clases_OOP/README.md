# 07 - Clases y Programacion Orientada a Objetos (OOP)

## Descripcion
En este tema aprenderemos a utilizar clases en TypeScript, incluyendo constructores, modificadores de acceso, herencia, clases abstractas, miembros estaticos y como implementar interfaces.

## Conceptos Clave

### Clase basica con constructor
```typescript
class Persona {
  public nombre: string;
  private edad: number;

  constructor(nombre: string, edad: number) {
    this.nombre = nombre;
    this.edad = edad;
  }

  public saludar(): string {
    return `Hola, soy ${this.nombre}`;
  }
}
```

### Modificadores de acceso
- `public` - accesible desde cualquier lugar (por defecto)
- `private` - solo accesible dentro de la propia clase
- `protected` - accesible dentro de la clase y sus subclases

### Getters y Setters
```typescript
class Producto {
  private _precio: number;

  get precio(): number {
    return this._precio;
  }

  set precio(valor: number) {
    if (valor < 0) throw new Error("Precio no puede ser negativo");
    this._precio = valor;
  }
}
```

### Herencia
```typescript
class Animal {
  constructor(public nombre: string) {}
  moverse(): string { return `${this.nombre} se mueve`; }
}

class Perro extends Animal {
  ladrar(): string { return "Guau!"; }
}
```

### Clases abstractas
```typescript
abstract class Figura {
  abstract area(): number;
  abstract perimetro(): number;

  descripcion(): string {
    return `Figura con area ${this.area()}`;
  }
}
```

### Miembros estaticos
```typescript
class Contador {
  static instancias: number = 0;

  constructor() {
    Contador.instancias++;
  }

  static obtenerTotal(): number {
    return Contador.instancias;
  }
}
```

### Implementar interfaces
```typescript
interface Serializable {
  serializar(): string;
  deserializar(datos: string): void;
}

class Usuario implements Serializable {
  serializar(): string { /* ... */ }
  deserializar(datos: string): void { /* ... */ }
}
```

## Archivos de Ejercicios

| Archivo | Nivel | Descripcion |
|---|---|---|
| `ejercicios.ts` | General | Clases con constructores y metodos |
| `ejercicios_basico.ts` | Basico | Clases simples, propiedades, constructores |
| `ejercicios_intermedio.ts` | Intermedio | Herencia, getters/setters, modificadores |
| `ejercicios_avanzado.ts` | Avanzado | Clases abstractas, patron de diseno |
| `ejercicios_extra.ts` | Extra | Miembros estaticos, implements, mixins |
| `integracion.ts` | Integracion | Sistema completo combinando todos los conceptos |
