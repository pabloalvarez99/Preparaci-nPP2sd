export abstract class FiguraGeometrica {
    constructor(protected nombre: string) {}
    abstract area(): number;
    abstract perimetro(): number;
    descripcion(): string { return `${this.nombre}: area=${this.area().toFixed(2)}, perimetro=${this.perimetro().toFixed(2)}`; }
}

export class Cuadrado extends FiguraGeometrica {
    constructor(public lado: number) { super("Cuadrado"); }
    area(): number { return this.lado ** 2; }
    perimetro(): number { return 4 * this.lado; }
}

export class CirculoFigura extends FiguraGeometrica {
    constructor(public radio: number) { super("Circulo"); }
    area(): number { return Math.PI * this.radio ** 2; }
    perimetro(): number { return 2 * Math.PI * this.radio; }
}

export function compararAreas(f1: FiguraGeometrica, f2: FiguraGeometrica): FiguraGeometrica {
    return f1.area() >= f2.area() ? f1 : f2;
}

export class Configuracion {
    private static instancia: Configuracion | null = null;
    private ajustes: Map<string, string> = new Map();
    private constructor() {}
    static obtenerInstancia(): Configuracion {
        if (!Configuracion.instancia) Configuracion.instancia = new Configuracion();
        return Configuracion.instancia;
    }
    establecer(clave: string, valor: string): void { this.ajustes.set(clave, valor); }
    obtener(clave: string): string | undefined { return this.ajustes.get(clave); }
    tiene(clave: string): boolean { return this.ajustes.has(clave); }
    obtenerTodos(): Map<string, string> { return new Map(this.ajustes); }
}

export abstract class Reporte {
    abstract encabezado(): string;
    abstract cuerpo(): string;
    abstract pie(): string;
    generar(): string { return this.encabezado() + "\n" + this.cuerpo() + "\n" + this.pie(); }
}

export class ReporteVentas extends Reporte {
    constructor(private ventas: number[]) { super(); }
    encabezado(): string { return "=== REPORTE DE VENTAS ==="; }
    cuerpo(): string {
        const total = this.ventas.reduce((a, b) => a + b, 0);
        return `Total: ${total}, Promedio: ${total / this.ventas.length}, Cantidad: ${this.ventas.length}`;
    }
    pie(): string { return "=== FIN DEL REPORTE ==="; }
}

export class ReporteEmpleados extends Reporte {
    constructor(private nombres: string[]) { super(); }
    encabezado(): string { return "=== LISTA DE EMPLEADOS ==="; }
    cuerpo(): string { return this.nombres.map((n, i) => `${i + 1}. ${n}`).join("\n"); }
    pie(): string { return `Total empleados: ${this.nombres.length}`; }
}

export interface MetodoPago { procesarPago(monto: number): string; obtenerNombre(): string; }

export class TarjetaCredito implements MetodoPago {
    private ultimos4: string;
    constructor(numero: string, private titular: string) { this.ultimos4 = numero.slice(-4); }
    procesarPago(monto: number): string { return `Pago de ${monto} procesado con tarjeta ****${this.ultimos4}`; }
    obtenerNombre(): string { return `Tarjeta de ${this.titular}`; }
}

export class PayPal implements MetodoPago {
    constructor(private email: string) {}
    procesarPago(monto: number): string { return `Pago de ${monto} procesado via PayPal (${this.email})`; }
    obtenerNombre(): string { return `PayPal (${this.email})`; }
}

export class Efectivo implements MetodoPago {
    procesarPago(monto: number): string { return `Pago de ${monto} recibido en efectivo`; }
    obtenerNombre(): string { return "Efectivo"; }
}

export function procesarCompra(metodo: MetodoPago, monto: number): string { return metodo.procesarPago(monto); }

export abstract class Animal {
    protected energia: number = 100;
    constructor(protected nombre: string) {}
    abstract hacerSonido(): string;
    abstract tipoAlimentacion(): string;
    comer(): string { this.energia += 20; return `${this.nombre} come. Energia: ${this.energia}`; }
    dormir(): string { this.energia += 30; return `${this.nombre} duerme. Energia: ${this.energia}`; }
    get energiaActual(): number { return this.energia; }
}

export class Leon extends Animal {
    constructor(nombre: string) { super(nombre); }
    hacerSonido(): string { return "Roar!"; }
    tipoAlimentacion(): string { return "carnivoro"; }
}

export class Conejo extends Animal {
    constructor(nombre: string) { super(nombre); }
    hacerSonido(): string { return "Squeak!"; }
    tipoAlimentacion(): string { return "herbivoro"; }
}
