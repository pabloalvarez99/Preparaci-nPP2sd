// ============================================
// SOLUCIONES - CONTROL DE FLUJO
// ============================================

function clasificarNumero(n: number): string {
    if (n > 0) return "positivo";
    else if (n < 0) return "negativo";
    else return "cero";
}

function estacionDelAnio(mes: number): string {
    switch (mes) {
        case 12: case 1: case 2: return "invierno";
        case 3: case 4: case 5: return "primavera";
        case 6: case 7: case 8: return "verano";
        case 9: case 10: case 11: return "otono";
        default: return "invalido";
    }
}

function contarMayores(numeros: number[], umbral: number): number {
    let count = 0;
    for (const n of numeros) {
        if (n > umbral) count++;
    }
    return count;
}

function primerNegativo(numeros: number[]): number | null {
    for (const n of numeros) {
        if (n < 0) return n;
    }
    return null;
}

function fibonacci(n: number): number[] {
    if (n <= 0) return [];
    if (n === 1) return [0];
    const result: number[] = [0, 1];
    let i = 2;
    while (i < n) {
        result.push(result[i - 1] + result[i - 2]);
        i++;
    }
    return result;
}

console.log(clasificarNumero(5));
console.log(estacionDelAnio(7));
console.log(contarMayores([1, 5, 3, 8, 2], 3));
console.log(primerNegativo([1, 2, -3, 4]));
console.log(fibonacci(7));
