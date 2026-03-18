// ============================================
// EJERCICIOS EXTRA - GENERICS
// ============================================

/**
 * Implementa una clase Queue<T> generica con enqueue, dequeue, peek, size.
 */
class Queue<T> {
    private items: T[] = [];

    enqueue(item: T): void {
        // TODO
    }

    dequeue(): T | undefined {
        // TODO
        return undefined;
    }

    peek(): T | undefined {
        // TODO
        return undefined;
    }

    size(): number {
        // TODO
        return 0;
    }
}

/**
 * Implementa una funcion pipe que encadena funciones genericas.
 * pipe(f, g)(x) equivale a g(f(x)).
 */
function pipe<A, B, C>(f: (a: A) => B, g: (b: B) => C): (a: A) => C {
    // TODO: retorna funcion compuesta
    return (a: A) => g(f(a));
}

/**
 * Crea un "builder" generico que permite encadenar setters.
 * builder<{name: string, age: number}>().set("name", "Ana").set("age", 25).build()
 */
class Builder<T extends Record<string, any>> {
    private obj: Partial<T> = {};

    set<K extends keyof T>(key: K, value: T[K]): this {
        // TODO
        return this;
    }

    build(): T {
        // TODO: retorna el objeto construido
        return this.obj as T;
    }
}

/**
 * Implementa una funcion reduce generica.
 */
function miReduce<T, U>(arr: T[], fn: (acc: U, item: T) => U, inicial: U): U {
    // TODO: acumula con fn
    return inicial;
}

/**
 * Implementa una clase EventEmitter<T> tipada.
 * on(evento, callback), emit(evento, datos), off(evento, callback).
 */
class EventEmitter<T extends Record<string, any>> {
    private listeners: Partial<{ [K in keyof T]: Array<(data: T[K]) => void> }> = {};

    on<K extends keyof T>(evento: K, callback: (data: T[K]) => void): void {
        // TODO
    }

    emit<K extends keyof T>(evento: K, data: T[K]): void {
        // TODO
    }

    off<K extends keyof T>(evento: K, callback: (data: T[K]) => void): void {
        // TODO
    }
}

// Pruebas
const q = new Queue<string>();
q.enqueue("a");
q.enqueue("b");
console.log(q.dequeue()); // "a"

const doble = (x: number) => x * 2;
const aString = (x: number) => `Valor: ${x}`;
const doblarYMostrar = pipe(doble, aString);
console.log(doblarYMostrar(5)); // "Valor: 10"
