export function aplicar(nums: number[], transformar: (n: number) => number): number[] {
    const result: number[] = [];
    for (const n of nums) {
        result.push(transformar(n));
    }
    return result;
}

export function componer(
    f: (x: number) => number,
    g: (x: number) => number
): (x: number) => number {
    return (x: number) => f(g(x));
}

export function sumarTodos(...nums: number[]): number {
    let suma = 0;
    for (const n of nums) suma += n;
    return suma;
}

export function filtrar(nums: number[], predicado: (n: number) => boolean): number[] {
    const result: number[] = [];
    for (const n of nums) {
        if (predicado(n)) result.push(n);
    }
    return result;
}

export function crearMultiplicador(factor: number): (n: number) => number {
    return (n: number) => n * factor;
}

console.log("aplicar:", aplicar([1, 2, 3], (n) => n * 2));
const dobleYSuma1 = componer((x) => x + 1, (x) => x * 2);
console.log("componer:", dobleYSuma1(3));
console.log("sumarTodos:", sumarTodos(1, 2, 3, 4, 5));
console.log("filtrar:", filtrar([1, 2, 3, 4, 5], (n) => n % 2 === 0));
const triple = crearMultiplicador(3);
console.log("multiplicador:", triple(5));
