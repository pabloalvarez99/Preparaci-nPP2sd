/*
 * EJERCICIO 34 - SOLUCION: Patrones Builder y Observer
 *
 * Implementa:
 * 1. Builder: Computadora con CPU, RAM, almacenamiento, GPU, SO
 * 2. Observer YouTube: CanalYouTube (Subject), Suscriptor (Observer)
 * 3. Observer Bolsa: Accion (Subject), Inversor (Observer)
 * 4. Observer Clima: EstacionMeteorologica, displays
 */

import java.util.*;

// ========================================
// PATRON BUILDER: COMPUTADORA
// ========================================

class Computadora {
    private final String cpu;
    private final int ram;
    private final int almacenamiento;
    private final String gpu;
    private final String sistemaOperativo;

    private Computadora(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.almacenamiento = builder.almacenamiento;
        this.gpu = builder.gpu;
        this.sistemaOperativo = builder.sistemaOperativo;
    }

    @Override
    public String toString() {
        return String.format("Computadora{CPU='%s', RAM=%dGB, Almacenamiento=%dGB, GPU='%s', SO='%s'}",
            cpu, ram, almacenamiento, gpu, sistemaOperativo);
    }

    public static class Builder {
        private final String cpu;
        private int ram = 8;
        private int almacenamiento = 256;
        private String gpu = "Integrada";
        private String sistemaOperativo = "Windows 10";

        public Builder(String cpu) {
            this.cpu = cpu;
        }

        public Builder ram(int ram) {
            this.ram = ram;
            return this;
        }

        public Builder almacenamiento(int almacenamiento) {
            this.almacenamiento = almacenamiento;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder sistemaOperativo(String so) {
            this.sistemaOperativo = so;
            return this;
        }

        public Computadora build() {
            if (ram < 4) {
                throw new IllegalStateException("RAM debe ser minimo 4GB");
            }
            if (almacenamiento < 128) {
                throw new IllegalStateException("Almacenamiento debe ser minimo 128GB");
            }
            return new Computadora(this);
        }
    }
}

// ========================================
// PATRON OBSERVER: YOUTUBE
// ========================================

interface Observer {
    void update(String mensaje);
    String getNombre();
}

class Suscriptor implements Observer {
    private String nombre;

    public Suscriptor(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void update(String mensaje) {
        System.out.println("  " + nombre + " recibio: " + mensaje);
    }

    @Override
    public String getNombre() {
        return nombre;
    }
}

class CanalYouTube {
    private String nombreCanal;
    private List<Observer> suscriptores;

    public CanalYouTube(String nombreCanal) {
        this.nombreCanal = nombreCanal;
        this.suscriptores = new ArrayList<>();
    }

    public void suscribir(Observer observer) {
        suscriptores.add(observer);
        System.out.println("  " + observer.getNombre() + " se suscribio");
    }

    public void desuscribir(Observer observer) {
        suscriptores.remove(observer);
        System.out.println("  " + observer.getNombre() + " se desinscribio");
    }

    public void publicarVideo(String tituloVideo) {
        System.out.println("\nNuevo video: '" + tituloVideo + "'");
        System.out.println("\nNotificaciones enviadas:");

        String mensaje = "Nuevo video disponible - '" + tituloVideo + "'";
        for (Observer suscriptor : suscriptores) {
            suscriptor.update(mensaje);
        }
    }

    public String getNombreCanal() {
        return nombreCanal;
    }
}

// ========================================
// PATRON OBSERVER: BOLSA DE VALORES
// ========================================

interface ObservadorAccion {
    void actualizar(String nombreAccion, double precioAnterior, double precioNuevo);
}

class Inversor implements ObservadorAccion {
    private String nombre;

    public Inversor(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String nombreAccion, double precioAnterior, double precioNuevo) {
        double cambio = precioNuevo - precioAnterior;
        String indicador = cambio > 0 ? "(sube)" : "(baja)";

        System.out.printf("  %s notificado: %s cambio a $%.2f (%+.2f %s)%n",
            nombre, nombreAccion, precioNuevo, cambio, indicador);
    }

    public String getNombre() {
        return nombre;
    }
}

class Accion {
    private String nombre;
    private double precio;
    private List<ObservadorAccion> inversores;

    public Accion(String nombre, double precioInicial) {
        this.nombre = nombre;
        this.precio = precioInicial;
        this.inversores = new ArrayList<>();
    }

    public void registrarInversor(ObservadorAccion inversor) {
        inversores.add(inversor);
    }

    public void removerInversor(ObservadorAccion inversor) {
        inversores.remove(inversor);
    }

    public void cambiarPrecio(double nuevoPrecio) {
        double precioAnterior = this.precio;
        this.precio = nuevoPrecio;

        System.out.printf("\nCambio de precio: $%.2f -> $%.2f%n", precioAnterior, nuevoPrecio);
        for (ObservadorAccion inversor : inversores) {
            inversor.actualizar(nombre, precioAnterior, nuevoPrecio);
        }
    }

