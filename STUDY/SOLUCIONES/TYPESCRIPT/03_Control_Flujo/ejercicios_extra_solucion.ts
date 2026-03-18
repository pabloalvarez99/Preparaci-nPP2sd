// ============================================
// SOLUCIONES EXTRA - CONTROL DE FLUJO
// ============================================

function esPalindromo(texto: string): boolean {
    const limpio = texto.toLowerCase().replace(/\s/g, "");
    for (let i = 0; i < Math.floor(limpio.length / 2); i++) {
        if (limpio[i] !== limpio[limpio.length - 1 - i]) return false;
    }
    return true;
}

function segundoMayor(numeros: number[]): number | null {
    if (numeros.length < 2) return null;
    let max1 = -Infinity;
    let max2 = -Infinity;
    for (const n of numeros) {
        if (n > max1) { max2 = max1; max1 = n; }
        else if (n > max2 && n < max1) { max2 = n; }
    }
    return max2 === -Infinity ? null : max2;
}

function comprimirString(texto: string): string {
    let result = "";
    let i = 0;
    while (i < texto.length) {
        let count = 1;
        while (i + count < texto.length && texto[i] === texto[i + count]) {
            count++;
        }
        result += texto[i] + count;
        i += count;
    }
    return result;
}

function cribaEratostenes(n: number): number[] {
    const esPrimo = new Array(n + 1).fill(true);
    esPrimo[0] = esPrimo[1] = false;
    for (let i = 2; i * i <= n; i++) {
        if (esPrimo[i]) {
            for (let j = i * i; j <= n; j += i) {
                esPrimo[j] = false;
            }
        }
    }
    const result: number[] = [];
    for (let i = 2; i <= n; i++) {
        if (esPrimo[i]) result.push(i);
    }
    return result;
}

function parentesisBalanceados(s: string): boolean {
    let count = 0;
    for (const c of s) {
        if (c === "(") count++;
        else if (c === ")") count--;
        if (count < 0) return false;
    }
    return count === 0;
}

console.log(esPalindromo("anitalavalatina"));
console.log(segundoMayor([3, 1, 4, 1, 5, 9]));
console.log(comprimirString("aaabbc"));
console.log(cribaEratostenes(20));
console.log(parentesisBalanceados("(())"));
