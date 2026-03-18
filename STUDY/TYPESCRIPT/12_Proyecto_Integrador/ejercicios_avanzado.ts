// ============================================
// EJERCICIOS AVANZADO - PROYECTO INTEGRADOR: EVENTOS Y NOTIFICACIONES
// ============================================

enum Prioridad { BAJA, MEDIA, ALTA, CRITICA }
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA }

interface Tarea {
    id: number;
    titulo: string;
    estado: Estado;
    prioridad: Prioridad;
    fechaLimite: Date | null;
}

/** Tipos de eventos del sistema */
type EventoTarea =
    | { tipo: "creada"; tarea: Tarea }
    | { tipo: "actualizada"; tareaId: number; cambios: Partial<Tarea> }
    | { tipo: "eliminada"; tareaId: number }
    | { tipo: "estadoCambiado"; tareaId: number; anterior: Estado; nuevo: Estado }
    | { tipo: "vencimientoProximo"; tarea: Tarea; diasRestantes: number };

type ListenerEvento = (evento: EventoTarea) => void;

/**
 * Sistema de eventos para el gestor de tareas.
 */
class SistemaEventos {
    private listeners: Map<string, ListenerEvento[]> = new Map();

    /** Registra un listener para un tipo de evento. */
    on(tipo: EventoTarea["tipo"], listener: ListenerEvento): void {
        // TODO
    }

    /** Desregistra un listener. */
    off(tipo: EventoTarea["tipo"], listener: ListenerEvento): void {
        // TODO
    }

    /** Emite un evento a todos los listeners registrados. */
    emit(evento: EventoTarea): void {
        // TODO
    }
}

/**
 * Sistema de notificaciones que escucha eventos y genera mensajes.
 */
class SistemaNotificaciones {
    private notificaciones: string[] = [];

    constructor(private eventos: SistemaEventos) {
        // TODO: registra listeners para los eventos relevantes
    }

    /** Retorna las ultimas n notificaciones. */
    obtenerUltimas(n: number): string[] {
        // TODO
        return [];
    }

    /** Limpia todas las notificaciones. */
    limpiar(): void {
        // TODO
    }

    /** Retorna la cantidad de notificaciones. */
    cantidad(): number {
        // TODO
        return 0;
    }
}

/**
 * Verificador de vencimientos que revisa tareas proximas a vencer.
 */
class VerificadorVencimientos {
    constructor(private eventos: SistemaEventos) {}

    /** Revisa un array de tareas y emite eventos para las que vencen en los proximos dias. */
    verificar(tareas: Tarea[], diasAnticipacion: number): void {
        // TODO: para cada tarea con fechaLimite, calcula dias restantes
        // y emite evento si esta dentro del rango
    }
}

// Pruebas
const eventos = new SistemaEventos();
const notificaciones = new SistemaNotificaciones(eventos);

eventos.emit({ tipo: "creada", tarea: { id: 1, titulo: "Test", estado: Estado.PENDIENTE, prioridad: Prioridad.ALTA, fechaLimite: null } });
eventos.emit({ tipo: "estadoCambiado", tareaId: 1, anterior: Estado.PENDIENTE, nuevo: Estado.COMPLETADA });

console.log("Notificaciones:", notificaciones.obtenerUltimas(5));
