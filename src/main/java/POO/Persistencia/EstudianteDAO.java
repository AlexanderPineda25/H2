package POO.Persistencia;

import POO.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    public boolean existePersona(int id) {
        String sql = "SELECT id FROM persona WHERE id = ?";
        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next(); // Retorna true si la persona con ese ID existe
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al verificar si existe la persona: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }


    public void agregarEstudiante(int id, int programaId) {
        if (!existePersona(id)) {
            System.out.println("❌ Error: La persona con ID " + id + " no existe.");
            return;
        }

        String sql = "INSERT INTO estudiante (id, programa_id, codigo, activo, promedio) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setInt(2, programaId);
            stmt.setDouble(3, 0.0); // Valor predeterminado para 'codigo'
            stmt.setBoolean(4, true); // Valor predeterminado para 'activo'
            stmt.setDouble(5, 0.0); // Valor predeterminado para 'promedio'

            stmt.executeUpdate();
            System.out.println("✅ Estudiante agregado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al agregar estudiante: " + e.getMessage());
            e.printStackTrace();
        }
    }

// Este es el método completo que debes reemplazar en tu clase EstudianteDAO

    public List<Estudiante> obtenerEstudiantes() {
        List<Estudiante> estudiantes = new ArrayList<>();

        String sql = "SELECT " +
                "e.id AS estudiante_id, e.codigo, e.programa_id, e.activo, e.promedio, " +
                "pe.nombre AS estudiante_nombre, pe.apellido AS estudiante_apellido, pe.correo AS estudiante_correo, " +
                "pr.id AS programa_id, pr.nombre AS programa_nombre, pr.duracion, pr.registro, " +
                "f.id AS facultad_id, f.nombre AS facultad_nombre, " +
                "pp.id AS decano_id, pp.nombre AS decano_nombre, pp.apellido AS decano_apellido, pp.correo AS decano_correo " +
                "FROM Estudiante e " +
                "JOIN Persona pe ON e.id = pe.id " +
                "JOIN Programa pr ON e.programa_id = pr.id " +
                "JOIN Facultad f ON pr.facultad_id = f.id " +
                "LEFT JOIN Persona pp ON f.decano_id = pp.id";

        try (Connection conn = new Conexion().conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Persona decano = null;
                if (rs.getObject("decano_id") != null) {
                    decano = new Persona(
                            rs.getDouble("decano_id"),
                            rs.getString("decano_nombre"),
                            rs.getString("decano_apellido"),
                            rs.getString("decano_correo")
                    );
                }

                Facultad facultad = new Facultad(
                        rs.getDouble("facultad_id"),
                        rs.getString("facultad_nombre"),
                        decano
                );

                Programa programa = new Programa(
                        rs.getInt("programa_id"),
                        rs.getString("programa_nombre"),
                        rs.getDouble("duracion"),
                        rs.getString("registro"),
                        facultad
                );

                Estudiante estudiante = new Estudiante(
                        rs.getDouble("estudiante_id"),
                        rs.getString("estudiante_nombre"),
                        rs.getString("estudiante_apellido"),
                        rs.getString("estudiante_correo"),
                        rs.getDouble("codigo"),
                        programa,
                        rs.getBoolean("activo"),
                        rs.getDouble("promedio")
                );

                estudiantes.add(estudiante);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener estudiantes: " + e.getMessage());
            e.printStackTrace();
        }
        return estudiantes;
    }

    public void actualizarEstudiante(int id, int nuevoProgramaId) {
        String sql = "UPDATE Estudiante SET programa_id = ? WHERE id = ?";
        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, nuevoProgramaId);
            stmt.setInt(2, id);
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("✅ Estudiante actualizado.");
            } else {
                System.out.println("❌ No se encontró el estudiante con ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar estudiante: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void eliminarEstudiante(int id) {
        String sql = "DELETE FROM Estudiante WHERE id = ?";
        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("✅ Estudiante eliminado.");
            } else {
                System.out.println("❌ No se encontró el estudiante con ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar estudiante: " + e.getMessage());
            e.printStackTrace();
        }
    }
}