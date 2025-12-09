package cine.modelo;

import java.io.*;
import java.util.*;

public class Cine implements Serializable {
    private List<Sala> salas;
    private List<Cliente> clientes;
    private List<Entrada> entradas;

    public Cine() {
        salas = new ArrayList<>();
        clientes = new ArrayList<>();
        entradas = new ArrayList<>();
    }

    public void agregarSala(Sala sala) {
        salas.add(sala);
    }

    public List<Sala> getSalas() {
        return salas;
    }

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public Cliente login(String email, String contrasena) {
        for (Cliente c : clientes) {
            if (c.getEmail().equals(email) && c.getContrasena().equals(contrasena)) {
                return c;
            }
        }
        return null;
    }

    public void agregarEntrada(Entrada entrada) {
        entradas.add(entrada);
        entrada.getButaca().ocupar();
    }
}
