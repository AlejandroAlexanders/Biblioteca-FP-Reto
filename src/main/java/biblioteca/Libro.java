package biblioteca;

/** Modelo inmutable de un libro del catálogo. */
public record Libro(int id, String titulo, String autor,int anio, String prestatario) {
    public boolean disponible() {
        return prestatario == null;
    }
}
