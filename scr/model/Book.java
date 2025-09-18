package scr.model;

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

    public void decrementStock() {
        if (this.stock > 0) {
            this.stock--;
        }
    }

    @Override
    public String toString() {
        return String.format("ID: "+id+" \nTítulo: "+titulo+"\nAutor: " +autor+ "\nStock: "+stock);
    }
}