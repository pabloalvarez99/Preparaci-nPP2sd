// Solucion extra 10_Tipos_Avanzados

type Brand<T, B extends string> = T & { __brand: B };
type USD = Brand<number, "USD">;
type EUR = Brand<number, "EUR">;

function crearUSD(valor: number): USD { return valor as USD; }
function crearEUR(valor: number): EUR { return valor as EUR; }
function sumarUSD(a: USD, b: USD): USD { return (a + b) as USD; }

type Diff<T, U> = { [K in Exclude<keyof T, keyof U>]: T[K] };

function diferencia<T extends Record<string, any>, U extends Record<string, any>>(a: T, b: U): Partial<T> {
    const result: Partial<T> = {};
    for (const key in a) {
        if (!(key in b)) (result as any)[key] = a[key];
    }
    return result;
}

type TuplaAUnion<T extends any[]> = T[number];

function esUno<T extends any[]>(valor: unknown, opciones: T): valor is TuplaAUnion<T> {
    return (opciones as any[]).includes(valor);
}

type Mutable<T> = { -readonly [K in keyof T]: T[K] };

function hacerMutable<T>(obj: Readonly<T>): T {
    return { ...obj } as T;
}

console.log(diferencia({ a: 1, b: 2, c: 3 }, { a: 10, b: 20 }));
console.log(esUno("hola", ["hola", "mundo", "test"]));
