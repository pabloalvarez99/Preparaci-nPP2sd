package Nivel6_Examen;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    EJERCICIO 51: NEW JURASSIC WORLD                          ║
 * ║                      (RÉPLICA EXACTA DEL EXAMEN)                             ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 *
 * TIEMPO: 90 minutos (parte de 3 horas del examen)
 * PUNTAJE: 0.7 puntos (70% del examen)
 *
 * ════════════════════════════════════════════════════════════════════════════════
 * CONTEXTO
 * ════════════════════════════════════════════════════════════════════════════════
 *
 * Científicos han descubierto un planeta con dinosaurios. Interceptaron datos
 * de una nave alienígena que analiza estos dinosaurios.
 *
 * Existen 4 tipos de dinosaurios:
 * - Tiranosaurio
 * - Triceratops
 * - Velociraptor
 * - Brachiosaurus
 *
 * ATRIBUTOS COMUNES:
 * - id (String)
 * - peso (double, kg)
 * - altura (double, m)
 * - velocidad (double, km/h)
 * - region (String: "Norte" o "Sur")
 *
 * ATRIBUTOS ESPECÍFICOS:
 * ┌───────────────┬─────────────────────────────────────┐
 * │ Especie       │ Característica Extra                │
 * ├───────────────┼─────────────────────────────────────┤
 * │ Tiranosaurio  │ cicatrices (int)                    │
 * │ Triceratops   │ plantaFavorita (Helechos/Cicadáceas)│
 * │ Velociraptor  │ distanciaRecorrida (double, km)     │
 * │ Brachiosaurus │ largoCuello (double, m)             │
 * └───────────────┴─────────────────────────────────────┘
 *
 * FORMATO ARCHIVO fauna.txt:
 * id,especie,peso,altura,velocidad,region,caracteristica_extra
 *
 * Ejemplos:
 * 01-99-FB-88,Tiranosaurio,7312,5.36,31,Norte,4
 * 00-0D-4E-08,Triceratops,8241,2.99,30,Sur,Cicadáceas
 * 00-81-B6-AD,Velociraptor,24,1.99,56,Norte,18812
 * 00-1F-5C-B0,Brachiosaurus,64644,24.75,35,Norte,19.8
 *
 * ════════════════════════════════════════════════════════════════════════════════
 * REQUERIMIENTOS (usar VISITOR obligatorio)
 * ════════════════════════════════════════════════════════════════════════════════
 *
 * 1. Por hemisferio, cantidad de dinosaurios por cada especie.
 *
 * 2. Dinosaurio más pesado, más alto y más veloz (pueden ser diferentes).
 *
 * 3. Dinosaurio con mayor tasa de adaptación:
 *
 *    ┌───────────────┬────────────────────────────────────────────┐
 *    │ Tiranosaurio  │ peso / altura^cicatrices                   │
 *    ├───────────────┼────────────────────────────────────────────┤
 *    │ Triceratops   │ Helechos: (peso * velocidad) / 2           │
 *    │               │ Cicadáceas: (peso * velocidad) / 3         │
 *    ├───────────────┼────────────────────────────────────────────┤
 *    │ Velociraptor  │ distanciaRecorrida / velocidad             │
 *    ├───────────────┼────────────────────────────────────────────┤
 *    │ Brachiosaurus │ (altura - largoCuello) * peso              │
 *    └───────────────┴────────────────────────────────────────────┘
 *
 * ════════════════════════════════════════════════════════════════════════════════
 * ESTRUCTURA DE SOLUCIÓN
 * ════════════════════════════════════════════════════════════════════════════════
 *
 * src/
 * ├── modelo/
 * │   ├── Dinosaurio.java              (abstracta)
 * │   ├── Tiranosaurio.java
 * │   ├── Triceratops.java
 * │   ├── Velociraptor.java
 * │   └── Brachiosaurus.java
 * ├── factory/
 * │   └── DinosaurioFactory.java
 * ├── visitor/
 * │   ├── DinosaurioVisitor.java       (interface)
 * │   ├── VisitorContadorHemisferio.java
 * │   ├── VisitorExtremos.java
 * │   └── VisitorMayorTasa.java
 * ├── sistema/
 * │   ├── Sistema.java                 (interface)
 * │   └── SistemaImpl.java             (singleton)
 * └── App.java
 *
 * ════════════════════════════════════════════════════════════════════════════════
 * IMPLEMENTACIÓN PASO A PASO
 * ════════════════════════════════════════════════════════════════════════════════
 */

// ============================================================================
// PASO 1: Interface Visitor
// ============================================================================

interface DinosaurioVisitor {
    void visit(Tiranosaurio t);
    void visit(Triceratops t);
    void visit(Velociraptor v);
    void visit(Brachiosaurus b);
}

// ============================================================================
// PASO 2: Clase Abstracta Dinosaurio
// ============================================================================

