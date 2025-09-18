package scr.model;

import java.io.*;
import java.util.*;

public class Book {
    private int id;
    private String titulo;
    private String autor;
    private int stock;

    public Book(int id, String titulo, String autor, int stock) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public static List<Book> cargarLibros(String archivo) {
        List<Book> libros = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                int id = Integer.parseInt(datos[0]);
                String titulo = datos[1];
                String autor = datos[2];
                int stock = Integer.parseInt(datos[3]);
                libros.add(new Book(id, titulo, autor, stock));
            }
        } catch (Exception e) {
            System.out.println("Error al cargar el archivo de texto. Se utilizarán datos de prueba.");
            libros.add(new Book(1, "Libro de Prueba", "Autor Prueba", 1));
        }
        return libros;
    }

    public static void listarLibrosDisponibles(List<Book> libros) {
        System.out.println("\n--- Libros Disponibles ---");
        libros.stream().filter(l -> l.getStock() > 0).forEach(System.out::println);
    }

    @Override
    public String toString() {
        return id + ". " + titulo + " - " + autor + " (Stock: " + stock + ")";
    }

    public void decrementStock() {
        if (stock > 0) stock--;
    }
}