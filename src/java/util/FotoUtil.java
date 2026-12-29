package util;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import java.util.Iterator;
import java.util.UUID;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;

public class FotoUtil {

    private static final Path CARPETA = Path.of(
            System.getProperty(
                    "academico.fotos",
                    "C:/SistemaAcademico/fotos"
            )
    );

    private FotoUtil() {
    }

    public static String validarImagen(byte[] datos)
            throws IOException {

        try (ImageInputStream entrada =
                ImageIO.createImageInputStream(
                        new ByteArrayInputStream(datos))) {

            if (entrada == null) {
                throw new IOException("Imagen inválida.");
            }

            Iterator<ImageReader> lectores =
                    ImageIO.getImageReaders(entrada);

            if (!lectores.hasNext()) {
                throw new IOException("El archivo no es una imagen.");
            }

            ImageReader lector = lectores.next();

            try {

                lector.setInput(entrada);

                String formato = lector.getFormatName();

                if (!formato.equalsIgnoreCase("JPEG")
                        && !formato.equalsIgnoreCase("PNG")) {

                    throw new IOException(
                            "Solo se permiten imágenes JPG y PNG.");
                }

                int ancho = lector.getWidth(0);
                int alto = lector.getHeight(0);

                if (ancho > 4000 || alto > 4000
                        || (long) ancho * alto > 8000000) {

                    throw new IOException(
                            "Las dimensiones de la imagen son demasiado grandes.");
                }

                lector.read(0);

                return formato.equalsIgnoreCase("PNG")
                        ? ".png" : ".jpg";

            } finally {

                lector.dispose();
            }
        }
    }

    public static String guardarFoto(byte[] datos)
            throws IOException {

        String extension = validarImagen(datos);

        String nombre = UUID.randomUUID().toString()
                + extension;

        Files.createDirectories(CARPETA);

        Path archivo = CARPETA.resolve(nombre);

        Files.write(archivo, datos,
                StandardOpenOption.CREATE_NEW);

        return nombre;
    }

    public static Path obtenerArchivo(String nombre)
            throws IOException {

        if (nombre == null
                || !nombre.matches("[a-f0-9-]{36}\\.(jpg|png)")) {

            throw new IOException(
                    "Nombre de fotografía inválido.");
        }

        return CARPETA.resolve(nombre);
    }

    public static void eliminarFoto(String nombre)
            throws IOException {

        if (nombre != null) {

            Files.deleteIfExists(obtenerArchivo(nombre));
        }
    }
}