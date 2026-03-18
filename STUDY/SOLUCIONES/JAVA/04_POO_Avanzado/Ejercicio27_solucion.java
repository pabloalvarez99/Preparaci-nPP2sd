import java.util.Optional;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class Ejercicio27_solucion {

    // --- Enum Prioridad ---
    enum Prioridad {
        BAJA(1, "No urgente"),
        MEDIA(2, "Importante"),
        ALTA(3, "Urgente"),
        CRITICA(4, "Emergencia");

        private final int nivel;
        private final String descripcion;

        Prioridad(int nivel, String descripcion) {
            this.nivel = nivel;
            this.descripcion = descripcion;
        }

        public int getNivel() {
            return nivel;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public static Optional<Prioridad> fromNivel(int nivel) {
            for (Prioridad p : Prioridad.values()) {
                if (p.nivel == nivel) {
                    return Optional.of(p);
                }
            }
            return Optional.empty();
        }
    }

    // --- Enum EstadoPedido ---
    enum EstadoPedido {
        PENDIENTE,
        PROCESANDO,
        ENVIADO,
        ENTREGADO,
        CANCELADO;

        public boolean puedeTransicionar(EstadoPedido nuevo) {
            switch (this) {
                case PENDIENTE:
                    return nuevo == PROCESANDO || nuevo == CANCELADO;
                case PROCESANDO:
                    return nuevo == ENVIADO || nuevo == CANCELADO;
                case ENVIADO:
                    return nuevo == ENTREGADO;
                case ENTREGADO:
                    return false;
                case CANCELADO:
                    return false;
                default:
                    return false;
            }
        }

        public Optional<EstadoPedido> siguienteEstado() {
            switch (this) {
                case PENDIENTE:
                    return Optional.of(PROCESANDO);
                case PROCESANDO:
                    return Optional.of(ENVIADO);
                case ENVIADO:
                    return Optional.of(ENTREGADO);
                default:
                    return Optional.empty();
            }
        }
    }

    // --- Clase Usuario ---
    static class Usuario {
        private String nombre;
        private Optional<String> email;
        private Optional<String> telefono;

        public Usuario(String nombre, String email, String telefono) {
            this.nombre = nombre;
            this.email = Optional.ofNullable(email);
            this.telefono = Optional.ofNullable(telefono);
        }

        public String getNombre() {
            return nombre;
        }

        public Optional<String> getEmail() {
            return email;
        }

        public Optional<String> getTelefono() {
            return telefono;
        }

        public String getEmailOrDefault(String defaultVal) {
            return email.orElse(defaultVal);
        }

        public String getTelefonoOrDefault(String defaultVal) {
            return telefono.orElse(defaultVal);
        }

        @Override
        public String toString() {
            return nombre + " (Email: " + getEmailOrDefault("No disponible")
                   + ", Telefono: " + getTelefonoOrDefault("No disponible") + ")";
        }
    }

    // --- Clase RepositorioUsuarios ---
    static class RepositorioUsuarios {
        private Map<Integer, Usuario> usuarios;

        public RepositorioUsuarios() {
            usuarios = new HashMap<>();
        }

        public void agregar(int id, Usuario usuario) {
            usuarios.put(id, usuario);
        }

        public Optional<Usuario> buscarPorId(int id) {
            return Optional.ofNullable(usuarios.get(id));
        }

        public Optional<Usuario> buscarPorNombre(String nombre) {
            return usuarios.values().stream()
                    .filter(u -> u.getNombre().equalsIgnoreCase(nombre))
                    .findFirst();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== ENUMS Y OPTIONAL - JAVA MODERNO ===\n");

        // === ENUM: PRIORIDADES ===
        System.out.println("=== ENUM: PRIORIDADES ===");
        for (Prioridad p : Prioridad.values()) {
            System.out.println("Prioridad." + p.name() + ": nivel " + p.getNivel() + " - " + p.getDescripcion());
        }
        System.out.println();

        Optional<Prioridad> p3 = Prioridad.fromNivel(3);
        System.out.println("Buscar prioridad por nivel 3: " + (p3.isPresent() ? p3.get() : "No encontrado"));

        Optional<Prioridad> p99 = Prioridad.fromNivel(99);
        System.out.println("Buscar prioridad por nivel 99: " + (p99.isPresent() ? p99.get() : "No encontrado"));
        System.out.println();

        // === ENUM: ESTADOS DE PEDIDO ===
        System.out.println("=== ENUM: ESTADOS DE PEDIDO ===");
        EstadoPedido estado = EstadoPedido.PENDIENTE;
        System.out.println("Estado actual: " + estado);
        System.out.println("Puede pasar a PROCESANDO? " + estado.puedeTransicionar(EstadoPedido.PROCESANDO));
        System.out.println("Puede pasar a ENTREGADO? " + estado.puedeTransicionar(EstadoPedido.ENTREGADO));

        Optional<EstadoPedido> siguiente = estado.siguienteEstado();
        System.out.println("Siguiente estado: " + (siguiente.isPresent() ? siguiente.get() : "No hay siguiente"));
        System.out.println();

        // Simular flujo completo
        System.out.println("Flujo completo de pedido:");
        EstadoPedido actual = EstadoPedido.PENDIENTE;
        System.out.print(actual);
        Optional<EstadoPedido> sig = actual.siguienteEstado();
        while (sig.isPresent()) {
            actual = sig.get();
            System.out.print(" -> " + actual);
            sig = actual.siguienteEstado();
        }
        System.out.println("\n");

        // === OPTIONAL: MANEJO DE VALORES NULOS ===
        System.out.println("=== OPTIONAL: MANEJO DE VALORES NULOS ===");
        Usuario u1 = new Usuario("Juan", "juan@email.com", "555-1234");
        Usuario u2 = new Usuario("Maria", "maria@email.com", null);
        Usuario u3 = new Usuario("Pedro", null, "555-5678");

        System.out.println("Usuario 1: " + u1);
        System.out.println("Usuario 2: " + u2);
        System.out.println("Usuario 3: " + u3);
        System.out.println();

        // === OPTIONAL: OPERACIONES ===
        System.out.println("=== OPTIONAL: OPERACIONES ===");
        RepositorioUsuarios repo = new RepositorioUsuarios();
        repo.agregar(1, u1);
        repo.agregar(2, u2);
        repo.agregar(3, u3);

        // buscarPorId
        System.out.println("Buscando usuario por ID 1...");
        Optional<Usuario> encontrado = repo.buscarPorId(1);
        encontrado.ifPresent(u -> System.out.println("Usuario encontrado: " + u.getNombre()));

        // map para transformar
        encontrado.flatMap(Usuario::getEmail)
                   .map(String::toUpperCase)
                   .ifPresent(email -> System.out.println("Email en mayusculas: " + email));
        System.out.println();

        System.out.println("Buscando usuario por ID 999...");
        Optional<Usuario> noEncontrado = repo.buscarPorId(999);
        String nombre = noEncontrado.map(Usuario::getNombre).orElse("Desconocido");
        System.out.println("Usuario no encontrado. Usando default: " + nombre);
        System.out.println();

        // === OPTIONAL: ENCADENAMIENTO ===
        System.out.println("=== OPTIONAL: ENCADENAMIENTO ===");
        for (int id = 1; id <= 3; id++) {
            int finalId = id;
            Optional<String> email = repo.buscarPorId(id)
                                         .flatMap(Usuario::getEmail);
            if (email.isPresent()) {
                System.out.println("Usuario " + id + " - Email disponible: " + email.get());
            } else {
                System.out.println("Usuario " + id + " - Email NO disponible");
            }
        }
    }
}
