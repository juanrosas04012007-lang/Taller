package scr;
import scr.model.Book;
import scr.model.User;
import scr.model.Loan;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    private static List<Book> libros = new ArrayList<>();
    private static List<User> usuarios = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        cargarLibrosDesdeTXT("Book.txt");
        
        System.out.print("Ingrese su nombre de usuario: ");
        String nombreUsuario = scanner.nextLine();
        User usuarioActual = buscarOcrearUsuario(nombreUsuario);

        int opcion;
        do {
            System.out.println("\n--- Menú Biblioteca ---");
            System.out.println("1. Listar libros disponibles");
            System.out.println("2. Pedir libro prestado");
            System.out.println("3. Mostrar mis préstamos");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                switch (opcion) {
                    case 1:
                        listarLibrosDisponibles();
                        break;
                    case 2:
                        pedirPrestamo(usuarioActual);
                        break;
                    case 3:
                        mostrarPrestamos(usuarioActual);
                        break;
                    case 4:
                        System.out.println("¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente de nuevo.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine(); // Limpiar el input incorrecto
                opcion = 0;
            }
        } while (opcion != 4);
        scanner.close();
    }
    
    private static void cargarLibrosDesdeTXT(String rutaArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea = br.readLine(); // Saltar la cabecera
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 4) {
                    int id = Integer.parseInt(datos[0].trim());
                    String titulo = datos[1].trim();
                    String autor = datos[2].trim();
                    int stock = Integer.parseInt(datos[3].trim());
                    libros.add(new Book(id, titulo, autor, stock));
                }
            }
        } catch (IOException e) {
            System.err.println("Error al cargar el archivo de texto. Se utilizarán datos de prueba.");
            // Si el archivo no existe o hay un error, crea datos de prueba
            libros.add(new Book(1, "El Quijote", "Miguel de Cervantes", 3));
            libros.add(new Book(2, "Cien Años de Soledad", "Gabriel García Márquez", 5));
        }
    }

    private static User buscarOcrearUsuario(String nombre) {
        return usuarios.stream()
                .filter(u -> u.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElseGet(() -> {
                    int nuevoId = usuarios.size() + 1;
                    User nuevoUsuario = new User(nuevoId, nombre);
                    usuarios.add(nuevoUsuario);
                    return nuevoUsuario;
                });
    }

    private static void listarLibrosDisponibles() {
        System.out.println("\n--- Libros Disponibles ---");
        libros.stream().filter(l -> l.getStock() > 0).forEach(System.out::println);
    }
    
    private static void pedirPrestamo(User usuario) {
        listarLibrosDisponibles();
        System.out.print("Ingrese el ID del libro que desea prestar: ");
        try {
            int idLibro = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            Book libroSeleccionado = libros.stream()
                .filter(l -> l.getId() == idLibro && l.getStock() > 0)
                .findFirst()
                .orElse(null);

            if (libroSeleccionado != null) {
                libroSeleccionado.decrementStock(); // Usar el método correcto
                Loan nuevoPrestamo = new Loan(usuario, libroSeleccionado);
                usuario.getPrestamos().add(nuevoPrestamo);
                System.out.println("✅ ¡Préstamo realizado con éxito!");
                System.out.println(nuevoPrestamo);
            } else {
                System.out.println("❌ Libro no encontrado o no disponible.");
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Entrada no válida. Por favor, ingrese un número de ID.");
            scanner.nextLine(); // Limpiar el input incorrecto
        }
    }

    private static void mostrarPrestamos(User usuario) {
        System.out.println("\n--- Mis Préstamos ---");
        if (usuario.getPrestamos().isEmpty()) {
            System.out.println("No tienes préstamos activos.");
        } else {
            usuario.getPrestamos().forEach(System.out::println);
        }
    }
}