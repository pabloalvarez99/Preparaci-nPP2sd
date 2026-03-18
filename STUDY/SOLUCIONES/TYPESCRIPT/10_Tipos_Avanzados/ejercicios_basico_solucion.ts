// Solucion basico 10_Tipos_Avanzados

function identificarTipo(valor: unknown): string {
    if (typeof valor === "string") return "string";
    if (typeof valor === "number") return "number";
    if (typeof valor === "boolean") return "boolean";
    if (Array.isArray(valor)) return "array";
    if (valor === null) return "null";
    if (typeof valor === "object") return "object";
    return "unknown";
}

function convertirANumero(valor: string | number | boolean): number {
    if (typeof valor === "number") return valor;
    if (typeof valor === "boolean") return valor ? 1 : 0;
    return parseFloat(valor) || 0;
}

function hacerReadonly<T>(obj: T): Readonly<T> { return Object.freeze({ ...obj }) as Readonly<T>; }

function seleccionarCampos<T, K extends keyof T>(obj: T, campos: K[]): Pick<T, K> {
    const result = {} as Pick<T, K>;
    for (const c of campos) result[c] = obj[c];
    return result;
}

function omitirCampos<T extends Record<string, any>, K extends keyof T>(obj: T, campos: K[]): Omit<T, K> {
    const result = { ...obj };
    for (const c of campos) delete result[c];
    return result;
}

console.log(identificarTipo("hola"));
console.log(convertirANumero("42"));
console.log(seleccionarCampos({ a: 1, b: 2, c: 3 }, ["a", "c"]));
