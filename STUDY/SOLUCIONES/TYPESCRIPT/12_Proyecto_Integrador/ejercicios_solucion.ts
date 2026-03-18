enum Prioridad { BAJA, MEDIA, ALTA, CRITICA }
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA }
type Categoria = "trabajo" | "personal" | "estudio" | "salud" | "otro";

interface Entidad { id: number; creadoEn: Date; actualizadoEn: Date; }
interface SubTarea { id: number; titulo: string; completada: boolean; }
interface Tarea extends Entidad {
    titulo: string; descripcion: string; prioridad: Prioridad; estado: Estado;
    categoria: Categoria; fechaLimite: Date | null; etiquetas: string[]; subtareas: SubTarea[];
}
type CrearTareaDTO = Omit<Tarea, "id" | "creadoEn" | "actualizadoEn" | "estado"> & { estado?: Estado };
type ActualizarTareaDTO = Partial<Omit<Tarea, "id" | "creadoEn" | "actualizadoEn">>;

interface FiltrosTarea {
    estado?: Estado; prioridad?: Prioridad; categoria?: Categoria;
    etiqueta?: string; busqueda?: string; desdeFecha?: Date; hastaFecha?: Date;
}

interface Estadisticas {
    total: number; porEstado: Record<string, number>; porPrioridad: Record<string, number>;
    porCategoria: Record<string, number>; completadasEstaSemana: number; vencidas: number;
}

console.log("Modelos definidos correctamente");
