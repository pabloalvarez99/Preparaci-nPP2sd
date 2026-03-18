// ============================================
// SOLUCIONES INTERMEDIO - CONTROL DE FLUJO
// ============================================

function esPrimo(n: number): boolean {
    if (n <= 1) return false;
    if (n <= 3) return true;
    if (n % 2 === 0 || n % 3 === 0) return false;
    for (let i = 5; i * i <= n; i += 6) {
        if (n % i === 0 || n % (i + 2) === 0) return false;
    }
    return true;
}

function filtrarPorLongitud(palabras: string[], minLen: number): string[] {
    const result: string[] = [];
    for (const p of palabras) {
        if (p.length > minLen) result.push(p);
    }
    return result;
}

function invertirString(texto: string): string {
    let result = "";
    for (let i = texto.length - 1; i >= 0; i--) {
        result += texto[i];
    }
    return result;
}

function contarVocales(texto: string): number {
    let count = 0;
    for (const c of texto.toLowerCase()) {
        if ("aeiou".includes(c)) count++;
    }
    return count;
}

function factorial(n: number): number {
    let result = 1;
    let i = n;
    while (i > 1) {
        result *= i;
        i--;
    }
    return result;
}

console.log(esPrimo(7));
console.log(filtrarPorLongitud(["hi", "hello", "hey"], 2));
console.log(invertirString("hola"));
console.log(contarVocales("murcielago"));
console.log(factorial(5));
