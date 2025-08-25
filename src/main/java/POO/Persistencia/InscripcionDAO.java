package POO.Persistencia;

import POO.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InscripcionDAO {

    public InscripcionDAO() {
    }

    public boolean inscribirEstudiante(int estudianteId, int cursoId, int anio, int semestre) {
        String sql = "INSERT INTO inscripcion (estudiante_id, curso_id, anio, semestre) VALUES (?, ?, ?, ?)";
        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, estudianteId);
            stmt.setInt(2, cursoId);
            stmt.setInt(3, anio);
            stmt.setInt(4, semestre);

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al inscribir estudiante: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<Object[]> listarInscripciones() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id, estudiante_id, curso_id, anio, semestre FROM inscripcion";
        try (Connection conn = new Conexion().conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Object[]{
                        rs.getInt("id"),
                        rs.getInt("estudiante_id"),
                        rs.getInt("curso_id"),
                        rs.getInt("anio"),
                        rs.getInt("semestre")
                });
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar inscripciones: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    public boolean eliminarInscripcion(int inscripcionId) {
        String sql = "DELETE FROM inscripcion WHERE id = ?";
        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, inscripcionId);
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar inscripción: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}