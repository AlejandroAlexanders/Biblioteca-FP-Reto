package biblioteca;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Lógica de negocio del catálogo y los préstamos. */
public class Biblioteca {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private int siguienteId = 1;

    public Libro agregar(String titulo, String autor, int anio) {
        Libro libro = new Libro(siguienteId, validar(titulo), validar(autor), anio, null);
        libros.put(siguienteId++, libro);
        return libro;
    }

    public Libro agregar(String titulo, String autor) {
        return agregar(titulo, autor, 0);
    }

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    // Busca los libros de un año de publicación (v1.2)
    public List<Libro> buscarPorAnio(int anio) {
        List<Libro> encontrados = new ArrayList<>();
        // Recorremos todos los libros y guardamos los que son de ese año
        for (Libro libro : libros.values()) {
            if (libro.anio() == anio) {
                encontrados.add(libro);
            }
        }
        return encontrados;
    }

    public boolean prestar(int id, String persona) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), libro.anio(), validar(persona)));
        return true;
    }

    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), libro.anio(), null));
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        return true;
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}
