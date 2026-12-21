import biblioteca.Biblioteca;
import biblioteca.Libro;

public class BibliotecaTest {
    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro a = b.agregar("Libro A", "Autor A");
        Libro c = b.agregar("Libro B", "Autor B");
        comprobar(a.id() != c.id() && b.listar().size() == 2, "Alta e identificadores únicos");
        comprobar(a.disponible(), "Disponibilidad inicial");
        comprobar(b.prestar(a.id(), "Ana") && !b.listar().get(0).disponible(), "Préstamo");
        comprobar(!b.prestar(a.id(), "Luis"), "Rechazar préstamo duplicado");
        comprobar(!b.eliminar(a.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(a.id()) && b.listar().get(0).disponible(), "Devolución");
        comprobar(!b.devolver(a.id()), "Rechazar devolución duplicada");
        comprobar(b.eliminar(a.id()) && b.listar().size() == 1, "Eliminar libro disponible");
        comprobar(!b.prestar(999, "Ana") && !b.devolver(999) && !b.eliminar(999), "ID inexistente");
        boolean invalido = false;
        try { b.agregar(" ", "Autor"); } catch (IllegalArgumentException ex) { invalido = true; }
        comprobar(invalido && b.listar().size() == 1, "Validación de título vacío");
        // Pruebas del año de publicación (v1.1)
        Libro d = b.agregar("Libro D", "Autor D", 2001);
        comprobar(d.anio() == 2001, "Guardar el año de publicación");
        comprobar(c.anio() == 0, "Año 0 en libros añadidos sin año");
        b.prestar(d.id(), "Ana");
        comprobar(b.listar().get(1).anio() == 2001, "Conservar el año al prestar");
        b.devolver(d.id());
        comprobar(b.listar().get(1).anio() == 2001, "Conservar el año al devolver");
        // Pruebas de la búsqueda por año (v1.2)
        b.agregar("Libro E", "Autor E", 2001);
        b.agregar("Libro F", "Autor F", 1999);
        comprobar(b.buscarPorAnio(1999).size() == 1 && b.buscarPorAnio(1999).get(0).titulo().equals("Libro F"), "Buscar un año con libros");
        comprobar(b.buscarPorAnio(1800).isEmpty(), "Buscar un año sin libros");
        comprobar(b.buscarPorAnio(2001).size() == 2, "Buscar varios libros del mismo año");
        // Pruebas de las estadísticas (v1.3)
        Biblioteca est = new Biblioteca();
        comprobar(est.contarTotal() == 0 && est.contarPrestados() == 0 && est.contarDisponibles() == 0, "Estadísticas de una biblioteca vacía");
        Libro uno = est.agregar("Libro 1", "Autor 1", 2000);
        est.agregar("Libro 2", "Autor 2", 2010);
        est.agregar("Libro 3", "Autor 3", 2020);
        comprobar(est.contarTotal() == 3 && est.contarPrestados() == 0 && est.contarDisponibles() == 3, "Estadísticas con libros sin prestar");
        est.prestar(uno.id(), "Ana");
        comprobar(est.contarPrestados() == 1 && est.contarDisponibles() == 2 && est.contarPrestados() + est.contarDisponibles() == est.contarTotal(), "Estadísticas con libros prestados");
        System.out.println(pruebas + " pruebas superadas.");
    }
}
