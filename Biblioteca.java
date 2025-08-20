import java.util.Scanner;

class Libro {
    String titulo;
    String autor;
    String codigo;
    boolean disponible = true;

    Libro(String titulo, String autor, String codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
    }

    void mostrarDatos() {
        System.out.println("[" + codigo + "] " + titulo + " - " + autor + " | Disponible: " + disponible);
    }

    void marcarPrestado() {
        disponible = false;
    }

    void marcarDisponible() {
        disponible = true;
    }
}

class Usuario {
    String nombre;
    String id;
    Libro[] librosPrestados = new Libro[3]; 
    int cantidadPrestados = 0;

    Usuario(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }

    void mostrarDatos() {
        System.out.println("Usuario: " + nombre + " (ID: " + id + ")");
        System.out.println("Libros prestados: " + cantidadPrestados);
    }

    boolean agregarPrestamo(Libro libro) {
        if (cantidadPrestados < 3) {
            librosPrestados[cantidadPrestados] = libro;
            cantidadPrestados++;
            return true;
        } else {
            System.out.println(" Ya tienes el máximo de 3 libros.");
            return false;
        }
    }

    boolean devolverLibro(Libro libro) {
        for (int i = 0; i < cantidadPrestados; i++) {
            if (librosPrestados[i] == libro) {
                
                librosPrestados[i] = librosPrestados[cantidadPrestados - 1];
                librosPrestados[cantidadPrestados - 1] = null;
                cantidadPrestados--;
                return true;
            }
        }
        return false;
    }
}

public class Biblioteca {
    static Scanner sc = new Scanner(System.in);

    static Libro[] libros = new Libro[10];
    static Usuario[] usuarios = new Usuario[10];
    static int numLibros = 0;
    static int numUsuarios = 0;

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n==== MENÚ BIBLIOTECA ====");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Mostrar libros disponibles");
            System.out.println("4. Mostrar usuarios");
            System.out.println("5. Prestar libro");
            System.out.println("6. Devolver libro");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1: registrarLibro(); break;
                case 2: registrarUsuario(); break;
                case 3: mostrarLibrosDisponibles(); break;
                case 4: mostrarUsuarios(); break;
                case 5: prestarLibro(); break;
                case 6: devolverLibro(); break;
                case 0: System.out.println(" Saliendo..."); break;
                default: System.out.println(" Opción no válida.");
            }
        } while (opcion != 0);
    }

    static void registrarLibro() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("Código: ");
        String codigo = sc.nextLine();

        libros[numLibros] = new Libro(titulo, autor, codigo);
        numLibros++;
        System.out.println(" Libro registrado.");
    }

    static void registrarUsuario() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("ID: ");
        String id = sc.nextLine();

        usuarios[numUsuarios] = new Usuario(nombre, id);
        numUsuarios++;
        System.out.println(" Usuario registrado.");
    }

    static void mostrarLibrosDisponibles() {
        System.out.println(" Libros disponibles:");
        for (int i = 0; i < numLibros; i++) {
            if (libros[i].disponible) {
                libros[i].mostrarDatos();
            }
        }
    }

    static void mostrarUsuarios() {
        System.out.println("👥 Usuarios registrados:");
        for (int i = 0; i < numUsuarios; i++) {
            usuarios[i].mostrarDatos();
        }
    }

    static void prestarLibro() {
        System.out.print("ID del usuario: ");
        String id = sc.nextLine();
        Usuario usuario = buscarUsuario(id);

        if (usuario == null) {
            System.out.println(" Usuario no encontrado.");
            return;
        }

        System.out.print("Código del libro: ");
        String codigo = sc.nextLine();
        Libro libro = buscarLibro(codigo);

        if (libro == null || !libro.disponible) {
            System.out.println("⚠ Libro no disponible.");
            return;
        }

        if (usuario.agregarPrestamo(libro)) {
            libro.marcarPrestado();
            System.out.println(" Libro prestado.");
        }
    }

    static void devolverLibro() {
        System.out.print("ID del usuario: ");
        String id = sc.nextLine();
        Usuario usuario = buscarUsuario(id);

        if (usuario == null) {
            System.out.println(" Usuario no encontrado.");
            return;
        }

        System.out.print("Código del libro: ");
        String codigo = sc.nextLine();
        Libro libro = buscarLibro(codigo);

        if (libro == null) {
            System.out.println(" Libro no encontrado.");
            return;
        }

        if (usuario.devolverLibro(libro)) {
            libro.marcarDisponible();
            System.out.println(" Libro devuelto.");
        } else {
            System.out.println(" Ese usuario no tenía ese libro.");
        }
    }

    static Usuario buscarUsuario(String id) {
        for (int i = 0; i < numUsuarios; i++) {
            if (usuarios[i].id.equals(id)) {
                return usuarios[i];
            }
        }
        return null;
    }

    static Libro buscarLibro(String codigo) {
        for (int i = 0; i < numLibros; i++) {
            if (libros[i].codigo.equals(codigo)) {
                return libros[i];
            }
        }
        return null;
    }
}
