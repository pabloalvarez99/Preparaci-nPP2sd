// Solucion integracion 10_Tipos_Avanzados - Mini ORM tipado

type ColumnType = "string" | "number" | "boolean" | "date";

interface ColumnDef { type: ColumnType; required?: boolean; unique?: boolean; }
type Schema = Record<string, ColumnDef>;

type InferType<T extends ColumnType> =
    T extends "string" ? string :
    T extends "number" ? number :
    T extends "boolean" ? boolean :
    T extends "date" ? Date : never;

type InferSchema<S extends Schema> = {
    [K in keyof S]: S[K]["required"] extends true ? InferType<S[K]["type"]> : InferType<S[K]["type"]> | undefined;
};

class TypedTable<S extends Schema> {
    private rows: Array<InferSchema<S> & { id: number }> = [];
    private nextId = 1;

    constructor(private schema: S) {}

    insert(row: InferSchema<S>): InferSchema<S> & { id: number } {
        const newRow = { ...row, id: this.nextId++ } as InferSchema<S> & { id: number };
        this.rows.push(newRow);
        return newRow;
    }

    findById(id: number): (InferSchema<S> & { id: number }) | undefined {
        return this.rows.find(r => r.id === id);
    }

    findWhere(predicate: (row: InferSchema<S> & { id: number }) => boolean): Array<InferSchema<S> & { id: number }> {
        return this.rows.filter(predicate);
    }

    update(id: number, data: Partial<InferSchema<S>>): boolean {
        const row = this.rows.find(r => r.id === id);
        if (!row) return false;
        Object.assign(row, data);
        return true;
    }

    delete(id: number): boolean {
        const idx = this.rows.findIndex(r => r.id === id);
        if (idx === -1) return false;
        this.rows.splice(idx, 1);
        return true;
    }

    all(): Array<InferSchema<S> & { id: number }> { return [...this.rows]; }
    count(): number { return this.rows.length; }
}

// Pruebas
const userSchema = {
    nombre: { type: "string" as const, required: true },
    edad: { type: "number" as const, required: true },
    activo: { type: "boolean" as const, required: false },
};

const users = new TypedTable(userSchema);
users.insert({ nombre: "Ana", edad: 25, activo: true });
users.insert({ nombre: "Bob", edad: 30, activo: false });
console.log(users.all());
console.log(users.findWhere(u => (u.edad as number) > 26));
