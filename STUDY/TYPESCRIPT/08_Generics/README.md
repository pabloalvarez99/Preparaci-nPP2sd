# 08 - Generics (Genericos)

## Descripcion
Los genericos permiten crear componentes reutilizables que funcionan con multiples tipos manteniendo la seguridad de tipos. En este tema aprenderemos funciones genericas, clases genericas, interfaces genericas, restricciones y patrones de utilidad.

## Conceptos Clave

### Funcion generica basica
```typescript
function identidad<T>(valor: T): T {
  return valor;
}

const num = identidad<number>(42);   // tipo: number
const str = identidad("hola");       // tipo inferido: string
```

### Clase generica
```typescript
class Caja<T> {
  private contenido: T;

  constructor(valor: T) {
    this.contenido = valor;
  }

  obtener(): T {
    return this.contenido;
  }
}

const cajaNum = new Caja<number>(42);
const cajaStr = new Caja("texto");
```

### Interfaz generica
```typescript
interface Repositorio<T> {
  obtener(id: number): T;
  guardar(item: T): void;
  listar(): T[];
}
```

### Restricciones con extends
```typescript
interface ConId {
  id: number;
}

function buscarPorId<T extends ConId>(items: T[], id: number): T | undefined {
  return items.find(item => item.id === id);
}
```

### keyof y acceso a propiedades
```typescript
function obtenerPropiedad<T, K extends keyof T>(obj: T, clave: K): T[K] {
  return obj[clave];
}
```

### Tipo por defecto
```typescript
interface Respuesta<T = string> {
  datos: T;
  exito: boolean;
}

const resp: Respuesta = { datos: "ok", exito: true };  // T es string por defecto
```

## Archivos de Ejercicios

| Archivo | Nivel | Descripcion |
|---|---|---|
| `ejercicios.ts` | General | Funciones y clases genericas fundamentales |
| `ejercicios_basico.ts` | Basico | Funciones genericas simples |
| `ejercicios_intermedio.ts` | Intermedio | Clases genericas, restricciones |
| `ejercicios_avanzado.ts` | Avanzado | Patrones avanzados, keyof, mapped types |
| `ejercicios_extra.ts` | Extra | Utilidades genericas, patrones complejos |
| `integracion.ts` | Integracion | Sistema completo usando genericos |
