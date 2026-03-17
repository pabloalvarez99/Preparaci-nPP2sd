package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 38: REPRODUCTOR MULTIMEDIA
 * ============================================
 *
 * OBJETIVO: Strategy para procesamiento de diferentes formatos.
 *
 * INSTRUCCIONES:
 * 1. Crear clase ArchivoAudio con:
 *    - Atributos: nombre, formato, duracionSegundos, bitrate, tamanioKB
 *    - getDuracionFormateada(): "MM:SS"
 *
 * 2. Crear interface FormatoStrategy con:
 *    - boolean puedeReproducir(ArchivoAudio archivo)
 *    - void reproducir(ArchivoAudio archivo)
 *    - void pausar()
 *    - void detener()
 *    - String getFormatosCompatibles()
 *    - int getCalidadAudio() // 1-10
 *
 * 3. Crear implementaciones:
 *
 *    MP3Strategy:
 *    - Formatos: .mp3
 *    - Calidad: 7
 *    - reproducir(): "Decodificando MP3...\n♪ Reproduciendo..."
 *
 *    WAVStrategy:
 *    - Formatos: .wav
 *    - Calidad: 10 (sin pérdida)
 *    - reproducir(): "Cargando WAV sin comprimir...\n♪ Reproduciendo HD..."
 *
 *    FLACStrategy:
 *    - Formatos: .flac
 *    - Calidad: 10 (lossless)
 *    - reproducir(): "Decodificando FLAC lossless...\n♪ Reproduciendo Hi-Fi..."
 *
 *    AACStrategy:
 *    - Formatos: .aac, .m4a
 *    - Calidad: 8
 *    - reproducir(): "Decodificando AAC...\n♪ Reproduciendo..."
 *
 *    OGGStrategy:
 *    - Formatos: .ogg
 *    - Calidad: 8
 *    - reproducir(): "Decodificando OGG Vorbis...\n♪ Reproduciendo..."
 *
 * 4. Crear clase ReproductorMusica con:
 *    - ArrayList<FormatoStrategy> formatosSoportados
 *    - ArchivoAudio archivoActual
 *    - FormatoStrategy estrategiaActual
 *    - boolean reproduciendo, boolean pausado
 *
 *    Métodos:
 *    - cargarArchivo(ArchivoAudio a): selecciona estrategia automáticamente
 *    - play()
 *    - pause()
 *    - stop()
 *    - getFormatosSoportados(): lista todos
 *    - agregarSoporteFormato(FormatoStrategy f)
 *    - mostrarInfo()
 *
 * 5. Crear clase PlaylistManager con:
 *    - ArrayList<ArchivoAudio> canciones
 *    - int indiceActual
 *    - siguiente(), anterior(), reproducirTodo()
 *    - filtrarPorFormato(String formato)
 *
 * 6. En el main:
 *    - Crear reproductor con varios formatos
 *    - Cargar playlist con diferentes tipos de archivos
 *    - Reproducir secuencialmente
 *    - Mostrar cuándo cambia de estrategia
 *
 * SALIDA ESPERADA:
 * === REPRODUCTOR DE MÚSICA ===
 *
 * Formatos soportados: MP3, WAV, FLAC, AAC, OGG
 *
 * Cargando playlist...
 * [1] cancion1.mp3 (3:45) - 320kbps
 * [2] tema2.flac (4:20) - 1411kbps
 * [3] track3.ogg (2:55) - 256kbps
 * [4] audio4.wav (5:10) - 1411kbps
 *
 * --- Reproduciendo ---
 *
 * [1/4] cancion1.mp3
 * Estrategia: MP3 (Calidad: 7/10)
 * Decodificando MP3...
 * ♪ Reproduciendo...
 * ▶ 00:00 / 03:45 ━━━━━━━━━━━━━━━━━━━━
 *
 * [Siguiente]
 *
 * [2/4] tema2.flac
 * Cambiando estrategia: FLAC (Calidad: 10/10)
 * Decodificando FLAC lossless...
 * ♪ Reproduciendo Hi-Fi...
 * ▶ 00:00 / 04:20 ━━━━━━━━━━━━━━━━━━━━
 *
 * [Pausa]
 * ⏸ Pausado en 01:30
 *
 * [Continuar]
 * ▶ 01:30 / 04:20 ━━━━━━━━━━━━━━━━━━━━
 */

public class Ejercicio38_ReproductorStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase ArchivoAudio

// TODO: Crear interface FormatoStrategy e implementaciones

// TODO: Crear clase ReproductorMusica

// TODO: Crear clase PlaylistManager