abstract class Dinosaurio {
    protected String id;
    protected double peso;
    protected double altura;
    protected double velocidad;
    protected String region;

    public Dinosaurio(String id, double peso, double altura, double velocidad, String region) {
        this.id = id;
        this.peso = peso;
        this.altura = altura;
        this.velocidad = velocidad;
        this.region = region;
    }

    // Método abstracto para Visitor - CLAVE
    public abstract void accept(DinosaurioVisitor v);

    // Método abstracto para tasa de adaptación
    public abstract double calcularTasaAdaptacion();

    // Getters
    public String getId() { return id; }
    public double getPeso() { return peso; }
    public double getAltura() { return altura; }
    public double getVelocidad() { return velocidad; }
    public String getRegion() { return region; }
}

// ============================================================================
// PASO 3: Subclases de Dinosaurio
// ============================================================================

class Tiranosaurio extends Dinosaurio {
    private int cicatrices;

    public Tiranosaurio(String id, double peso, double altura, double velocidad,
                        String region, int cicatrices) {
        super(id, peso, altura, velocidad, region);
        this.cicatrices = cicatrices;
    }

    @Override
    public void accept(DinosaurioVisitor v) {
        v.visit(this);  // Llama al visit específico para Tiranosaurio
    }

    @Override
    public double calcularTasaAdaptacion() {
        // peso / altura^cicatrices
        if (cicatrices == 0) return peso / altura;
        return peso / Math.pow(altura, cicatrices);
    }

    public int getCicatrices() { return cicatrices; }

    @Override
    public String toString() {
        return "Tiranosaurio[" + id + "] cicatrices=" + cicatrices;
    }
}

class Triceratops extends Dinosaurio {
    private String plantaFavorita;  // "Helechos" o "Cicadáceas"

    public Triceratops(String id, double peso, double altura, double velocidad,
                       String region, String plantaFavorita) {
        super(id, peso, altura, velocidad, region);
        this.plantaFavorita = plantaFavorita;
    }

    @Override
    public void accept(DinosaurioVisitor v) {
        v.visit(this);
    }

    @Override
    public double calcularTasaAdaptacion() {
        // Helechos: (peso * velocidad) / 2
        // Cicadáceas: (peso * velocidad) / 3
        if (plantaFavorita.equals("Helechos")) {
            return (peso * velocidad) / 2;
        } else {
            return (peso * velocidad) / 3;
        }
    }

    public String getPlantaFavorita() { return plantaFavorita; }

    @Override
    public String toString() {
        return "Triceratops[" + id + "] planta=" + plantaFavorita;
    }
}

class Velociraptor extends Dinosaurio {
    private double distanciaRecorrida;

    public Velociraptor(String id, double peso, double altura, double velocidad,
                        String region, double distanciaRecorrida) {
        super(id, peso, altura, velocidad, region);
        this.distanciaRecorrida = distanciaRecorrida;
    }

    @Override
    public void accept(DinosaurioVisitor v) {
        v.visit(this);
    }

    @Override
    public double calcularTasaAdaptacion() {
        // distanciaRecorrida / velocidad
        return distanciaRecorrida / velocidad;
    }

    public double getDistanciaRecorrida() { return distanciaRecorrida; }

    @Override
    public String toString() {
        return "Velociraptor[" + id + "] distancia=" + distanciaRecorrida;
    }
}

class Brachiosaurus extends Dinosaurio {
    private double largoCuello;

    public Brachiosaurus(String id, double peso, double altura, double velocidad,
                         String region, double largoCuello) {
        super(id, peso, altura, velocidad, region);
        this.largoCuello = largoCuello;
    }

    @Override
    public void accept(DinosaurioVisitor v) {
        v.visit(this);
    }

    @Override
    public double calcularTasaAdaptacion() {
        // (altura - largoCuello) * peso
        return (altura - largoCuello) * peso;
    }

    public double getLargoCuello() { return largoCuello; }

    @Override
    public String toString() {
        return "Brachiosaurus[" + id + "] cuello=" + largoCuello;
    }
}

// ============================================================================
// PASO 4: Factory
// ============================================================================

class DinosaurioFactory {

    public Dinosaurio crearDinosaurio(String linea) {
        String[] partes = linea.split(",");

        String id = partes[0];
        String especie = partes[1];
        double peso = Double.parseDouble(partes[2]);
        double altura = Double.parseDouble(partes[3]);
        double velocidad = Double.parseDouble(partes[4]);
        String region = partes[5];
        String extra = partes[6];

        switch (especie) {
            case "Tiranosaurio":
                return new Tiranosaurio(id, peso, altura, velocidad, region,
                        Integer.parseInt(extra));

            case "Triceratops":
                return new Triceratops(id, peso, altura, velocidad, region, extra);

            case "Velociraptor":
                return new Velociraptor(id, peso, altura, velocidad, region,
                        Double.parseDouble(extra));

            case "Brachiosaurus":
                return new Brachiosaurus(id, peso, altura, velocidad, region,
                        Double.parseDouble(extra));

            default:
                return null;
        }
    }
}

