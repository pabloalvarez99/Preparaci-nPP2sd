// Solucion avanzado 10_Tipos_Avanzados

type Builder<T> = { [K in keyof T]-?: (value: T[K]) => Builder<T> } & { build: () => T };

function crearBuilder<T>(defaults: T): Builder<T> {
    const obj = { ...defaults };
    const builder: any = { build: () => ({ ...obj }) };
    for (const key in defaults) {
        builder[key] = (value: any) => { obj[key] = value; return builder; };
    }
    return builder;
}

type Paths<T, Prefix extends string = ""> = {
    [K in keyof T]: T[K] extends object
        ? Paths<T[K], `${Prefix}${K & string}.`>
        : `${Prefix}${K & string}`;
}[keyof T];

function obtenerValor<T>(obj: T, path: string): unknown {
    return path.split(".").reduce((current: any, key) => current?.[key], obj);
}

function establecerValor<T extends Record<string, any>>(obj: T, path: string, value: unknown): T {
    const result = { ...obj };
    const keys = path.split(".");
    let current: any = result;
    for (let i = 0; i < keys.length - 1; i++) {
        current[keys[i]] = { ...current[keys[i]] };
        current = current[keys[i]];
    }
    current[keys[keys.length - 1]] = value;
    return result;
}

type Validador<T> = { [K in keyof T]: (value: T[K]) => boolean };

function validar<T>(obj: T, validadores: Partial<Validador<T>>): { valido: boolean; errores: string[] } {
    const errores: string[] = [];
    for (const key in validadores) {
        if (validadores[key] && !validadores[key]!(obj[key])) {
            errores.push(`Campo "${key}" no paso la validacion`);
        }
    }
    return { valido: errores.length === 0, errores };
}

console.log(obtenerValor({ a: { b: { c: 42 } } }, "a.b.c"));
console.log(validar({ nombre: "Ana", edad: 25 }, { nombre: (v) => v.length > 0, edad: (v) => v >= 18 }));
