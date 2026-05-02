package org.example.dao;

import org.example.Model.Servicios;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiciosDAOImpl implements ServiciosDAO{

    private final Connection connection;

    public ServiciosDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(Servicios servicios) {
        String sql = "INSERT INTO Servicios (Nombre, Precio) VALUES (?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, servicios.getNombre());
            ps.setDouble(2, servicios.getPrecio());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Servicios leer(int id) {
        String sql = "SELECT * FROM Servicios WHERE ServicioID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                Servicios servicios = new Servicios();
                servicios.setServicioID(rs.getInt("ServicioID"));
                servicios.setNombre(rs.getString("Nombre"));
                servicios.setPrecio(rs.getDouble("Precio"));
                return servicios;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void actualizar(Servicios servicios) {
        String sql = "UPDATE Servicios SET Nombre=?, Precio=? WHERE ServicioID=?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, servicios.getNombre());
            statement.setDouble(2, servicios.getPrecio());
            statement.setInt(3, servicios.getServicioID());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM Servicios WHERE ServicioID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Servicios> listar() {
        List<Servicios> serviciosLts = new ArrayList<>();
        String sql = "SELECT * FROM Servicios";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Servicios servicios = new Servicios();
                servicios.setServicioID(rs.getInt("ServicioID"));
                servicios.setNombre(rs.getString("Nombre"));
                servicios.setPrecio(rs.getDouble("Precio"));

                serviciosLts.add(servicios);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return serviciosLts;
    }

}
