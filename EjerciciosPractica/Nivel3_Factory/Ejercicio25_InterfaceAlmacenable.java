package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 25: INTERFACE + CLASE ABSTRACTA
 * ============================================
 *
 * OBJETIVO: Combinar interfaces con clases abstractas.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Almacenable con:
 *    - long getTamanioBytes()
 *    - String getFormato()
 *    - String getRutaCompleta()
 *    - boolean esValido()
 *    - void comprimir() 
 *    - double getTamanioMB() // default method: getTamanioBytes() / (1024.0 * 1024.0)
 *
 * 2. Crear clase abstracta Documento implementa Almacenable:
 *    - Atributos: nombre, extension, ruta, fechaCreacion, tamanioBytes
 *    - Implementar métodos comunes de Almacenable
 *    - Método abstracto: String getIcono()
 *    - Método abstracto: void abrir()
 *    - getRutaCompleta(): ruta + "/" + nombre + extension
 *
 * 3. Crear clase Imagen extends Documento:
 *    - Atributos adicionales: ancho, alto, profundidadColor
 *    - getIcono(): "🖼️"
 *    - getFormato(): "imagen/" + extension (ej: "imagen/png")
 *    - esValido(): ancho > 0 && alto > 0
 *    - abrir(): "Abriendo imagen en visor..."
 *    - getResolucion(): ancho + "x" + alto
 *
 * 4. Crear clase Video extends Documento:
 *    - Atributos: duracionSegundos, fps, resolucion
 *    - getIcono(): "🎬"
 *    - getFormato(): "video/" + extension
 *    - esValido(): duracionSegundos > 0
 *    - getDuracionFormateada(): "HH:MM:SS"
 *
 * 5. Crear clase Audio extends Documento:
 *    - Atributos: duracionSegundos, bitrate, artista, album
 *    - getIcono(): "🎵"
 *    - getFormato(): "audio/" + extension
 *    - esValido(): duracionSegundos > 0 && bitrate > 0
 *
 * 6. Crear clase DocumentoTexto extends Documento:
 *    - Atributos: numeroPaginas, palabras, autor
 *    - getIcono(): "📄"
 *    - getFormato(): "document/" + extension
 *    - getPalabrasPorPagina(): palabras / numeroPaginas
 *
 * 7. Crear clase GestorArchivos con:
 *    - ArrayList<Almacenable> archivos
 *    - agregarArchivo(Almacenable a)
 *    - getEspacioTotal(): suma de tamaños
 *    - getArchivosPorFormato(String tipo): filtra por tipo base (imagen, video, etc)
 *    - comprimirTodos()
 *    - getArchivosInvalidos(): ArrayList
 *    - mostrarExplorador(): imprime estructura tipo árbol
 *
 * 8. En el main:
 *    - Crear varios archivos de cada tipo
 *    - Agregar al gestor
 *    - Mostrar explorador con iconos
 *    - Calcular espacio total
 *    - Mostrar por tipo
 *
 * SALIDA ESPERADA:
 * === EXPLORADOR DE ARCHIVOS ===
 * 📁 /home/usuario/documentos
 * ├── 🖼️ foto_vacaciones.jpg (2.5 MB) [1920x1080]
 * ├── 🖼️ logo.png (150 KB) [500x500]
 * ├── 🎬 video_cumple.mp4 (450 MB) [00:05:30]
 * ├── 🎵 cancion.mp3 (4.5 MB) [03:45]
 * ├── 📄 informe.pdf (1.2 MB) [15 páginas]
 * └── 📄 notas.docx (50 KB) [3 páginas]
 *
 * === RESUMEN ===
 * Total archivos: 6
 * Espacio total: 458.4 MB
 *
 * Por tipo:
 * - Imágenes: 2 (2.65 MB)
 * - Videos: 1 (450 MB)
 * - Audio: 1 (4.5 MB)
 * - Documentos: 2 (1.25 MB)
 *
 * Archivos inválidos: 0
 */

public class Ejercicio25_InterfaceAlmacenable {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Almacenable

// TODO: Crear clase abstracta Documento implements Almacenable

// TODO: Crear Imagen, Video, Audio, DocumentoTexto extends Documento

// TODO: Crear clase GestorArchivos
