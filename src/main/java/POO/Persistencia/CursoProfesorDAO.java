package POO.Persistencia;

import POO.Conexion;
import POO.Curso;
import POO.CursoProfesor;
import POO.Facultad;
import POO.Persona;
import POO.Profesor;
import POO.Programa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CursoProfesorDAO {

    public boolean asignarProfesorACurso(int cursoId, int profesorId, int anio, int semestre) {
        String sql = "INSERT INTO cursoprofesor (curso_id, profesor_id, anio, semestre) VALUES (?, ?, ?, ?)";
        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cursoId);
            stmt.setInt(2, profesorId);
            stmt.setInt(3, anio);
            stmt.setInt(4, semestre);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al inscribir al profesor: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarAsignacion(int cursoId, int profesorId) {
        String sql = "DELETE FROM cursoprofesor WHERE curso_id = ? AND profesor_id = ?";

        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cursoId);
            stmt.setInt(2, profesorId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar la asignación: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Método para listar todas las asignaciones
    // Este método es crucial para que la clase CursosProfesores funcione
    // Código de CursoProfesorDAO, solo el método listarCursoProfesores()
// El resto de la clase se mantiene igual.

    public List<CursoProfesor> listarCursoProfesores() {
        List<CursoProfesor> lista = new ArrayList<>();
        // Consulta SQL compleja para obtener todos los datos del objeto CursoProfesor
        String sql = "SELECT " +
                "cp.id AS cp_id, cp.anio, cp.semestre, " +
                "c.id AS curso_id, c.nombre AS curso_nombre, c.activo AS curso_activo, " +
                "pro.id AS programa_id, pro.nombre AS programa_nombre, pro.duracion AS programa_duracion, pro.registro AS programa_registro, " +
                "f.id AS facultad_id, f.nombre AS facultad_nombre, " +
                "pp.id AS decano_id, pp.nombre AS decano_nombre, pp.apellido AS decano_apellido, pp.correo AS decano_correo, " +
                "p.id AS profesor_id, p.nombre AS profesor_nombre, p.apellido AS profesor_apellido, p.correo AS profesor_correo " +
                "FROM CursoProfesor cp " +
                "JOIN Curso c ON cp.curso_id = c.id " +
                "JOIN Profesor prof ON cp.profesor_id = prof.id " +
                "JOIN Persona p ON prof.id = p.id " +
                "JOIN Programa pro ON c.programa_id = pro.id " +
                "JOIN Facultad f ON pro.facultad_id = f.id " +
                "LEFT JOIN Persona pp ON f.decano_id = pp.id";

        try (Connection conn = new Conexion().conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Se crea el objeto Persona para el decano (puede ser null)
                Persona decano = null;
                if (rs.getObject("decano_id") != null) {
                    decano = new Persona(
                            rs.getDouble("decano_id"),
                            rs.getString("decano_nombre"),
                            rs.getString("decano_apellido"),
                            rs.getString("decano_correo")
                    );
                }
                // Se crea el objeto Facultad
                Facultad facultad = new Facultad(
                        rs.getDouble("facultad_id"),
                        rs.getString("facultad_nombre"),
                        decano
                );
                // Se crea el objeto Programa
                Programa programa = new Programa(
                        rs.getInt("programa_id"),
                        rs.getString("programa_nombre"),
                        rs.getDouble("programa_duracion"),
                        rs.getString("programa_registro"),
                        facultad
                );
                // Se crea el objeto Profesor
                Profesor profesor = new Profesor(
                        rs.getDouble("profesor_id"),
                        rs.getString("profesor_nombre"),
                        rs.getString("profesor_apellido"),
                        rs.getString("profesor_correo"),
                        "Profesor"
                );
                // Se crea el objeto Curso
                Curso curso = new Curso(
                        rs.getInt("curso_id"),
                        rs.getString("curso_nombre"),
                        programa,
                        rs.getBoolean("curso_activo")
                );
                // ✅ Se crea el objeto CursoProfesor con el orden y número de parámetros correctos
                CursoProfesor cursoProfesor = new CursoProfesor(
                        profesor,
                        rs.getInt("anio"),
                        rs.getInt("semestre"),
                        curso
                );
                lista.add(cursoProfesor);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar cursos de profesores: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }
}