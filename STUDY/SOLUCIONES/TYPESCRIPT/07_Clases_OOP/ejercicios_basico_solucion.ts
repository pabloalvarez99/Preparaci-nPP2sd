export class Persona {
    constructor(public nombre: string, public edad: number) {}
    presentarse(): string { return `Me llamo ${this.nombre} y tengo ${this.edad} anios`; }
}

export class Libro {
    constructor(public titulo: string, public autor: string, public paginas: number) {}
    resumen(): string { return `${this.titulo} por ${this.autor} (${this.paginas} paginas)`; }
    esLargo(): boolean { return this.paginas > 300; }
}

export class Contador {
    private valor: number = 0;
    incrementar(): void { this.valor++; }
    decrementar(): void { if (this.valor > 0) this.valor--; }
    obtenerValor(): number { return this.valor; }
    reiniciar(): void { this.valor = 0; }
}

export class Temperatura {
    constructor(private celsius: number) {}
    obtenerCelsius(): number { return this.celsius; }
    obtenerFahrenheit(): number { return this.celsius * 9 / 5 + 32; }
    obtenerKelvin(): number { return this.celsius + 273.15; }
    toString(): string { return `${this.celsius.toFixed(1)} °C`; }
}

export interface Tarea { id: number; descripcion: string; completada: boolean; }
export class ListaTareas {
    private tareas: Tarea[] = [];
    private siguienteId: number = 1;
    agregar(descripcion: string): void {
        this.tareas.push({ id: this.siguienteId++, descripcion, completada: false });
    }
    completar(id: number): boolean {
        const t = this.tareas.find(t => t.id === id);
        if (t) { t.completada = true; return true; }
        return false;
    }
    obtenerPendientes(): Tarea[] { return this.tareas.filter(t => !t.completada); }
    obtenerTodas(): Tarea[] { return [...this.tareas]; }
}
