package org.example.dao;

import org.example.Model.Cliente;
import org.example.Model.Vehiculos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculosDAOImpl implements VehiculosDAO{
    private final Connection connection;

    public VehiculosDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(Vehiculos vehiculos) {
        String sql = "INSERT INTO Vehiculos (ClienteID, Marca, Modelo, Placa, Color, Tipo) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehiculos.getClienteID());
            statement.setString(2, vehiculos.getMarca());
            statement.setString(3, vehiculos.getModelo());
            statement.setString(4, vehiculos.getPlaca());
            statement.setString(2, vehiculos.getColor());
            statement.setString(2, vehiculos.getTipo());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Vehiculos leer(int id) {
        String sql = "SELECT * FROM Vehiculos WHERE VehiculoID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                Vehiculos vehiculos = new Vehiculos();
                vehiculos.setVehiculoID(rs.getInt("VehiculoID"));
                vehiculos.setClienteID(rs.getInt("ClienteID"));
                vehiculos.setMarca(rs.getString("Marca"));
                vehiculos.setModelo(rs.getString("Modelo"));
                vehiculos.setPlaca(rs.getString("Placa"));
                vehiculos.setColor(rs.getString("Color"));
                vehiculos.setTipo(rs.getString("Tipo"));
                return vehiculos;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void actualizar(Vehiculos vehiculos) {
        String sql = "UPDATE Vehiculos SET ClienteID=?, Marca=?, Modelo=?, Placa=?, Color=?, Tipo=? WHERE VehiculoID=?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehiculos.getClienteID());
            statement.setString(2, vehiculos.getMarca());
            statement.setString(3, vehiculos.getModelo());
            statement.setString(4, vehiculos.getPlaca());
            statement.setString(5, vehiculos.getColor());
            statement.setString(6, vehiculos.getTipo());
            statement.setInt(7, vehiculos.getVehiculoID());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM Clientes WHERE VehiculoID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Vehiculos> listar() {
        List<Vehiculos> vehiculosLts = new ArrayList<>();
        String sql = "SELECT * FROM Vehiculos";

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                Vehiculos vehiculo = new Vehiculos();
                vehiculo.setVehiculoID(rs.getInt("VehiculoID"));
                vehiculo.setClienteID(rs.getInt("ClienteID"));
                vehiculo.setMarca(rs.getString("Marca"));
                vehiculo.setModelo(rs.getString("Modelo"));
                vehiculo.setPlaca(rs.getString("Placa"));
                vehiculo.setColor(rs.getString("Color"));
                vehiculo.setTipo(rs.getString("Tipo"));

                vehiculosLts.add(vehiculo);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehiculosLts;
    }

}
