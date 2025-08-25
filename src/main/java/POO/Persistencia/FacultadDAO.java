package POO.Persistencia;

import POO.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FacultadDAO {
    private Conexion conexion;

    public FacultadDAO() {
        this.conexion = new Conexion();
    }

    public boolean agregarFacultad(String nombre) {
        String sql = "INSERT INTO facultad (nombre) VALUES (?)";

        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, nombre);
            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0) {
                // Opcional: obtener el ID auto-generado si se necesita
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idGenerado = rs.getInt(1);
                        System.out.println("✅ Facultad agregada correctamente con ID: " + idGenerado);
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al agregar facultad: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public List<Object[]> listarFacultades() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, decano_id FROM facultad";

        try (Connection conn = conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("decano_id")
                });
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar facultades: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    public boolean actualizarFacultad(int id, String nuevoNombre) {
        String sql = "UPDATE facultad SET nombre = ? WHERE id = ?";

        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nuevoNombre);
            stmt.setInt(2, id);

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("✅ Facultad con ID " + id + " actualizada.");
            } else {
                System.out.println("❌ No se encontró la facultad con ID " + id + ".");
            }
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar la facultad: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarFacultad(int id) {
        String sql = "DELETE FROM facultad WHERE id = ?";

        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("✅ Facultad eliminada correctamente.");
            } else {
                System.out.println("❌ No se encontró la facultad con ID: " + id);
            }
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar la facultad: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}