// ============================================================================
// PASO 5: Visitors
// ============================================================================

// Visitor 1: Contar por hemisferio y especie
class VisitorContadorHemisferio implements DinosaurioVisitor {
    private int tiraNorte = 0, tiraSur = 0;
    private int triNorte = 0, triSur = 0;
    private int veloNorte = 0, veloSur = 0;
    private int brachiNorte = 0, brachiSur = 0;

    @Override
    public void visit(Tiranosaurio t) {
        if (t.getRegion().equals("Norte")) tiraNorte++;
        else tiraSur++;
    }

    @Override
    public void visit(Triceratops t) {
        if (t.getRegion().equals("Norte")) triNorte++;
        else triSur++;
    }

    @Override
    public void visit(Velociraptor v) {
        if (v.getRegion().equals("Norte")) veloNorte++;
        else veloSur++;
    }

    @Override
    public void visit(Brachiosaurus b) {
        if (b.getRegion().equals("Norte")) brachiNorte++;
        else brachiSur++;
    }

    public void mostrarResultados() {
        System.out.println("\n=== CONTEO POR HEMISFERIO ===");
        System.out.println("HEMISFERIO NORTE:");
        System.out.println("  Tiranosaurio: " + tiraNorte);
        System.out.println("  Triceratops: " + triNorte);
        System.out.println("  Velociraptor: " + veloNorte);
        System.out.println("  Brachiosaurus: " + brachiNorte);
        System.out.println("\nHEMISFERIO SUR:");
        System.out.println("  Tiranosaurio: " + tiraSur);
        System.out.println("  Triceratops: " + triSur);
        System.out.println("  Velociraptor: " + veloSur);
        System.out.println("  Brachiosaurus: " + brachiSur);
    }
}

// Visitor 2: Encontrar extremos (más pesado, más alto, más veloz)
class VisitorExtremos implements DinosaurioVisitor {
    private Dinosaurio masPesado = null;
    private Dinosaurio masAlto = null;
    private Dinosaurio masVeloz = null;

    private void verificarExtremos(Dinosaurio d) {
        if (masPesado == null || d.getPeso() > masPesado.getPeso()) {
            masPesado = d;
        }
        if (masAlto == null || d.getAltura() > masAlto.getAltura()) {
            masAlto = d;
        }
        if (masVeloz == null || d.getVelocidad() > masVeloz.getVelocidad()) {
            masVeloz = d;
        }
    }

    @Override
    public void visit(Tiranosaurio t) { verificarExtremos(t); }

    @Override
    public void visit(Triceratops t) { verificarExtremos(t); }

    @Override
    public void visit(Velociraptor v) { verificarExtremos(v); }

    @Override
    public void visit(Brachiosaurus b) { verificarExtremos(b); }

    public void mostrarResultados() {
        System.out.println("\n=== DINOSAURIOS EXTREMOS ===");
        System.out.println("Más pesado: " + masPesado + " (" + masPesado.getPeso() + " kg)");
        System.out.println("Más alto: " + masAlto + " (" + masAlto.getAltura() + " m)");
        System.out.println("Más veloz: " + masVeloz + " (" + masVeloz.getVelocidad() + " km/h)");
    }
}

// Visitor 3: Mayor tasa de adaptación
class VisitorMayorTasa implements DinosaurioVisitor {
    private Dinosaurio mayorTasa = null;
    private double maxTasa = Double.NEGATIVE_INFINITY;

    private void verificarTasa(Dinosaurio d) {
        double tasa = d.calcularTasaAdaptacion();
        if (tasa > maxTasa) {
            maxTasa = tasa;
            mayorTasa = d;
        }
    }

    @Override
    public void visit(Tiranosaurio t) { verificarTasa(t); }

    @Override
    public void visit(Triceratops t) { verificarTasa(t); }

    @Override
    public void visit(Velociraptor v) { verificarTasa(v); }

    @Override
    public void visit(Brachiosaurus b) { verificarTasa(b); }

    public void mostrarResultados() {
        System.out.println("\n=== MAYOR TASA DE ADAPTACIÓN ===");
        System.out.println("Dinosaurio: " + mayorTasa);
        System.out.println("Tasa: " + maxTasa);
    }
}

// ============================================================================
// PASO 6: Sistema (Singleton)
// ============================================================================

class SistemaJurassic {
    private static SistemaJurassic instance = null;
    private java.util.ArrayList<Dinosaurio> dinosaurios;
    private DinosaurioFactory factory;

    private SistemaJurassic() {
        dinosaurios = new java.util.ArrayList<>();
        factory = new DinosaurioFactory();
    }

