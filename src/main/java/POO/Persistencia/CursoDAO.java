package POO.Persistencia;

import java.sql.*;
import POO.Conexion;

public class CursoDAO {
    private Conexion conexion;

    public CursoDAO() {
        this.conexion = new Conexion();
    }

    public void agregarCurso(String nombre, int programaId) {
        String sql = "INSERT INTO curso (nombre, programa_id) VALUES (?, ?)";

        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setInt(2, programaId);
            stmt.executeUpdate();
            System.out.println("✅ Curso agregado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al agregar curso: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void listarCursos() {
        String sql = "SELECT id, nombre, programa_id, activo FROM curso";

        try (Connection conn = conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Listado de Cursos ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Nombre: " + rs.getString("nombre") +
                        ", Programa ID: " + rs.getInt("programa_id") +
                        ", Activo: " + (rs.getBoolean("activo") ? "Sí" : "No"));
            }
            System.out.println("-------------------------");
        } catch (SQLException e) {
            System.err.println("❌ Error al listar cursos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void actualizarCurso(int id, String nuevoNombre) {
        String sql = "UPDATE curso SET nombre = ? WHERE id = ?";

        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nuevoNombre);
            stmt.setInt(2, id);
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("✅ Curso actualizado correctamente.");
            } else {
                System.out.println("❌ No se encontró el curso con ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar curso: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void eliminarCurso(int id) {
        String sql = "DELETE FROM curso WHERE id = ?";

        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("✅ Curso eliminado correctamente.");
            } else {
                System.out.println("❌ No se encontró el curso con ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar curso: " + e.getMessage());
            e.printStackTrace();
        }
    }
}