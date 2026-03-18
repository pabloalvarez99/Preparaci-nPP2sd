// ============================================
// INTEGRACION - MODULOS Y NAMESPACES - SOLUCION
// ============================================
// Sistema de tienda online organizado en namespaces.

namespace Tienda {
    export interface Producto {
        id: number;
        nombre: string;
        precio: number;
        stock: number;
        categoria: string;
    }

    export namespace Catalogo {
        const productos: Producto[] = [];

        export function agregar(producto: Producto): void {
            productos.push(producto);
        }

        export function buscarPorId(id: number): Producto | undefined {
            return productos.find(p => p.id === id);
        }

        export function buscarPorCategoria(categoria: string): Producto[] {
            return productos.filter(p => p.categoria === categoria);
        }

        export function listar(): Producto[] {
            return [...productos];
        }
    }

    export namespace Carrito {
        interface ItemCarrito {
            producto: Producto;
            cantidad: number;
        }

        const items: ItemCarrito[] = [];

        export function agregar(productoId: number, cantidad: number): boolean {
            const producto = Catalogo.buscarPorId(productoId);
            if (!producto || producto.stock < cantidad) return false;

            const existente = items.find(item => item.producto.id === productoId);
            if (existente) {
                existente.cantidad += cantidad;
            } else {
                items.push({ producto, cantidad });
            }
            return true;
        }

        export function remover(productoId: number): boolean {
            const index = items.findIndex(item => item.producto.id === productoId);
            if (index === -1) return false;
            items.splice(index, 1);
            return true;
        }

        export function total(): number {
            return items.reduce((sum, item) => sum + item.producto.precio * item.cantidad, 0);
        }

        export function listar(): ItemCarrito[] {
            return [...items];
        }

        export function vaciar(): void {
            items.length = 0;
        }
    }

    export namespace Descuentos {
        export function porcentaje(subtotal: number, pct: number): number {
            return subtotal * (1 - pct / 100);
        }

        export function envioGratis(subtotal: number, minimo: number): boolean {
            return subtotal >= minimo;
        }
    }
}

// Pruebas
Tienda.Catalogo.agregar({ id: 1, nombre: "Laptop", precio: 999, stock: 5, categoria: "tech" });
Tienda.Catalogo.agregar({ id: 2, nombre: "Mouse", precio: 25, stock: 50, categoria: "tech" });
Tienda.Catalogo.agregar({ id: 3, nombre: "Libro TS", precio: 35, stock: 20, categoria: "libros" });

console.log(Tienda.Catalogo.buscarPorCategoria("tech"));
Tienda.Carrito.agregar(1, 1);
Tienda.Carrito.agregar(2, 2);
console.log("Total:", Tienda.Carrito.total()); // 999 + 50 = 1049
console.log("Envio gratis:", Tienda.Descuentos.envioGratis(Tienda.Carrito.total(), 500)); // true
