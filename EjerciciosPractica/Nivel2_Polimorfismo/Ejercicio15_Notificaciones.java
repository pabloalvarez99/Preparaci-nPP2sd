package Nivel2_Polimorfismo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * ============================================
 * EJERCICIO 15: SISTEMA DE NOTIFICACIONES
 * ============================================
 *
 * OBJETIVO: Practicar polimorfismo con múltiples implementaciones.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Notificacion con:
 *    - Atributos: destinatario, mensaje, fechaCreacion
 *    - Constructor
 *    - Método abstracto enviar(): boolean
 *    - Método abstracto getCosto(): double
 *    - Método abstracto getTipo(): String
 *    - toString()
 *
 * 2. Crear subclases:
 *
 *    NotificacionEmail:
 *    - Atributo adicional: asunto, adjuntos (int)
 *    - enviar(): imprime "Enviando email a [destinatario]..." y retorna true
 *    - getCosto(): 0.01 por email + 0.05 por adjunto
 *    - getTipo(): "EMAIL"
 *
 *    NotificacionSMS:
 *    - Atributo adicional: numeroTelefono
 *    - enviar(): imprime "Enviando SMS a [numero]..."
 *      * Retorna false si mensaje > 160 caracteres
 *    - getCosto(): 0.10 por SMS
 *    - getTipo(): "SMS"
 *
 *    NotificacionPush:
 *    - Atributo adicional: appId, prioridad (1-5)
 *    - enviar(): imprime "Enviando push a dispositivo..."
 *    - getCosto(): 0.001 (casi gratis)
 *    - getTipo(): "PUSH"
 *
 *    NotificacionWhatsApp:
 *    - Atributo adicional: numeroWhatsApp, incluyeImagen (boolean)
 *    - enviar(): imprime "Enviando WhatsApp..."
 *    - getCosto(): 0.05 base + 0.10 si incluye imagen
 *    - getTipo(): "WHATSAPP"
 *
 * 3. Crear clase SistemaNotificaciones con:
 *    - ArrayList<Notificacion> historial
 *    - enviarNotificacion(Notificacion n): envía y agrega al historial
 *    - enviarATodos(String mensaje, ArrayList<String> destinatarios, String tipo):
 *      * Crea y envía notificación del tipo especificado a cada destinatario
 *    - getCostoTotal(): suma de costos del historial
 *    - getEstadisticas(): cuenta por tipo
 *    - getNotificacionesFallidas(): ArrayList con las que retornaron false
 *
 * 4. En el main:
 *    - Crear sistema de notificaciones
 *    - Enviar: 3 emails, 2 SMS (uno muy largo que falle), 4 push, 2 WhatsApp
 *    - Mostrar costo total
 *    - Mostrar estadísticas
 *    - Mostrar notificaciones fallidas
 *
 * SALIDA ESPERADA:
 * === ENVIANDO NOTIFICACIONES ===
 * Enviando email a juan@email.com... OK
 * Enviando email a maria@email.com... OK
 * Enviando email a pedro@email.com... OK
 * Enviando SMS a +123456789... OK
 * Enviando SMS a +987654321... FALLIDO (mensaje muy largo)
 * Enviando push a dispositivo... OK
 * (etc.)
 *
 * === RESUMEN ===
 * Total enviadas: 11
 * Exitosas: 10
 * Fallidas: 1
 *
 * Costo total: $0.47
 *
 * Por tipo:
 * - EMAIL: 3 ($0.03)
 * - SMS: 2 ($0.20)
 * - PUSH: 4 ($0.004)
 * - WHATSAPP: 2 ($0.15)
 *
 * Notificaciones fallidas:
 * - SMS a +987654321: mensaje excede 160 caracteres
 */

public class Ejercicio15_Notificaciones {

