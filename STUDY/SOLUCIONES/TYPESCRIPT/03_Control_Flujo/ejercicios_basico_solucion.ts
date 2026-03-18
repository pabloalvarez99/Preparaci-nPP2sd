// ============================================
// SOLUCIONES BASICO - CONTROL DE FLUJO
// ============================================

function esPar(n: number): boolean {
    return n % 2 === 0;
}

function mayor(a: number, b: number): number {
    return a > b ? a : b;
}

function sumaHastaN(n: number): number {
    let suma = 0;
    for (let i = 1; i <= n; i++) {
        suma += i;
    }
    return suma;
}

function paresHastaN(n: number): number[] {
    const result: number[] = [];
    for (let i = 2; i <= n; i += 2) {
        result.push(i);
    }
    return result;
}

function nombreDia(dia: number): string {
    switch (dia) {
        case 1: return "lunes";
        case 2: return "martes";
        case 3: return "miercoles";
        case 4: return "jueves";
        case 5: return "viernes";
        case 6: return "sabado";
        case 7: return "domingo";
        default: return "invalido";
    }
}

console.log(esPar(4));
console.log(mayor(3, 7));
console.log(sumaHastaN(5));
console.log(paresHastaN(10));
console.log(nombreDia(3));
