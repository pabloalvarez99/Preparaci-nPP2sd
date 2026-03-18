export function sumar(a: number, b: number): number {
    return a + b;
}

export function saludar(nombre: string, saludo: string = "Hola"): string {
    return `${saludo}, ${nombre}!`;
}

export function esPar(n: number): boolean {
    return n % 2 === 0;
}

export function encontrarMayor(nums: number[]): number {
    if (nums.length === 0) return 0;
    let mayor = nums[0];
    for (const n of nums) {
        if (n > mayor) mayor = n;
    }
    return mayor;
}

export function imprimirMensaje(mensaje: string): void {
    console.log("Hola, TypeScript!");
    console.log(mensaje);
}

console.log("sumar:", sumar(3, 5));
console.log("saludar:", saludar("Ana"));
console.log("saludar2:", saludar("Ana", "Buenos dias"));
console.log("esPar:", esPar(4));
console.log("mayor:", encontrarMayor([1, 5, 3, 9, 2]));
imprimirMensaje("Empezamos!");
