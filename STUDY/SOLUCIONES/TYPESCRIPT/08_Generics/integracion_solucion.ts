// ============================================
// INTEGRACION - GENERICS - SOLUCION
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
        const newItem = { ...item, id: this.nextId++ } as T;
        this.items.push(newItem);
        return newItem;
    }

    /** Busca por id. Retorna undefined si no existe. */
    findById(id: number): T | undefined {
        return this.items.find(item => item.id === id);
    }

    /** Retorna todos los items. */
    findAll(): T[] {
        return [...this.items];
    }

    /** Busca items que cumplan el predicado. */
    findWhere(predicate: (item: T) => boolean): T[] {
        return this.items.filter(predicate);
    }

    /** Actualiza un item por id. Retorna true si existia. */
    update(id: number, data: Partial<Omit<T, "id">>): boolean {
        const index = this.items.findIndex(item => item.id === id);
        if (index === -1) return false;
        this.items[index] = { ...this.items[index], ...data };
        return true;
    }

    /** Elimina por id. Retorna true si existia. */
    delete(id: number): boolean {
        const index = this.items.findIndex(item => item.id === id);
        if (index === -1) return false;
        this.items.splice(index, 1);
        return true;
    }

    /** Retorna la cantidad de items. */
    count(): number {
        return this.items.length;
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
