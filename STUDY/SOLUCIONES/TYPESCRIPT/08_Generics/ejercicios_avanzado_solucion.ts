// ============================================
// EJERCICIOS AVANZADO - GENERICS - SOLUCION
// ============================================

/**
 * Implementa una clase Stack<T> generica.
 * Metodos: push, pop, peek, isEmpty, size.
 */
class Stack<T> {
    private items: T[] = [];

    push(item: T): void {
        this.items.push(item);
    }

    pop(): T | undefined {
        return this.items.pop();
    }

    peek(): T | undefined {
        return this.items[this.items.length - 1];
    }

    isEmpty(): boolean {
        return this.items.length === 0;
    }

    size(): number {
        return this.items.length;
    }
}

/**
 * Implementa una funcion que obtiene una propiedad de un objeto de forma segura.
 * Usa keyof para asegurar que la clave existe.
 */
function obtenerPropiedad<T, K extends keyof T>(obj: T, clave: K): T[K] {
    return obj[clave];
}

/**
 * Implementa una funcion que fusiona dos objetos genericos.
 */
function fusionar<T extends object, U extends object>(a: T, b: U): T & U {
    return { ...a, ...b } as T & U;
}

/**
 * Crea una funcion generica que cachea resultados (memoize).
 */
function memoize<T extends (...args: any[]) => any>(fn: T): T {
    const cache = new Map<string, ReturnType<T>>();
    return ((...args: any[]) => {
        const key = JSON.stringify(args);
        if (cache.has(key)) {
            return cache.get(key);
        }
        const result = fn(...args);
        cache.set(key, result);
        return result;
    }) as T;
}

/**
 * Implementa una clase Result<T, E> que representa exito o error.
 */
class Result<T, E> {
    private constructor(
        private value?: T,
        private error?: E,
        private isSuccess: boolean = true
    ) {}

    static ok<T, E>(value: T): Result<T, E> {
        return new Result<T, E>(value, undefined, true);
    }

    static err<T, E>(error: E): Result<T, E> {
        return new Result<T, E>(undefined, error, false);
    }

    isOk(): boolean {
        return this.isSuccess;
    }

    unwrap(): T {
        if (!this.isSuccess) {
            throw new Error("Called unwrap on an error Result");
        }
        return this.value as T;
    }

    unwrapErr(): E {
        if (this.isSuccess) {
            throw new Error("Called unwrapErr on a success Result");
        }
        return this.error as E;
    }
}

// Pruebas
const stack = new Stack<number>();
stack.push(1);
stack.push(2);
console.log(stack.peek());  // 2
console.log(stack.pop());   // 2
console.log(stack.size());  // 1

const obj = { nombre: "Ana", edad: 25 };
console.log(obtenerPropiedad(obj, "nombre")); // "Ana"

console.log(fusionar({ a: 1 }, { b: 2 }));   // { a: 1, b: 2 }
