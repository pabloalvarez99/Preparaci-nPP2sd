export class CuentaBancaria {
    constructor(public titular: string, private saldo: number) {}
    depositar(monto: number): void { this.saldo += monto; }
    retirar(monto: number): boolean {
        if (monto > this.saldo) return false;
        this.saldo -= monto; return true;
    }
    obtenerSaldo(): number { return this.saldo; }
}

export class Rectangulo {
    constructor(private _ancho: number, private _alto: number) {}
    get ancho(): number { return this._ancho; }
    set ancho(v: number) { if (v > 0) this._ancho = v; }
    get alto(): number { return this._alto; }
    set alto(v: number) { if (v > 0) this._alto = v; }
    area(): number { return this._ancho * this._alto; }
    perimetro(): number { return 2 * (this._ancho + this._alto); }
    esQuadrado(): boolean { return this._ancho === this._alto; }
}

export interface Producto { id: number; nombre: string; precio: number; cantidad: number; }
export class Inventario {
    private productos: Producto[] = [];
    agregar(producto: Producto): void { this.productos.push(producto); }
    buscarPorNombre(nombre: string): Producto | undefined {
        return this.productos.find(p => p.nombre === nombre);
    }
    obtenerValorTotal(): number {
        return this.productos.reduce((sum, p) => sum + p.precio * p.cantidad, 0);
    }
    productosBajosStock(minimo: number): Producto[] {
        return this.productos.filter(p => p.cantidad < minimo);
    }
}

export class Empleado {
    constructor(public nombre: string, public salarioBase: number) {}
    calcularSalario(): number { return this.salarioBase; }
    toString(): string { return `Empleado: ${this.nombre}, Salario: ${this.calcularSalario()}`; }
}

export class Gerente extends Empleado {
    constructor(nombre: string, salarioBase: number, public bono: number) { super(nombre, salarioBase); }
    calcularSalario(): number { return this.salarioBase + this.bono; }
    toString(): string { return `Gerente: ${this.nombre}, Salario: ${this.calcularSalario()}`; }
}

export class IdGenerator {
    private static siguienteId: number = 1;
    static generar(): number { return this.siguienteId++; }
    static reiniciar(): void { this.siguienteId = 1; }
    static obtenerActual(): number { return this.siguienteId; }
}
