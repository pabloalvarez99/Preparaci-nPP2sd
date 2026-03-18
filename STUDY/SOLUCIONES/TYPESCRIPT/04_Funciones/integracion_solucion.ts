export function procesarPipeline(
    valor: number,
    transformaciones: Array<(x: number) => number>
): number {
    let result = valor;
    for (const fn of transformaciones) {
        result = fn(result);
    }
    return result;
}

export function crearAcumulador(valorInicial: number): {
    aplicar: (fn: (x: number) => number) => void;
    obtenerValor: () => number;
} {
    let valor = valorInicial;
    return {
        aplicar: (fn: (x: number) => number) => { valor = fn(valor); },
        obtenerValor: () => valor,
    };
}

console.log("pipeline:", procesarPipeline(5, [(x) => x + 1, (x) => x * 2]));
const acum = crearAcumulador(10);
acum.aplicar((x) => x + 5);
acum.aplicar((x) => x * 2);
console.log("acumulador:", acum.obtenerValor());