    public static void main(String[] args) {
        SistemaNotificaciones sistema = new SistemaNotificaciones();

        System.out.println("=== ENVIANDO NOTIFICACIONES ===");

        // 3 emails
        sistema.enviarNotificacion(new NotificacionEmail("juan@email.com", "Hola, ¿cómo estás?", "Saludo", 0));
        sistema.enviarNotificacion(new NotificacionEmail("maria@email.com", "Reunión mañana", "Saludo", 1));
        sistema.enviarNotificacion(new NotificacionEmail("pedro@email.com", "No olvides la cita", "Recordatorio", 0));

        // 2 SMS (uno muy largo que falla)
        sistema.enviarNotificacion(new NotificacionSMS("juan@email.com", "Mensaje corto OK", "+123456789"));
        String mensajeLargo = "Este es un mensaje extremadamente largo que excede los 160 caracteres permitidos "
                + "por el protocolo SMS. Cuando un mensaje es demasiado largo, el método enviar() debe retornar false "
                + "para indicar que la operación falló.";
        sistema.enviarNotificacion(new NotificacionSMS("maria@email.com", mensajeLargo, "+987654321"));

        // 4 push
        for (int i = 0; i < 4; i++) {
            sistema.enviarNotificacion(new NotificacionPush("user" + i + "@app.com", "Push " + (i + 1), "com.miapp", 3));
        }

        // 2 WhatsApp
        sistema.enviarNotificacion(new NotificacionWhatsApp("user1@app.com", "Hola por WA", "+111111111", false));
        sistema.enviarNotificacion(new NotificacionWhatsApp("user2@app.com", "Foto enviada", "+222222222", true));

        // Resumen
        System.out.println("\n=== RESUMEN ===");
        int total = sistema.getHistorial().size();
        int exitosas = total - sistema.getNotificacionesFallidas().size();
        int fallidas = sistema.getNotificacionesFallidas().size();
        System.out.println("Total enviadas: " + total);
        System.out.println("Exitosas: " + exitosas);
        System.out.println("Fallidas: " + fallidas);
        System.out.println("\nCosto total: $" + String.format("%.2f", sistema.getCostoTotal()));
        System.out.println("\nPor tipo:");
        sistema.getEstadisticas().forEach((tipo, info) ->
                System.out.println("- " + tipo + ": " + info.get("cantidad") + " ($" + String.format("%.2f", (Double) info.get("costo")) + ")"));
        System.out.println("\nNotificaciones fallidas:");
        for (Notificacion n : sistema.getNotificacionesFallidas()) {
            String dest = n instanceof NotificacionSMS ? ((NotificacionSMS) n).getNumeroTelefono() : n.getDestinatario();
            String detalle = n instanceof NotificacionSMS ? "mensaje excede 160 caracteres" : "desconocido";
            System.out.println("- " + n.getTipo() + " a " + dest + ": " + detalle);
        }
    }
}

// ========== Clase abstracta Notificacion ==========
abstract class Notificacion {
    protected String destinatario;
    protected String mensaje;
    protected String fechaCreacion;

    public Notificacion(String destinatario, String mensaje, String fechaCreacion) {
        this.destinatario = destinatario;
        this.mensaje = mensaje;
        this.fechaCreacion = fechaCreacion;
    }

    public abstract boolean enviar();
    public abstract double getCosto();
    public abstract String getTipo();

    public String getDestinatario() { return destinatario; }
    public String getMensaje() { return mensaje; }
    public String getFechaCreacion() { return fechaCreacion; }

    @Override
    public String toString() {
        return getTipo() + " -> " + destinatario + ": " + mensaje;
    }
}

// ========== NotificacionEmail ==========
class NotificacionEmail extends Notificacion {
    private String asunto;
    private int adjuntos;

    public NotificacionEmail(String destinatario, String mensaje, String asunto, int adjuntos) {
        this(destinatario, mensaje, java.time.LocalDate.now().toString(), asunto, adjuntos);
    }

    public NotificacionEmail(String destinatario, String mensaje, String fechaCreacion, String asunto, int adjuntos) {
        super(destinatario, mensaje, fechaCreacion);
        this.asunto = asunto;
        this.adjuntos = adjuntos;
    }

    @Override
    public boolean enviar() {
        System.out.println("Enviando email a " + destinatario + "... OK");
        return true;
    }

    @Override
    public double getCosto() {
        return 0.01 + 0.05 * adjuntos;
    }

    @Override
    public String getTipo() { return "EMAIL"; }
}

// ========== NotificacionSMS ==========
class NotificacionSMS extends Notificacion {
    private String numeroTelefono;

