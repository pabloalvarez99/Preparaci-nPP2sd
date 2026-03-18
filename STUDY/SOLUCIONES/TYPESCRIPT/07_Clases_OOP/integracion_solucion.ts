// Solucion integracion 07_Clases_OOP

interface Producto { id: number; nombre: string; precio: number; categoria: string; stock: number; }

class Tienda {
    private productos: Producto[] = [];
    private nextId = 1;

    agregar(datos: Omit<Producto, "id">): Producto {
        const p = { ...datos, id: this.nextId++ };
        this.productos.push(p); return p;
    }
    buscarPorId(id: number): Producto | undefined { return this.productos.find(p => p.id === id); }
    buscarPorCategoria(cat: string): Producto[] { return this.productos.filter(p => p.categoria === cat); }
    buscarPorNombre(texto: string): Producto[] {
        const t = texto.toLowerCase();
        return this.productos.filter(p => p.nombre.toLowerCase().includes(t));
    }
    actualizarStock(id: number, cantidad: number): boolean {
        const p = this.buscarPorId(id);
        if (!p || p.stock + cantidad < 0) return false;
        p.stock += cantidad; return true;
    }
    eliminar(id: number): boolean {
        const idx = this.productos.findIndex(p => p.id === id);
        if (idx === -1) return false;
        this.productos.splice(idx, 1); return true;
    }
    valorInventario(): number { return this.productos.reduce((s, p) => s + p.precio * p.stock, 0); }
    obtenerTodos(): Producto[] { return [...this.productos]; }
}

const tienda = new Tienda();
tienda.agregar({ nombre: "Laptop", precio: 999, categoria: "tech", stock: 5 });
tienda.agregar({ nombre: "Mouse", precio: 25, categoria: "tech", stock: 50 });
tienda.agregar({ nombre: "Libro TS", precio: 35, categoria: "libros", stock: 20 });

console.log("Tech:", tienda.buscarPorCategoria("tech"));
console.log("Valor total:", tienda.valorInventario());
tienda.actualizarStock(1, -2);
console.log("Laptop:", tienda.buscarPorId(1));
