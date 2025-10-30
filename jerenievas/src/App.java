public class App {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca("Biblioteca Central", 5);

        Libro l1 = new Libro("El Quijote", 2005, "Cervantes");
        Libro l2 = new Libro("1984", 2010, "Orwell");
        Revista r1 = new Revista("National Geographic", 2020, 45);
        Revista r2 = new Revista("Time", 2022, 50);

        b.agregarPublicacion(l1);
        b.agregarPublicacion(l2);
        b.agregarPublicacion(r1);
        b.agregarPublicacion(r2);

        System.out.println("=== Catálogo ===");
        b.mostrarCatalogo();

        System.out.println("\n=== Ordenado por año (descendente) ===");
        b.ordenarPorAnioDesc();
        b.mostrarCatalogo();

        System.out.println("\n=== Búsqueda por título ===");
        Publicacion buscada = b.buscarPorTitulo("1984");
        if (buscada != null) {
            System.out.println("Encontrada: " + buscada.mostrarDatos());
        } else {
            System.out.println("No encontrada");
        }

        IGestionPrestamos usuario = new Usuario("María", 3);
        usuario.agregarPrestamo(l2);
        usuario.agregarPrestamo(r2);

        System.out.println("\n=== Préstamos ===");
        usuario.mostrarPrestamos();
    }
}
