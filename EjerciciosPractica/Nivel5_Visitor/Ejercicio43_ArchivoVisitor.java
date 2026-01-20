package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 43: VISITOR DE ARCHIVOS
 * ============================================
 *
 * OBJETIVO: Visitor con suma de tamaños y filtrado.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ArchivoVisitor con:
 *    - void visit(Imagen img)
 *    - void visit(Video vid)
 *    - void visit(Audio aud)
 *    - void visit(Documento doc)
 *
 * 2. Crear clase abstracta Archivo:
 *    - Atributos: nombre, extension, tamanioBytes, fechaCreacion
 *    - accept(ArchivoVisitor v)
 *    - getTamanioMB(): tamanioBytes / (1024 * 1024)
 *
 * 3. Crear subclases:
 *
 *    Imagen:
 *    - Atributos: ancho, alto, profundidadBits
 *    - getResolucion(): "1920x1080"
 *
 *    Video:
 *    - Atributos: duracionSegundos, fps, codec
 *    - getDuracionFormato(): "HH:MM:SS"
 *
 *    Audio:
 *    - Atributos: duracionSegundos, bitrate, artista, album
 *    - getDuracionFormato()
 *
 *    Documento:
 *    - Atributos: paginas, palabras, autor
 *
 * 4. Crear VisitorEspacioTotal:
 *    - Suma tamaño de todos los archivos
 *    - getEspacioTotal(): double (en MB)
 *
 * 5. Crear VisitorEspacioPorTipo:
 *    - Espacio usado por cada tipo
 *    - getEspacioImagenes(), getEspacioVideos(), etc.
 *    - getPorcentajes(): qué % ocupa cada tipo
 *
 * 6. Crear VisitorBuscadorGrandes:
 *    - Atributo: umbralMB
 *    - Guarda archivos que superan el umbral
 *    - getArchivosGrandes(): ArrayList
 *
 * 7. Crear VisitorDuracionTotal:
 *    - Suma duración de videos y audios
 *    - getDuracionVideos(): en formato legible
 *    - getDuracionAudios(): en formato legible
 *    - getDuracionTotal(): suma total
 *
 * 8. Crear VisitorExploradorVisual:
 *    - Genera representación visual tipo árbol
 *    - getArbol(): String con estructura
 *
 * 9. En el main:
 *    - Crear colección de archivos variados
 *    - Aplicar visitors
 *    - Mostrar análisis completo
 *
 * SALIDA ESPERADA:
 * === ANÁLISIS DE ARCHIVOS ===
 *
 * Archivos: 20
 *
 * --- Espacio Total ---
 * Total: 15.7 GB
 *
 * --- Por Tipo ---
 * 📷 Imágenes: 2.3 GB (14.6%)
 * 🎬 Videos: 12.1 GB (77.1%)
 * 🎵 Audio: 0.8 GB (5.1%)
 * 📄 Documentos: 0.5 GB (3.2%)
 *
 * --- Archivos Grandes (>500MB) ---
 * 1. pelicula.mp4 - 4.2 GB
 * 2. serie_ep1.mkv - 2.1 GB
 * 3. concierto.mp4 - 1.8 GB
 *
 * --- Duración Total ---
 * Videos: 8h 45m 30s
 * Audio: 12h 20m 15s
 * Total reproducible: 21h 05m 45s
 *
 * --- Estructura ---
 * 📁 Archivos
 * ├── 📷 foto1.jpg (2.5 MB) [1920x1080]
 * ├── 📷 foto2.png (4.1 MB) [3840x2160]
 * ├── 🎬 video1.mp4 (850 MB) [01:23:45]
 * ├── 🎵 cancion.mp3 (4.5 MB) [03:45]
 * └── 📄 informe.pdf (1.2 MB) [15 págs]
 */

public class Ejercicio43_ArchivoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ArchivoVisitor

// TODO: Crear clase abstracta Archivo y subclases

// TODO: Crear todos los visitors