    public static SistemaJurassic getInstance() {
        if (instance == null) {
            instance = new SistemaJurassic();
        }
        return instance;
    }

    public void cargarDatos(String archivo) {
        try {
            java.io.BufferedReader br = new java.io.BufferedReader(
                    new java.io.FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                Dinosaurio d = factory.crearDinosaurio(linea);
                if (d != null) {
                    dinosaurios.add(d);
                }
            }
            br.close();
            System.out.println("Dinosaurios cargados: " + dinosaurios.size());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void aplicarVisitor(DinosaurioVisitor visitor) {
        for (Dinosaurio d : dinosaurios) {
            d.accept(visitor);
        }
    }

    // Método auxiliar para evitar ciclos anidados
    public void contarPorHemisferio() {
        VisitorContadorHemisferio v = new VisitorContadorHemisferio();
        aplicarVisitor(v);
        v.mostrarResultados();
    }

    public void encontrarExtremos() {
        VisitorExtremos v = new VisitorExtremos();
        aplicarVisitor(v);
        v.mostrarResultados();
    }

    public void encontrarMayorTasa() {
        VisitorMayorTasa v = new VisitorMayorTasa();
        aplicarVisitor(v);
        v.mostrarResultados();
    }
}

// ============================================================================
// PASO 7: Aplicación Principal
// ============================================================================

public class Ejercicio51_JurassicWorld_COMPLETO {

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║        NEW JURASSIC WORLD             ║");
        System.out.println("╚═══════════════════════════════════════╝");

        // Obtener instancia del sistema (Singleton)
        SistemaJurassic sistema = SistemaJurassic.getInstance();

        // Cargar datos desde archivo
        // Cambiar ruta según tu ubicación del archivo
        sistema.cargarDatos("fauna.txt");

        // Ejecutar los 3 requerimientos
        sistema.contarPorHemisferio();    // Requerimiento 1
        sistema.encontrarExtremos();       // Requerimiento 2
        sistema.encontrarMayorTasa();      // Requerimiento 3
    }
}

/*
 * ════════════════════════════════════════════════════════════════════════════════
 * DIAGRAMA DE CLASES (Dibujar en papel - 20% del puntaje)
 * ════════════════════════════════════════════════════════════════════════════════
 *
 *                         <<interface>>
 *                      DinosaurioVisitor
 *                    ┌───────────────────┐
 *                    │ +visit(Tiranosaurio)
 *                    │ +visit(Triceratops)
 *                    │ +visit(Velociraptor)
 *                    │ +visit(Brachiosaurus)
 *                    └─────────△─────────┘
 *                              │
 *           ┌──────────────────┼──────────────────┐
 *           │                  │                  │
 *    ┌──────┴──────┐   ┌───────┴───────┐   ┌──────┴──────┐
 *    │VisitorConta │   │VisitorExtrem │   │VisitorTasa  │
 *    │   dor       │   │    os        │   │             │
 *    └─────────────┘   └──────────────┘   └─────────────┘
 *
 *
 *                       <<abstract>>
 *                        Dinosaurio
 *                  ┌─────────────────────┐
 *                  │ # id: String        │
 *                  │ # peso: double      │
 *                  │ # altura: double    │
 *                  │ # velocidad: double │
 *                  │ # region: String    │
 *                  ├─────────────────────┤
 *                  │ + accept(Visitor)   │
 *                  │ + calcularTasa()    │
 *                  └─────────△───────────┘
 *                            │
 *        ┌───────────┬───────┴───────┬───────────┐
 *        │           │               │           │
 *  ┌─────┴─────┐ ┌───┴───┐   ┌───────┴───┐ ┌─────┴─────┐
 *  │Tiranosau- │ │Tricer-│   │Veloci-    │ │Brachio-   │
 *  │rio        │ │atops  │   │raptor     │ │saurus     │
 *  ├───────────┤ ├───────┤   ├───────────┤ ├───────────┤
 *  │-cicatrices│ │-planta│   │-distancia │ │-largoCue- │
 *  └───────────┘ └───────┘   └───────────┘ │llo        │
 *                                          └───────────┘
 *
 *
 *                     <<singleton>>
 *                    SistemaJurassic
 *                  ┌─────────────────────┐
 *                  │ - instance {static} │
 *                  │ - dinosaurios: List │
 *                  │ - factory           │
 *                  ├─────────────────────┤
 *                  │ + getInstance()     │
 *                  │ + cargarDatos()     │
 *                  │ + aplicarVisitor()  │
 *                  └─────────────────────┘
 *
 *
 *                   DinosaurioFactory
 *                  ┌─────────────────────┐
 *                  │ + crearDinosaurio() │
 *                  └─────────────────────┘
 *
 * ════════════════════════════════════════════════════════════════════════════════
 */
