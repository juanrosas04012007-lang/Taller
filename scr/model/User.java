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

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public List<Loan> getPrestamos() { return prestamos; }

    public static User buscarOcrearUsuario(String nombre, List<User> usuarios) {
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

    public static void mostrarPrestamos(User usuario) {
        System.out.println("\n--- Mis Préstamos ---");
        if (usuario.getPrestamos().isEmpty()) {
            System.out.println("No tienes préstamos activos.");
        } else {
            usuario.getPrestamos().forEach(System.out::println);
        }
    }
}