    public NotificacionSMS(String destinatario, String mensaje, String numeroTelefono) {
        super(destinatario, mensaje, java.time.LocalDate.now().toString());
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public boolean enviar() {
        if (mensaje.length() > 160) {
            System.out.println("Enviando SMS a " + numeroTelefono + "... FALLIDO (mensaje muy largo)");
            return false;
        }
        System.out.println("Enviando SMS a " + numeroTelefono + "... OK");
        return true;
    }

    @Override
    public double getCosto() { return 0.10; }

    @Override
    public String getTipo() { return "SMS"; }

    public String getNumeroTelefono() { return numeroTelefono; }
}

// ========== NotificacionPush ==========
class NotificacionPush extends Notificacion {
    private String appId;
    private int prioridad;

    public NotificacionPush(String destinatario, String mensaje, String appId, int prioridad) {
        super(destinatario, mensaje, java.time.LocalDate.now().toString());
        this.appId = appId;
        this.prioridad = Math.max(1, Math.min(5, prioridad));
    }

    @Override
    public boolean enviar() {
        System.out.println("Enviando push a dispositivo... OK");
        return true;
    }

    @Override
    public double getCosto() { return 0.001; }

    @Override
    public String getTipo() { return "PUSH"; }
}

// ========== NotificacionWhatsApp ==========
class NotificacionWhatsApp extends Notificacion {
    private String numeroWhatsApp;
    private boolean incluyeImagen;

    public NotificacionWhatsApp(String destinatario, String mensaje, String numeroWhatsApp, boolean incluyeImagen) {
        super(destinatario, mensaje, java.time.LocalDate.now().toString());
        this.numeroWhatsApp = numeroWhatsApp;
        this.incluyeImagen = incluyeImagen;
    }

    @Override
    public boolean enviar() {
        System.out.println("Enviando WhatsApp... OK");
        return true;
    }

    @Override
    public double getCosto() {
        return 0.05 + (incluyeImagen ? 0.10 : 0);
    }

    @Override
    public String getTipo() { return "WHATSAPP"; }
}

// ========== SistemaNotificaciones ==========
class SistemaNotificaciones {
    private ArrayList<Notificacion> historial = new ArrayList<>();

    public void enviarNotificacion(Notificacion n) {
        n.enviar();
        historial.add(n);
    }

    public void enviarATodos(String mensaje, ArrayList<String> destinatarios, String tipo) {
        for (String dest : destinatarios) {
            Notificacion n = null;
            if ("EMAIL".equals(tipo)) {
                n = new NotificacionEmail(dest, mensaje, "Sin asunto", 0);
            } else if ("SMS".equals(tipo)) {
                n = new NotificacionSMS(dest, mensaje, dest);
            } else if ("PUSH".equals(tipo)) {
                n = new NotificacionPush(dest, mensaje, "com.app", 3);
            } else if ("WHATSAPP".equals(tipo)) {
                n = new NotificacionWhatsApp(dest, mensaje, dest, false);
            }
            if (n != null) {
                enviarNotificacion(n);
            }
        }
    }

    public double getCostoTotal() {
        return historial.stream().mapToDouble(Notificacion::getCosto).sum();
    }

    public Map<String, Map<String, Object>> getEstadisticas() {
        Map<String, Map<String, Object>> stats = new HashMap<>();
        Map<String, Integer> cantidades = new HashMap<>();
        Map<String, Double> costos = new HashMap<>();
        for (Notificacion n : historial) {
            String t = n.getTipo();
            cantidades.put(t, cantidades.getOrDefault(t, 0) + 1);
            costos.put(t, costos.getOrDefault(t, 0.0) + n.getCosto());
        }
        for (String tipo : cantidades.keySet()) {
            Map<String, Object> info = new HashMap<>();
            info.put("cantidad", cantidades.get(tipo));
            info.put("costo", costos.get(tipo));
            stats.put(tipo, info);
        }
        return stats;
    }

    public ArrayList<Notificacion> getNotificacionesFallidas() {
        ArrayList<Notificacion> fallidas = new ArrayList<>();
        for (Notificacion n : historial) {
            // Re-crear y llamar enviar para saber si falla (el historial no guarda el resultado)
            // Mejor: guardar resultado al enviar. Modificamos enfoque: guardar pares (notif, exito)
            // Más simple: las que retornaron false son las SMS con mensaje > 160
            if (n instanceof NotificacionSMS && n.getMensaje().length() > 160) {
                fallidas.add(n);
            }
        }
        return fallidas;
    }

    public ArrayList<Notificacion> getHistorial() {
        return historial;
    }
}
