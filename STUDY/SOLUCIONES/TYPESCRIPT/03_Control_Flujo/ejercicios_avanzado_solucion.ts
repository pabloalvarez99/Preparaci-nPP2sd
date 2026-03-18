// ============================================
// SOLUCIONES AVANZADO - CONTROL DE FLUJO
// ============================================

function fizzBuzz(n: number): string[] {
    const result: string[] = [];
    for (let i = 1; i <= n; i++) {
        if (i % 15 === 0) result.push("FizzBuzz");
        else if (i % 3 === 0) result.push("Fizz");
        else if (i % 5 === 0) result.push("Buzz");
        else result.push(String(i));
    }
    return result;
}

function dosQueSuman(numeros: number[], target: number): [number, number] {
    for (let i = 0; i < numeros.length; i++) {
        for (let j = i + 1; j < numeros.length; j++) {
            if (numeros[i] + numeros[j] === target) return [i, j];
        }
    }
    return [-1, -1];
}

function busquedaBinaria(arr: number[], target: number): number {
    let low = 0;
    let high = arr.length - 1;
    while (low <= high) {
        const mid = Math.floor((low + high) / 2);
        if (arr[mid] === target) return mid;
        else if (arr[mid] < target) low = mid + 1;
        else high = mid - 1;
    }
    return -1;
}

function trianguloPascal(n: number): number[][] {
    const result: number[][] = [];
    for (let i = 0; i < n; i++) {
        const row: number[] = [1];
        for (let j = 1; j < i; j++) {
            row.push(result[i - 1][j - 1] + result[i - 1][j]);
        }
        if (i > 0) row.push(1);
        result.push(row);
    }
    return result;
}

function bubbleSort(arr: number[]): number[] {
    const result = [...arr];
    for (let i = 0; i < result.length - 1; i++) {
        for (let j = 0; j < result.length - 1 - i; j++) {
            if (result[j] > result[j + 1]) {
                [result[j], result[j + 1]] = [result[j + 1], result[j]];
            }
        }
    }
    return result;
}

console.log(fizzBuzz(15).slice(-3));
console.log(dosQueSuman([2, 7, 11, 15], 9));
console.log(busquedaBinaria([1, 3, 5, 7, 9], 5));
console.log(trianguloPascal(4));
console.log(bubbleSort([5, 3, 1, 4, 2]));
