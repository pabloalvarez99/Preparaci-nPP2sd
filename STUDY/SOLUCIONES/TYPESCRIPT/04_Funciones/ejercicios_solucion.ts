export function repetirTexto(texto: string, veces: number): string {
    return Array(veces).fill(texto).join(" ");
}

export function estadisticas(nums: number[]): { min: number; max: number; promedio: number } {
    if (nums.length === 0) return { min: 0, max: 0, promedio: 0 };
    let min = nums[0], max = nums[0], suma = 0;
    for (const n of nums) {
        if (n < min) min = n;
        if (n > max) max = n;
        suma += n;
    }
    return { min, max, promedio: suma / nums.length };
}

export function dividirSeguro(a: number, b: number): number | null {
    return b === 0 ? null : a / b;
}

export function esPalindromo(texto: string): boolean {
    const limpio = texto.toLowerCase().replace(/\s/g, "");
    return limpio === limpio.split("").reverse().join("");
}

export function contarPalabras(palabras: string[]): { [clave: string]: number } {
    const conteo: { [clave: string]: number } = {};
    for (const p of palabras) {
        conteo[p] = (conteo[p] || 0) + 1;
    }
    return conteo;
}

console.log("repetir:", repetirTexto("hola", 3));
console.log("stats:", estadisticas([1, 2, 3, 4, 5]));
console.log("dividir:", dividirSeguro(10, 0));
console.log("palindromo:", esPalindromo("Anita lava la tina"));
console.log("contar:", contarPalabras(["hola", "mundo", "hola"]));
