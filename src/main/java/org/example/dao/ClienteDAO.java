package org.example.dao;

import org.example.Model.Cliente;

import java.awt.*;
import java.util.List;

public interface ClienteDAO {
    void crear(Cliente cliente);
    Cliente leer(int clienteID);
    void actualizar(Cliente cliente);
    void eliminar(int clienteID);
    List<Cliente> listar();
}
