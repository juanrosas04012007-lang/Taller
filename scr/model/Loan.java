package scr.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Loan {
    private User usuario;
    private Book libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Loan(User usuario, Book libro, LocalDate fechaPrestamo) {
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
    }

    public User getUsuario() { return usuario; }
    public Book getLibro() { return libro; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }

    public static void pedirPrestamo(User usuario, List<Book> libros, Scanner sc) {
        Book.listarLibrosDisponibles(libros);
        System.out.print("Ingrese el ID del libro que desea prestar: ");
        try {
            int idLibro = sc.nextInt();
            sc.nextLine(); // Consumir el salto de línea

            Book libroSeleccionado = libros.stream()
                .filter(l -> l.getId() == idLibro && l.getStock() > 0)
                .findFirst()
                .orElse(null);

            if (libroSeleccionado != null) {
                libroSeleccionado.decrementStock();
                Loan nuevoPrestamo = new Loan(usuario, libroSeleccionado, LocalDate.now());
                usuario.getPrestamos().add(nuevoPrestamo);
                System.out.println("✅ ¡Préstamo realizado con éxito!");
                System.out.println(nuevoPrestamo);
            } else {
                System.out.println("❌ Libro no encontrado o no disponible.");
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Entrada no válida. Por favor, ingrese un número de ID.");
            sc.nextLine(); // Limpiar el input incorrecto
        }
    }

    @Override
    public String toString() {
        return libro.getTitulo() + " - Prestado el " + fechaPrestamo +
                " - Devolver antes del " + getFechaDevolucion();
    }

    public LocalDate getFechaDevolucion() {
        return fechaPrestamo.plusDays(8);
    }
}