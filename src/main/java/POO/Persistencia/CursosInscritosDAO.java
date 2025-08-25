package POO.Persistencia;

import POO.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CursosInscritosDAO {

    public boolean inscribirEstudiante(int estudianteId, int cursoId, int anio, int semestre) {
        String sql = "INSERT INTO Inscripcion (curso_id, estudiante_id, anio, semestre) VALUES (?, ?, ?, ?)";
        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cursoId);
            stmt.setInt(2, estudianteId);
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

    public boolean inscribirCurso(Inscripcion inscripcion) {
        String sql = "INSERT INTO Inscripcion (curso_id, estudiante_id, anio, semestre) VALUES (?, ?, ?, ?)";

        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, inscripcion.getCurso().getId());
            stmt.setInt(2, (int) inscripcion.getEstudiante().getId());
            stmt.setInt(3, inscripcion.getAnio());
            stmt.setInt(4, inscripcion.getSemestre());

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al inscribir curso: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM Inscripcion WHERE id = ?";

        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("✅ Inscripción eliminada correctamente.");
            } else {
                System.out.println("❌ No se encontró la inscripción con ID: " + id);
            }
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar inscripción: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizar(int id, Inscripcion inscripcion) {
        String sql = "UPDATE Inscripcion SET curso_id = ?, anio = ?, semestre = ?, estudiante_id = ? WHERE id = ?";

        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, inscripcion.getCurso().getId());
            stmt.setInt(2, inscripcion.getAnio());
            stmt.setInt(3, inscripcion.getSemestre());
            stmt.setInt(4, (int) inscripcion.getEstudiante().getId());
            stmt.setInt(5, id);

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("✅ Inscripción actualizada con éxito.");
            } else {
                System.out.println("❌ No se encontró la inscripción con ID: " + id);
            }
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar inscripción: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<Inscripcion> listarInscripciones() {
        List<Inscripcion> inscripciones = new ArrayList<>();
        String sql = "SELECT " +
                "i.id AS inscripcion_id, i.anio, i.semestre, " +
                "c.id AS curso_id, c.nombre AS curso_nombre, c.activo AS curso_activo, " +
                "e.id AS estudiante_id, e.codigo, e.activo AS estudiante_activo, e.promedio, " +
                "pe.nombre AS estudiante_nombre, pe.apellido AS estudiante_apellido, pe.correo AS estudiante_correo, " +
                "pr.id AS programa_id, pr.nombre AS programa_nombre, pr.duracion AS programa_duracion, pr.registro AS programa_registro, " +
                "f.id AS facultad_id, f.nombre AS facultad_nombre, " +
                "pp.id AS decano_id, pp.nombre AS decano_nombre, pp.apellido AS decano_apellido, pp.correo AS decano_correo " +
                "FROM Inscripcion i " +
                "JOIN Curso c ON i.curso_id = c.id " +
                "JOIN Estudiante e ON i.estudiante_id = e.id " +
                "JOIN Persona pe ON e.id = pe.id " +
                "JOIN Programa pr ON e.programa_id = pr.id " +
                "JOIN Facultad f ON pr.facultad_id = f.id " +
                "LEFT JOIN Persona pp ON f.decano_id = pp.id";

        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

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
                        rs.getDouble("programa_duracion"),
                        rs.getString("programa_registro"),
                        facultad
                );

                Curso curso = new Curso(
                        rs.getInt("curso_id"),
                        rs.getString("curso_nombre"),
                        programa,
                        rs.getBoolean("curso_activo")
                );

                Estudiante estudiante = new Estudiante(
                        rs.getDouble("estudiante_id"),
                        rs.getString("estudiante_nombre"),
                        rs.getString("estudiante_apellido"),
                        rs.getString("estudiante_correo"),
                        rs.getDouble("codigo"),
                        programa,
                        rs.getBoolean("estudiante_activo"),
                        rs.getDouble("promedio")
                );

                Inscripcion inscripcion = new Inscripcion(
                        curso,
                        rs.getInt("anio"),
                        rs.getInt("semestre"),
                        estudiante
                );

                inscripciones.add(inscripcion);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar inscripciones: " + e.getMessage());
            e.printStackTrace();
        }
        return inscripciones;
    }
}