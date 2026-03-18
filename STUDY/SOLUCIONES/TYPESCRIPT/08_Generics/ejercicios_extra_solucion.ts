// ============================================
// EJERCICIOS EXTRA - GENERICS - SOLUCION
// ============================================

/**
 * Implementa una clase Queue<T> generica con enqueue, dequeue, peek, size.
 */
class Queue<T> {
    private items: T[] = [];

    enqueue(item: T): void {
        this.items.push(item);
    }

    dequeue(): T | undefined {
        return this.items.shift();
    }

    peek(): T | undefined {
        return this.items[0];
    }

    size(): number {
        return this.items.length;
    }
}

/**
 * Implementa una funcion pipe que encadena funciones genericas.
 * pipe(f, g)(x) equivale a g(f(x)).
 */
function pipe<A, B, C>(f: (a: A) => B, g: (b: B) => C): (a: A) => C {
    return (a: A) => g(f(a));
}

/**
 * Crea un "builder" generico que permite encadenar setters.
 */
class Builder<T extends Record<string, any>> {
    private obj: Partial<T> = {};

    set<K extends keyof T>(key: K, value: T[K]): this {
        this.obj[key] = value;
        return this;
    }

    build(): T {
        return this.obj as T;
    }
}

/**
 * Implementa una funcion reduce generica.
 */
function miReduce<T, U>(arr: T[], fn: (acc: U, item: T) => U, inicial: U): U {
    let acumulador = inicial;
    for (const item of arr) {
        acumulador = fn(acumulador, item);
    }
    return acumulador;
}

/**
 * Implementa una clase EventEmitter<T> tipada.
 */
class EventEmitter<T extends Record<string, any>> {
    private listeners: Partial<{ [K in keyof T]: Array<(data: T[K]) => void> }> = {};

    on<K extends keyof T>(evento: K, callback: (data: T[K]) => void): void {
        if (!this.listeners[evento]) {
            this.listeners[evento] = [];
        }
        this.listeners[evento]!.push(callback);
    }

    emit<K extends keyof T>(evento: K, data: T[K]): void {
        const callbacks = this.listeners[evento];
        if (callbacks) {
            for (const cb of callbacks) {
                cb(data);
            }
        }
    }

    off<K extends keyof T>(evento: K, callback: (data: T[K]) => void): void {
        const callbacks = this.listeners[evento];
        if (callbacks) {
            this.listeners[evento] = callbacks.filter(cb => cb !== callback) as any;
        }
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
