export class Vehiculo {
    constructor(protected marca: string, protected modelo: string, protected anio: number) {}
    info(): string { return `${this.marca} ${this.modelo} (${this.anio})`; }
    antiguedad(): number { return new Date().getFullYear() - this.anio; }
}

export class Auto extends Vehiculo {
    constructor(marca: string, modelo: string, anio: number, private _puertas: number) { super(marca, modelo, anio); }
    get puertas(): number { return this._puertas; }
    info(): string { return `${super.info()} - ${this._puertas} puertas`; }
}

export class Moto extends Vehiculo {
    constructor(marca: string, modelo: string, anio: number, private _cilindrada: number) { super(marca, modelo, anio); }
    get cilindrada(): number { return this._cilindrada; }
    info(): string { return `${super.info()} - ${this._cilindrada}cc`; }
}

export interface Movimiento { tipo: "deposito" | "retiro"; monto: number; fecha: Date; saldoResultante: number; }
export class CuentaConHistorial {
    private _saldo: number;
    private _historial: Movimiento[] = [];
    constructor(saldoInicial: number) { this._saldo = saldoInicial; }
    get saldo(): number { return this._saldo; }
    get historial(): Movimiento[] { return [...this._historial]; }
    depositar(monto: number): void {
        this._saldo += monto;
        this._historial.push({ tipo: "deposito", monto, fecha: new Date(), saldoResultante: this._saldo });
    }
    retirar(monto: number): boolean {
        if (monto > this._saldo) return false;
        this._saldo -= monto;
        this._historial.push({ tipo: "retiro", monto, fecha: new Date(), saldoResultante: this._saldo });
        return true;
    }
    obtenerUltimosMovimientos(n: number): Movimiento[] { return this._historial.slice(-n); }
}

export class Pila {
    private elementos: number[] = [];
    constructor(private readonly capacidadMaxima: number) {}
    push(elemento: number): boolean { if (this.estaLlena) return false; this.elementos.push(elemento); return true; }
    pop(): number | undefined { return this.elementos.pop(); }
    peek(): number | undefined { return this.elementos[this.elementos.length - 1]; }
    get tamanio(): number { return this.elementos.length; }
    get estaLlena(): boolean { return this.elementos.length >= this.capacidadMaxima; }
    get estaVacia(): boolean { return this.elementos.length === 0; }
}

export class Forma { constructor(protected color: string) {} obtenerColor(): string { return this.color; } }

export class Circulo extends Forma {
    constructor(color: string, private _radio: number) { super(color); }
    get radio(): number { return this._radio; }
    set radio(v: number) { if (v <= 0) throw new Error("Radio debe ser > 0"); this._radio = v; }
    area(): number { return Math.PI * this._radio ** 2; }
    perimetro(): number { return 2 * Math.PI * this._radio; }
}

export class Triangulo extends Forma {
    constructor(color: string, private _ladoA: number, private _ladoB: number, private _ladoC: number) {
        super(color);
        if (_ladoA + _ladoB <= _ladoC || _ladoA + _ladoC <= _ladoB || _ladoB + _ladoC <= _ladoA)
            throw new Error("Lados no forman triangulo valido");
    }
    area(): number {
        const s = (this._ladoA + this._ladoB + this._ladoC) / 2;
        return Math.sqrt(s * (s - this._ladoA) * (s - this._ladoB) * (s - this._ladoC));
    }
    perimetro(): number { return this._ladoA + this._ladoB + this._ladoC; }
    esEquilatero(): boolean { return this._ladoA === this._ladoB && this._ladoB === this._ladoC; }
}

export class Coleccion {
    private elementos: number[] = [];
    agregar(valor: number): Coleccion { this.elementos.push(valor); return this; }
    filtrarMayoresQue(valor: number): Coleccion { this.elementos = this.elementos.filter(e => e > valor); return this; }
    ordenar(): Coleccion { this.elementos.sort((a, b) => a - b); return this; }
    obtenerResultado(): number[] { return [...this.elementos]; }
    get cantidad(): number { return this.elementos.length; }
}
