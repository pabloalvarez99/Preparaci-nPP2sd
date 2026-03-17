package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 136: ARCHIVOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de archivo con tamaño y formato.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Archivo con:
 *    - String getNombre()
 *    - long getTamanioBytes()
 *    - String getExtension()
 *    - String getTipoMime()
 *    - boolean esEditable()
 *
 * 2. Crear implementaciones:
 *    - ArchivoTexto: lineas, getTamanioBytes() estimado por caracteres
 *    - ArchivoImagen: ancho, alto, formato (jpg/png), getTamanioBytes()
 *    - ArchivoAudio: duracionSegundos, bitrate, getTamanioBytes() = duracion*bitrate/8
 *    - ArchivoVideo: duracion, resolucion, getTamanioBytes() estimado
 *    - ArchivoComprimido: ratioCompresion, getTamanioBytes() tamaño comprimido
 *
 * 3. Crear clase Carpeta con:
 *    - ArrayList<Archivo> archivos
 *    - nombre
 *    - agregar(Archivo a)
 *    - getTamanioTotal(): suma getTamanioBytes()
 *    - getPorExtension(String ext): ArrayList
 *    - getArchivoMasGrande(): mayor getTamanioBytes()
 *    - getEditables(): esEditable() true
 *
 * 4. En el main:
 *    - Crear carpeta con 2 texto, 1 imagen, 1 audio
 *    - Mostrar tamaño total y archivo más grande
 *
 * SALIDA ESPERADA:
 * === CARPETA Documentos ===
 * Archivos: 4
 * Tamaño total: 15.2 MB
 * Más grande: video.mp4 (8.5 MB)
 */

public class Ejercicio136_Archivo {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Archivo e implementaciones

// TODO: Crear clase Carpeta
