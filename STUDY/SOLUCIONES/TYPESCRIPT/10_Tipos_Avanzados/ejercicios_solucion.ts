// Solucion ejercicios generales 10_Tipos_Avanzados

type MiReadonly<T> = { readonly [K in keyof T]: T[K] };
type MiPartial<T> = { [K in keyof T]?: T[K] };
type MiRequired<T> = { [K in keyof T]-?: T[K] };
type MiPick<T, K extends keyof T> = { [P in K]: T[P] };
type MiOmit<T, K extends keyof T> = { [P in Exclude<keyof T, K>]: T[P] };

function esString(valor: unknown): valor is string { return typeof valor === "string"; }
function esNumero(valor: unknown): valor is number { return typeof valor === "number"; }

function procesarValor(valor: string | number | boolean): string {
    if (typeof valor === "string") return valor.toUpperCase();
    if (typeof valor === "number") return (valor * 2).toString();
    return valor ? "verdadero" : "falso";
}

type ExtraerRetorno<T> = T extends (...args: any[]) => infer R ? R : never;

interface Persona { nombre: string; edad: number; email: string; activo: boolean; }
type PersonaResumen = Pick<Persona, "nombre" | "email">;
type PersonaSinEmail = Omit<Persona, "email">;
type PersonaParcial = Partial<Persona>;
type PersonaSoloLectura = Readonly<Persona>;

console.log(procesarValor("hola"));
console.log(procesarValor(42));
console.log(procesarValor(true));
