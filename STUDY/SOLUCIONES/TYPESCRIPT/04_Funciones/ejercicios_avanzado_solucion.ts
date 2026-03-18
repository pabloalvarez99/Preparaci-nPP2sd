export function convertir(valor: string): number;
export function convertir(valor: number): string;
export function convertir(valor: string | number): number | string {
    if (typeof valor === "string") return valor.length;
    return String(valor);
}

export function fibonacci(n: number, memo: { [k: number]: number } = {}): number {
    if (n <= 0) return 0;
    if (n === 1) return 1;
    if (memo[n] !== undefined) return memo[n];
    memo[n] = fibonacci(n - 1, memo) + fibonacci(n - 2, memo);
    return memo[n];
}

export function crearContador(): () => number {
    let count = 0;
    return () => ++count;
}

export function envolverSeguro<T>(
    fn: (...args: any[]) => T,
    valorDefecto: T
): (...args: any[]) => T {
    return (...args: any[]) => {
        try {
            return fn(...args);
        } catch {
            return valorDefecto;
        }
    };
}

export function pipeline(
    funciones: Array<(x: number) => number>
): (x: number) => number {
    return (x: number) => {
        let result = x;
        for (const fn of funciones) {
            result = fn(result);
        }
        return result;
    };
}

console.log("convertir string:", convertir("hola"));
console.log("convertir number:", convertir(42));
console.log("fibonacci:", fibonacci(10));
const contador = crearContador();
console.log("contador:", contador(), contador(), contador());
const segura = envolverSeguro(() => JSON.parse("invalid"), {});
console.log("segura:", segura());
const tuberia = pipeline([(x) => x + 1, (x) => x * 2, (x) => x - 3]);
console.log("pipeline:", tuberia(5));
