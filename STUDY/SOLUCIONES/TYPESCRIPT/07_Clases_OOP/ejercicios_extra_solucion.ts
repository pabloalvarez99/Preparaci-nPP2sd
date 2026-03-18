// Solucion para ejercicios_extra 07_Clases_OOP
// (Basado en el contenido del archivo de ejercicios extra)

export class Logger {
    private static logs: string[] = [];
    static info(msg: string): void { this.logs.push(`[INFO] ${msg}`); }
    static warn(msg: string): void { this.logs.push(`[WARN] ${msg}`); }
    static error(msg: string): void { this.logs.push(`[ERROR] ${msg}`); }
    static obtenerLogs(): string[] { return [...this.logs]; }
    static limpiar(): void { this.logs = []; }
}

export class Cronometro {
    private inicio: number | null = null;
    private acumulado: number = 0;
    private corriendo: boolean = false;

    iniciar(): void {
        if (!this.corriendo) { this.inicio = Date.now(); this.corriendo = true; }
    }
    detener(): void {
        if (this.corriendo && this.inicio) {
            this.acumulado += Date.now() - this.inicio;
            this.inicio = null; this.corriendo = false;
        }
    }
    reiniciar(): void { this.inicio = null; this.acumulado = 0; this.corriendo = false; }
    obtenerTiempo(): number {
        if (this.corriendo && this.inicio) return this.acumulado + (Date.now() - this.inicio);
        return this.acumulado;
    }
}

export class Validador {
    private reglas: Array<{ nombre: string; validar: (v: any) => boolean; mensaje: string }> = [];
    agregarRegla(nombre: string, validar: (v: any) => boolean, mensaje: string): this {
        this.reglas.push({ nombre, validar, mensaje }); return this;
    }
    ejecutar(valor: any): { valido: boolean; errores: string[] } {
        const errores: string[] = [];
        for (const r of this.reglas) {
            if (!r.validar(valor)) errores.push(r.mensaje);
        }
        return { valido: errores.length === 0, errores };
    }
}

export class Cadena {
    constructor(private valor: string) {}
    mayusculas(): Cadena { return new Cadena(this.valor.toUpperCase()); }
    minusculas(): Cadena { return new Cadena(this.valor.toLowerCase()); }
    recortar(): Cadena { return new Cadena(this.valor.trim()); }
    reemplazar(buscar: string, reemplazo: string): Cadena {
        return new Cadena(this.valor.split(buscar).join(reemplazo));
    }
    toString(): string { return this.valor; }
    longitud(): number { return this.valor.length; }
}
