// ============================================
// EJERCICIOS AVANZADO - GENERICS
// ============================================

/**
 * Implementa una clase Stack<T> generica.
 * Metodos: push, pop, peek, isEmpty, size.
 */
class Stack<T> {
    private items: T[] = [];

    push(item: T): void {
        // TODO
    }

    pop(): T | undefined {
        // TODO
        return undefined;
    }

    peek(): T | undefined {
        // TODO
        return undefined;
    }

    isEmpty(): boolean {
        // TODO
        return true;
    }

    size(): number {
        // TODO
        return 0;
    }
}

/**
 * Implementa una funcion que obtiene una propiedad de un objeto de forma segura.
 * Usa keyof para asegurar que la clave existe.
 */
function obtenerPropiedad<T, K extends keyof T>(obj: T, clave: K): T[K] {
    // TODO: retorna obj[clave]
    return obj[clave];
}

/**
 * Implementa una funcion que fusiona dos objetos genericos.
 */
function fusionar<T extends object, U extends object>(a: T, b: U): T & U {
    // TODO: combina ambos objetos
    return {} as T & U;
}

/**
 * Crea una funcion generica que cachea resultados (memoize).
 */
function memoize<T extends (...args: any[]) => any>(fn: T): T {
    // TODO: implementa cache con Map
    return fn;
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
        // TODO: crea Result exitoso
        return new Result<T, E>();
    }

    static err<T, E>(error: E): Result<T, E> {
        // TODO: crea Result con error
        return new Result<T, E>();
    }

    isOk(): boolean {
        // TODO
        return false;
    }

    unwrap(): T {
        // TODO: retorna valor o lanza error
        throw new Error("No value");
    }

    unwrapErr(): E {
        // TODO: retorna error o lanza
        throw new Error("No error");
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
