package scr.model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Loan {
    private User usuario;
    private Book libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Loan(User usuario, Book libro) {
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = this.fechaPrestamo.plusDays(8);
    }

    public User getUsuario() {
        return usuario;
    }

    public Book getLibro() {
        return libro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("Libro: "+libro.getTitulo()+"\nPrestado a: "+usuario.getNombre()+"\nFecha Préstamo: "+fechaPrestamo.format(formatter)+"\nFecha Devolución: "+fechaDevolucion.format(formatter));
    }
}