    public double getPrecio() {
        return precio;
    }
}

// ========================================
// OBSERVER: ESTACION METEOROLOGICA
// ========================================

interface ObservadorClima {
    void actualizar(double temperatura, int humedad, double presion);
}

class DisplayTemperatura implements ObservadorClima {
    @Override
    public void actualizar(double temperatura, int humedad, double presion) {
        System.out.println("  Display Temperatura: " + temperatura + " C");
    }
}

class DisplayEstadisticas implements ObservadorClima {
    @Override
    public void actualizar(double temperatura, int humedad, double presion) {
        System.out.printf("  Display Estadisticas: Temp=%.1f C, Humedad=%d%%, Presion=%.1f mb%n",
            temperatura, humedad, presion);
    }
}

class EstacionMeteorologica {
    private List<ObservadorClima> observadores = new ArrayList<>();
    private double temperatura;
    private int humedad;
    private double presion;

    public void registrarObservador(ObservadorClima obs) {
        observadores.add(obs);
    }

    public void removerObservador(ObservadorClima obs) {
        observadores.remove(obs);
    }

    public void actualizarMediciones(double temp, int hum, double pres) {
        this.temperatura = temp;
        this.humedad = hum;
        this.presion = pres;
        notificarObservadores();
    }

    private void notificarObservadores() {
        for (ObservadorClima obs : observadores) {
            obs.actualizar(temperatura, humedad, presion);
        }
    }
}

// ========================================
// CLASE PRINCIPAL
// ========================================

public class Ejercicio34_solucion {
    public static void main(String[] args) {
        System.out.println("=== PATRONES BUILDER Y OBSERVER ===\n");

        // BUILDER
        System.out.println("=== PATRON BUILDER: CONSTRUCCION DE COMPUTADORAS ===");

        System.out.println("Construyendo computadora gaming...");
        Computadora gaming = new Computadora.Builder("Intel i9")
            .ram(32)
            .almacenamiento(1000)
            .gpu("RTX 4090")
            .sistemaOperativo("Windows 11")
            .build();
        System.out.println("Computadora Gaming creada:");
        System.out.println(gaming);
        System.out.println();

        System.out.println("Construyendo computadora de oficina...");
        Computadora oficina = new Computadora.Builder("Intel i5")
            .ram(8)
            .almacenamiento(500)
            .build();
        System.out.println("Computadora Oficina creada:");
        System.out.println(oficina);
        System.out.println();

        System.out.println("Construyendo laptop basica...");
        Computadora laptop = new Computadora.Builder("Intel i3")
            .ram(4)
            .sistemaOperativo("Linux")
            .build();
        System.out.println("Laptop creada:");
        System.out.println(laptop);
        System.out.println();

        // OBSERVER - YOUTUBE
        System.out.println("=== PATRON OBSERVER: CANAL DE YOUTUBE ===");

        CanalYouTube canal = new CanalYouTube("TechMaster");
        System.out.println("Canal '" + canal.getNombreCanal() + "' creado\n");

        Suscriptor juan = new Suscriptor("Juan");
        Suscriptor maria = new Suscriptor("Maria");
        Suscriptor carlos = new Suscriptor("Carlos");

        System.out.println("Suscribiendose al canal...");
        canal.suscribir(juan);
        canal.suscribir(maria);
        canal.suscribir(carlos);

        System.out.println("\nPublicando nuevo video...");
        canal.publicarVideo("Tutorial de Java");

        System.out.println("\nMaria se desinscribe del canal...");
        canal.desuscribir(maria);

        System.out.println("\nPublicando otro video...");
        canal.publicarVideo("Patrones de Diseno");
        System.out.println("(Maria NO recibio notificacion - desuscrita)");

        // OBSERVER - BOLSA DE VALORES
        System.out.println("\n=== PATRON OBSERVER: BOLSA DE VALORES ===");

        Accion accionTech = new Accion("TECH", 100.0);
        System.out.printf("Accion '%s' creada con precio inicial: $%.2f%n",
            "TECH", accionTech.getPrecio());

        Inversor ana = new Inversor("Ana");
        Inversor pedro = new Inversor("Pedro");

        System.out.println("\nInversores registrados:");
        accionTech.registrarInversor(ana);
        System.out.println("  Inversor " + ana.getNombre() + " registrado");
        accionTech.registrarInversor(pedro);
        System.out.println("  Inversor " + pedro.getNombre() + " registrado");

        accionTech.cambiarPrecio(105.0);
        accionTech.cambiarPrecio(98.0);
        accionTech.cambiarPrecio(120.0);

        // OBSERVER - ESTACION METEOROLOGICA
        System.out.println("\n=== PATRON OBSERVER: ESTACION METEOROLOGICA ===");

        EstacionMeteorologica estacion = new EstacionMeteorologica();

        DisplayTemperatura displayTemp = new DisplayTemperatura();
        DisplayEstadisticas displayEstadisticas = new DisplayEstadisticas();

        estacion.registrarObservador(displayTemp);
        estacion.registrarObservador(displayEstadisticas);

        System.out.println("\nActualizando mediciones...");
        estacion.actualizarMediciones(25.5, 65, 1013.2);

        System.out.println("\nActualizando mediciones...");
        estacion.actualizarMediciones(23.8, 70, 1012.8);
    }
}
