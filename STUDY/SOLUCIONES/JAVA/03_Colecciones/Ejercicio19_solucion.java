/*
 * ========================================
 * EJERCICIO 19: LinkedList y Queue - Sistema de Turnos
 * DIFICULTAD: (Muy Dificil+)
 * ========================================
 *
 * OBJETIVO:
 * Aprender sobre LINKEDLIST y QUEUE (cola) - estructuras de datos dinamicas
 */

import java.util.LinkedList;
import java.util.Queue;

class Cliente {
    private String nombre;
    private int numeroTicket;
    private String tipoServicio;

    public Cliente(String nombre, int numeroTicket, String tipoServicio) {
        this.nombre = nombre;
        this.numeroTicket = numeroTicket;
        this.tipoServicio = tipoServicio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumeroTicket() {
        return numeroTicket;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    @Override
    public String toString() {
        return "Ticket #" + numeroTicket + ": " + nombre + " - " + tipoServicio;
    }
}

class SistemaTurnos {
    private Queue<Cliente> colaEspera;
    private LinkedList<Cliente> clientesAtendidos;
    private int siguienteTicket;

    public SistemaTurnos() {
        this.colaEspera = new LinkedList<>();
        this.clientesAtendidos = new LinkedList<>();
        this.siguienteTicket = 1;
    }

    public void agregarCliente(String nombre, String tipoServicio) {
        Cliente cliente = new Cliente(nombre, siguienteTicket, tipoServicio);
        colaEspera.offer(cliente);
        System.out.println("Cliente agregado: " + nombre + " (Ticket #" + siguienteTicket + ") - " + tipoServicio);
        siguienteTicket++;
    }

    public void atenderSiguiente() {
        Cliente cliente = colaEspera.poll();
        if (cliente != null) {
            clientesAtendidos.add(cliente);
            System.out.println("ATENDIENDO -> " + cliente);
        } else {
            System.out.println("No hay clientes en espera.");
        }
    }

    public void verSiguiente() {
        Cliente cliente = colaEspera.peek();
        if (cliente != null) {
            System.out.println("Proximo: " + cliente);
        } else {
            System.out.println("No hay clientes en espera.");
        }
    }

    public void mostrarCola() {
        System.out.println("\n=== COLA DE ESPERA ===");
        if (colaEspera.isEmpty()) {
            System.out.println("La cola esta vacia.");
            return;
        }
        int i = 1;
        for (Cliente c : colaEspera) {
            System.out.println(i + ". " + c);
            i++;
        }
        System.out.println("Total en espera: " + colaEspera.size());
    }

    public void mostrarAtendidos() {
        System.out.println("\n=== CLIENTES ATENDIDOS ===");
        if (clientesAtendidos.isEmpty()) {
            System.out.println("No se ha atendido a nadie todavia.");
            return;
        }
        int i = 1;
        for (Cliente c : clientesAtendidos) {
            System.out.println(i + ". " + c);
            i++;
        }
    }

    public int cantidadEnEspera() {
        return colaEspera.size();
    }

    public Cliente buscarEnCola(int numeroTicket) {
        for (Cliente c : colaEspera) {
            if (c.getNumeroTicket() == numeroTicket) {
                return c;
            }
        }
        return null;
    }
}

public class Ejercicio19_solucion {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE TURNOS ===\n");

        SistemaTurnos sistema = new SistemaTurnos();

        // Agregar 6 clientes
        sistema.agregarCliente("Maria", "Consulta General");
        sistema.agregarCliente("Juan", "Retiro");
        sistema.agregarCliente("Ana", "Deposito");
        sistema.agregarCliente("Carlos", "Transferencia");
        sistema.agregarCliente("Pedro", "Consulta General");
        sistema.agregarCliente("Laura", "Apertura de Cuenta");

        // Mostrar la cola completa
        sistema.mostrarCola();

        // Atender a 3 clientes
        System.out.println("\n=== ATENDIENDO CLIENTES ===");
        sistema.atenderSiguiente();
        sistema.atenderSiguiente();
        sistema.atenderSiguiente();

        // Mostrar el siguiente sin atenderlo
        System.out.println("\n=== SIGUIENTE EN LA COLA ===");
        sistema.verSiguiente();

        // Mostrar los clientes atendidos
        sistema.mostrarAtendidos();

        // Agregar 2 clientes mas
        System.out.println("\n=== AGREGANDO MAS CLIENTES ===");
        sistema.agregarCliente("Sofia", "Retiro");
        sistema.agregarCliente("Diego", "Deposito");

        // Buscar un cliente por ticket
        System.out.println("\n=== BUSCAR CLIENTE ===");
        Cliente encontrado = sistema.buscarEnCola(5);
        if (encontrado != null) {
            System.out.println("Cliente encontrado: " + encontrado);
        } else {
            System.out.println("Cliente no encontrado.");
        }

        // Mostrar cola actual
        sistema.mostrarCola();

        // Atender a todos los restantes
        System.out.println("\n=== ATENDIENDO RESTANTES ===");
        while (sistema.cantidadEnEspera() > 0) {
            sistema.atenderSiguiente();
        }

        // Mostrar todos los atendidos
        sistema.mostrarAtendidos();

        System.out.println("\nTodos los clientes han sido atendidos.");
    }
}
