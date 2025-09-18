package scr;
import scr.model.Book;
import scr.model.User;
import scr.model.Loan;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Book> libros = Book.cargarLibros("c:/Users/SALA 3/Documents/GitHub/Taller/scr/Book.txt");
        List<User> usuarios = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su nombre de usuario: ");
        String nombreUsuario = scanner.nextLine();
        User usuarioActual = User.buscarOcrearUsuario(nombreUsuario, usuarios);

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
                        Book.listarLibrosDisponibles(libros);
                        break;
                    case 2:
                        Loan.pedirPrestamo(usuarioActual, libros, scanner);
                        break;
                    case 3:
                        User.mostrarPrestamos(usuarioActual);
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
}