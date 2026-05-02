package org.example.dao;
import org.example.Model.RegistroLavado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroLavadoDAOImpl implements RegistroLavadoDAO {

    private final Connection connection;

    public RegistroLavadoDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(RegistroLavado registro) {
        String sql = "INSERT INTO RegistrosLavado (VehiculoID, ServicioID, FechaLavado, HoraInicio, HoraFin, PrecioTotal) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, registro.getVehiculoID());
            statement.setInt(2, registro.getServicioID());
            statement.setDate(3, registro.getFechaLavado());
            statement.setTime(4, registro.getHoraInicio());
            statement.setTime(5, registro.getHoraFin());
            statement.setDouble(6, registro.getPrecioTotal());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public RegistroLavado leer(int id) {
        String sql = "SELECT * FROM RegistrosLavado WHERE RegistroID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                RegistroLavado registroLavado = new RegistroLavado();
                registroLavado.setRegistroID(resultSet.getInt("RegistroID"));
                registroLavado.setVehiculoID(resultSet.getInt("VehiculoID"));
                registroLavado.setServicioID(resultSet.getInt("ServicioID"));
                registroLavado.setFechaLavado(resultSet.getDate("FechaLavado"));
                registroLavado.setHoraInicio(resultSet.getTime("HoraInicio"));
                registroLavado.setHoraFin(resultSet.getTime("HoraFin"));
                registroLavado.setPrecioTotal(resultSet.getDouble("PrecioTotal"));
                return registroLavado;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void actualizar(RegistroLavado registro) {
        String sql = "UPDATE RegistrosLavado SET VehiculoID=?, ServicioID=?, FechaLavado=?, HoraInicio=?, HoraFin=?, PrecioTotal=? WHERE RegistroID=?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, registro.getVehiculoID());
            statement.setInt(2, registro.getServicioID());
            statement.setDate(3, registro.getFechaLavado());
            statement.setTime(4, registro.getHoraInicio());
            statement.setTime(5, registro.getHoraFin());
            statement.setDouble(6, registro.getPrecioTotal());
            statement.setInt(7, registro.getRegistroID());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM RegistrosLavado WHERE RegistroID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<RegistroLavado> listar() {
        List<RegistroLavado> registroLts = new ArrayList<>();
        String sql = "SELECT * FROM RegistrosLavado";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                RegistroLavado registro = new RegistroLavado();
                registro.setRegistroID(resultSet.getInt("RegistroID"));
                registro.setVehiculoID(resultSet.getInt("VehiculoID"));
                registro.setServicioID(resultSet.getInt("ServicioID"));
                registro.setFechaLavado(resultSet.getDate("FechaLavado"));
                registro.setHoraInicio(resultSet.getTime("HoraInicio"));
                registro.setHoraFin(resultSet.getTime("HoraFin"));
                registro.setPrecioTotal(resultSet.getDouble("PrecioTotal"));

                registroLts.add(registro);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return registroLts;
    }

}
