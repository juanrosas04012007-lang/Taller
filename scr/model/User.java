package scr.model;
import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String nombre;
    private List<Loan> prestamos;

    public User(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.prestamos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Loan> getPrestamos() {
        return prestamos;
    }
}