enum Prioridad { BAJA, MEDIA, ALTA, CRITICA }
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA }
interface Tarea { id: number; titulo: string; estado: Estado; prioridad: Prioridad; fechaLimite: Date | null; }

type EventoTarea =
    | { tipo: "creada"; tarea: Tarea }
    | { tipo: "actualizada"; tareaId: number; cambios: Partial<Tarea> }
    | { tipo: "eliminada"; tareaId: number }
    | { tipo: "estadoCambiado"; tareaId: number; anterior: Estado; nuevo: Estado }
    | { tipo: "vencimientoProximo"; tarea: Tarea; diasRestantes: number };
type ListenerEvento = (evento: EventoTarea) => void;

class SistemaEventos {
    private listeners: Map<string, ListenerEvento[]> = new Map();
    on(tipo: EventoTarea["tipo"], listener: ListenerEvento): void {
        if (!this.listeners.has(tipo)) this.listeners.set(tipo, []);
        this.listeners.get(tipo)!.push(listener);
    }
    off(tipo: EventoTarea["tipo"], listener: ListenerEvento): void {
        const arr = this.listeners.get(tipo);
        if (arr) this.listeners.set(tipo, arr.filter(l => l !== listener));
    }
    emit(evento: EventoTarea): void {
        const arr = this.listeners.get(evento.tipo);
        if (arr) arr.forEach(l => l(evento));
    }
}

class SistemaNotificaciones {
    private notificaciones: string[] = [];
    constructor(private eventos: SistemaEventos) {
        eventos.on("creada", (e) => { if (e.tipo === "creada") this.notificaciones.push(`Tarea creada: ${e.tarea.titulo}`); });
        eventos.on("estadoCambiado", (e) => { if (e.tipo === "estadoCambiado") this.notificaciones.push(`Tarea ${e.tareaId}: ${Estado[e.anterior]} -> ${Estado[e.nuevo]}`); });
        eventos.on("eliminada", (e) => { if (e.tipo === "eliminada") this.notificaciones.push(`Tarea ${e.tareaId} eliminada`); });
        eventos.on("vencimientoProximo", (e) => { if (e.tipo === "vencimientoProximo") this.notificaciones.push(`Tarea "${e.tarea.titulo}" vence en ${e.diasRestantes} dias`); });
    }
    obtenerUltimas(n: number): string[] { return this.notificaciones.slice(-n); }
    limpiar(): void { this.notificaciones = []; }
    cantidad(): number { return this.notificaciones.length; }
}

class VerificadorVencimientos {
    constructor(private eventos: SistemaEventos) {}
    verificar(tareas: Tarea[], diasAnticipacion: number): void {
        const ahora = Date.now();
        for (const t of tareas) {
            if (t.fechaLimite && t.estado !== Estado.COMPLETADA) {
                const dias = Math.ceil((t.fechaLimite.getTime() - ahora) / 86400000);
                if (dias >= 0 && dias <= diasAnticipacion) {
                    this.eventos.emit({ tipo: "vencimientoProximo", tarea: t, diasRestantes: dias });
                }
            }
        }
    }
}

const eventos = new SistemaEventos();
const notif = new SistemaNotificaciones(eventos);
eventos.emit({ tipo: "creada", tarea: { id: 1, titulo: "Test", estado: Estado.PENDIENTE, prioridad: Prioridad.ALTA, fechaLimite: null } });
eventos.emit({ tipo: "estadoCambiado", tareaId: 1, anterior: Estado.PENDIENTE, nuevo: Estado.COMPLETADA });
console.log("Notificaciones:", notif.obtenerUltimas(5));
