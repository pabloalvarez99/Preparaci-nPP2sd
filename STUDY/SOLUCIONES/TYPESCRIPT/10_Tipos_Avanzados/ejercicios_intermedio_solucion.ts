// Solucion intermedio 10_Tipos_Avanzados

type DeepReadonly<T> = { readonly [K in keyof T]: T[K] extends object ? DeepReadonly<T[K]> : T[K] };
type Nullable<T> = { [K in keyof T]: T[K] | null };
type DeepPartial<T> = { [K in keyof T]?: T[K] extends object ? DeepPartial<T[K]> : T[K] };

function fusionarProfundo<T extends Record<string, any>>(base: T, parcial: DeepPartial<T>): T {
    const result = { ...base };
    for (const key in parcial) {
        if (parcial[key] !== undefined) {
            if (typeof parcial[key] === "object" && !Array.isArray(parcial[key]) && typeof base[key] === "object") {
                (result as any)[key] = fusionarProfundo(base[key], parcial[key] as any);
            } else {
                (result as any)[key] = parcial[key];
            }
        }
    }
    return result;
}

type Evento =
    | { tipo: "click"; x: number; y: number }
    | { tipo: "tecla"; tecla: string }
    | { tipo: "scroll"; deltaY: number };

function manejarEvento(evento: Evento): string {
    switch (evento.tipo) {
        case "click": return `Click en (${evento.x}, ${evento.y})`;
        case "tecla": return `Tecla: ${evento.tecla}`;
        case "scroll": return `Scroll: ${evento.deltaY}`;
    }
}

type EventoPayload<E extends Evento, T extends E["tipo"]> = Extract<E, { tipo: T }>;

console.log(manejarEvento({ tipo: "click", x: 10, y: 20 }));
console.log(manejarEvento({ tipo: "tecla", tecla: "Enter" }));
