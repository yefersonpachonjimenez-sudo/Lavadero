package org.example.dao;

import org.example.Model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

    private final Connection connection;

    public ClienteDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(Cliente cliente) {
        String sql = "INSERT INTO Clientes (Nombre, Apellido, Telefono, Email, Direccion) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, cliente.getNombre());
            statement.setString(2, cliente.getApellido());
            statement.setString(3, cliente.getTelefono());
            statement.setString(4, cliente.getEmail());
            statement.setString(5, cliente.getDirecccion());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Cliente leer(int id) {
        String sql = "SELECT * FROM Clientes WHERE ClienteID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                Cliente cliente = new Cliente();
                cliente.setClienteID(resultSet.getInt("ClienteID"));
                cliente.setNombre(resultSet.getString("Nombre"));
                cliente.setApellido(resultSet.getString("Apellido"));
                cliente.setTelefono(resultSet.getString("Telefono"));
                cliente.setEmail(resultSet.getString("Email"));
                cliente.setDirecccion(resultSet.getString("Direccion"));
                return cliente;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void actualizar(Cliente cliente) {
        String sql = "UPDATE Clientes SET Nombre=?, Apellido=?, Telefono=?, Email=?, Direccion=? WHERE ClienteID=?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, cliente.getNombre());
            statement.setString(2, cliente.getApellido());
            statement.setString(3, cliente.getTelefono());
            statement.setString(4, cliente.getEmail());
            statement.setString(5, cliente.getDirecccion());
            statement.setInt(6, cliente.getClienteID());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM Clientes WHERE ClienteID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Cliente> listar() {
        List<Cliente> clienteLts = new ArrayList<>();
        String sql = "SELECT * FROM Clientes";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Cliente cliente = new Cliente();
                cliente.setClienteID(resultSet.getInt("ClienteID"));
                cliente.setNombre(resultSet.getString("Nombre"));
                cliente.setApellido(resultSet.getString("Apellido"));
                cliente.setTelefono(resultSet.getString("Telefono"));
                cliente.setEmail(resultSet.getString("Email"));
                cliente.setDirecccion(resultSet.getString("Direccion"));

                clienteLts.add(cliente);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clienteLts;
    }
}