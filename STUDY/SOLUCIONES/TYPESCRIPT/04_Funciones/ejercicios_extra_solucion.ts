export function aplicarDosVeces(fn: (x: number) => number, valor: number): number {
    return fn(fn(valor));
}

export function currySuma(a: number): (b: number) => number {
    return (b: number) => a + b;
}

export function aplicarHasta(
    fn: (x: number) => number,
    x: number,
    predicado: (x: number) => boolean,
    maxIter: number = 100
): number {
    let result = x;
    let iter = 0;
    while (!predicado(result) && iter < maxIter) {
        result = fn(result);
        iter++;
    }
    return result;
}

export function factorialMemo(n: number, memo: { [k: number]: number } = {}): number {
    if (n <= 1) return 1;
    if (memo[n] !== undefined) return memo[n];
    memo[n] = n * factorialMemo(n - 1, memo);
    return memo[n];
}

export function transformarYFiltrar(
    textos: string[],
    transformar: (s: string) => string
): string[] {
    const result: string[] = [];
    for (const t of textos) {
        const transformado = transformar(t);
        if (transformado.length > 0) result.push(transformado);
    }
    return result;
}

console.log("aplicarDosVeces:", aplicarDosVeces((x) => x * 2, 3));
const suma10 = currySuma(10);
console.log("currySuma:", suma10(5));
console.log("aplicarHasta:", aplicarHasta((x) => x * 2, 1, (x) => x > 100));
console.log("factorial:", factorialMemo(6));
console.log("transformar:", transformarYFiltrar(["  hola  ", "", "  mundo  ", ""], (s) => s.trim()));
