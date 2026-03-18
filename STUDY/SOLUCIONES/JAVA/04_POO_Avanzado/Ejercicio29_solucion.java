/*
 * EJERCICIO 29 - SOLUCION: Patrones de Diseno - Singleton y Factory
 *
 * Implementa:
 * 1. Singleton ConfiguracionApp (thread-safe)
 * 2. Factory NotificacionFactory (email, sms, push)
 * 3. Factory FiguraFactory (circulo, rectangulo, triangulo)
 */

// ========================================
// PATRON SINGLETON
// ========================================

class ConfiguracionApp {
    private static ConfiguracionApp instance;

    private String appName;
    private String version;
    private boolean debugMode;

    private ConfiguracionApp() {
        this.appName = "MiApp";
        this.version = "1.0.0";
        this.debugMode = true;
    }

    public static synchronized ConfiguracionApp getInstance() {
        if (instance == null) {
            instance = new ConfiguracionApp();
        }
        return instance;
    }

    public String getAppName() { return appName; }
    public String getVersion() { return version; }
    public boolean isDebugMode() { return debugMode; }

    public void setAppName(String appName) { this.appName = appName; }
    public void setVersion(String version) { this.version = version; }
    public void setDebugMode(boolean debugMode) { this.debugMode = debugMode; }

    public void mostrarConfig() {
        System.out.printf("App: %s v%s (Debug: %s)\n", appName, version, debugMode);
    }
}

// ========================================
// PATRON FACTORY: NOTIFICACIONES
// ========================================

interface Notificacion {
    void enviar(String mensaje);
}

class EmailNotificacion implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("[EMAIL] Enviando a destinatarios: " + mensaje);
    }
}

class SMSNotificacion implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("[SMS] Enviando a numeros: " + mensaje);
    }
}

class PushNotificacion implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("[PUSH] Enviando a dispositivos: " + mensaje);
    }
}

class NotificacionFactory {
    public static Notificacion crear(String tipo) {
        switch (tipo.toLowerCase()) {
            case "email":
                return new EmailNotificacion();
            case "sms":
                return new SMSNotificacion();
            case "push":
                return new PushNotificacion();
            default:
                throw new IllegalArgumentException("Tipo de notificacion desconocido: " + tipo);
        }
    }
}

// ========================================
// PATRON FACTORY: FIGURAS GEOMETRICAS
// ========================================

interface Figura {
    double calcularArea();
    void dibujar();
}

class Circulo implements Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public void dibujar() {
        System.out.println("Circulo (radio: " + radio + ")");
    }
}

class Rectangulo implements Figura {
    private double ancho;
    private double alto;

    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }

    @Override
    public void dibujar() {
        System.out.println("Rectangulo (" + ancho + " x " + alto + ")");
    }
}

class Triangulo implements Figura {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public void dibujar() {
        System.out.println("Triangulo (base: " + base + ", altura: " + altura + ")");
    }
}

class FiguraFactory {
    public static Figura crearCirculo(double radio) {
        return new Circulo(radio);
    }

    public static Figura crearRectangulo(double ancho, double alto) {
        return new Rectangulo(ancho, alto);
    }

    public static Figura crearTriangulo(double base, double altura) {
        return new Triangulo(base, altura);
    }
}

// ========================================
// CLASE PRINCIPAL
// ========================================

public class Ejercicio29_solucion {
    public static void main(String[] args) {
        System.out.println("=== PATRONES DE DISENO - SINGLETON Y FACTORY ===\n");

        // SINGLETON
        System.out.println("=== PATRON SINGLETON: CONFIGURACION ===");
        ConfiguracionApp config1 = ConfiguracionApp.getInstance();
        System.out.println("Configuracion inicial:");
        config1.mostrarConfig();
        System.out.println();

        System.out.println("Obteniendo instancia 1...");
        ConfiguracionApp config2 = ConfiguracionApp.getInstance();
        System.out.println("Obteniendo instancia 2...");
        System.out.println("Son la misma instancia? " + (config1 == config2) + " (correcto)");
        System.out.println();

        System.out.println("Actualizando configuracion...");
        config2.setVersion("2.0.0");
        config2.setDebugMode(false);
        System.out.println("Configuracion actualizada:");
        config1.mostrarConfig();
        System.out.println();

        // FACTORY - NOTIFICACIONES
        System.out.println("=== PATRON FACTORY: NOTIFICACIONES ===");

        System.out.println("Enviando notificacion por EMAIL...");
        Notificacion email = NotificacionFactory.crear("email");
        email.enviar("Bienvenido al sistema");
        System.out.println();

        System.out.println("Enviando notificacion por SMS...");
        Notificacion sms = NotificacionFactory.crear("sms");
        sms.enviar("Tu codigo es: 1234");
        System.out.println();

        System.out.println("Enviando notificacion por PUSH...");
        Notificacion push = NotificacionFactory.crear("push");
        push.enviar("Nueva actualizacion disponible");
        System.out.println();

        // FACTORY - FIGURAS
        System.out.println("=== PATRON FACTORY: FIGURAS GEOMETRICAS ===");

        System.out.println("Creando Circulo (radio: 5.0):");
        Figura circulo = FiguraFactory.crearCirculo(5.0);
        circulo.dibujar();
        System.out.printf("Area: %.2f\n\n", circulo.calcularArea());

        System.out.println("Creando Rectangulo (5.0 x 3.0):");
        Figura rectangulo = FiguraFactory.crearRectangulo(5.0, 3.0);
        rectangulo.dibujar();
        System.out.printf("Area: %.2f\n\n", rectangulo.calcularArea());

        System.out.println("Creando Triangulo (base: 4.0, altura: 6.0):");
        Figura triangulo = FiguraFactory.crearTriangulo(4.0, 6.0);
        triangulo.dibujar();
        System.out.printf("Area: %.2f\n\n", triangulo.calcularArea());

        // EJEMPLO PRACTICO: Sistema de alertas
        System.out.println("=== EJEMPLO PRACTICO: SISTEMA DE ALERTAS ===");
        String[] eventos = {"login", "compra", "error"};
        String[] tiposNotif = {"email", "sms", "push"};

        for (int i = 0; i < eventos.length; i++) {
            String evento = eventos[i];
            String tipo = tiposNotif[i];
            System.out.println("Evento: " + evento.toUpperCase());
            Notificacion notif = NotificacionFactory.crear(tipo);
            notif.enviar("Evento " + evento + " detectado");
            System.out.println();
        }
    }
}
