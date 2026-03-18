// ============================================
// INTEGRACION - GENERICS
// ============================================
// Mini base de datos en memoria usando generics.

interface Entidad {
    id: number;
}

/**
 * Implementa una clase Repository<T> generica donde T extiende Entidad.
 * Debe funcionar como un CRUD basico en memoria.
 */
class Repository<T extends Entidad> {
    private items: T[] = [];
    private nextId: number = 1;

    /** Agrega un item (asigna id automaticamente). Retorna el item con id. */
    add(item: Omit<T, "id">): T {
        // TODO: asigna id, guarda y retorna
        return {} as T;
    }

    /** Busca por id. Retorna undefined si no existe. */
    findById(id: number): T | undefined {
        // TODO
        return undefined;
    }

    /** Retorna todos los items. */
    findAll(): T[] {
        // TODO
        return [];
    }

    /** Busca items que cumplan el predicado. */
    findWhere(predicate: (item: T) => boolean): T[] {
        // TODO
        return [];
    }

    /** Actualiza un item por id. Retorna true si existia. */
    update(id: number, data: Partial<Omit<T, "id">>): boolean {
        // TODO
        return false;
    }

    /** Elimina por id. Retorna true si existia. */
    delete(id: number): boolean {
        // TODO
        return false;
    }

    /** Retorna la cantidad de items. */
    count(): number {
        // TODO
        return 0;
    }
}

// Pruebas
interface Usuario extends Entidad {
    nombre: string;
    email: string;
    activo: boolean;
}

const repo = new Repository<Usuario>();
repo.add({ nombre: "Ana", email: "ana@test.com", activo: true });
repo.add({ nombre: "Bob", email: "bob@test.com", activo: false });
console.log(repo.findAll());
console.log(repo.findWhere(u => u.activo));
repo.update(1, { nombre: "Ana Maria" });
console.log(repo.findById(1));
repo.delete(2);
console.log(repo.count()); // 1
