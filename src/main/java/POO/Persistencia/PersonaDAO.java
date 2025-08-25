package POO.Persistencia;

import POO.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {
    private Conexion conexion;

    public PersonaDAO() {
        this.conexion = new Conexion();
    }

    public boolean agregarPersona(String nombre, String apellido, String correo, String tipo) {
        String sqlPersona = "INSERT INTO persona (nombre, apellido, correo, tipo) VALUES (?, ?, ?, ?)";
        String sqlEstudiante = "INSERT INTO estudiante (id) VALUES (?)";
        String sqlProfesor = "INSERT INTO profesor (id) VALUES (?)";

        try (Connection conn = conexion.conectar()) {
            conn.setAutoCommit(false); // 🔹 Inicia la transacción

            try (PreparedStatement stmtPersona = conn.prepareStatement(sqlPersona, Statement.RETURN_GENERATED_KEYS)) {
                stmtPersona.setString(1, nombre);
                stmtPersona.setString(2, apellido);
                stmtPersona.setString(3, correo);
                stmtPersona.setString(4, tipo);

                int filasAfectadas = stmtPersona.executeUpdate();

                if (filasAfectadas > 0) {
                    ResultSet generatedKeys = stmtPersona.getGeneratedKeys();
                    if (generatedKeys.next()) {
                        int idPersona = generatedKeys.getInt(1);

                        String sql = tipo.equalsIgnoreCase("Estudiante") ? sqlEstudiante : sqlProfesor;
                        try (PreparedStatement stmtTipo = conn.prepareStatement(sql)) {
                            stmtTipo.setInt(1, idPersona);
                            stmtTipo.executeUpdate();
                        }
                    }
                }
                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {
            System.err.println("❌ Error de conexión o al agregar persona: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<Object[]> listarPersonas() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, correo, tipo FROM persona";

        try (Connection conn = conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("correo"),
                        rs.getString("tipo")
                });
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar personas: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    public boolean actualizarPersona(int id, String nombre, String apellido, String correo, String tipo) {
        String sql = "UPDATE persona SET nombre = ?, apellido = ?, correo = ?, tipo = ? WHERE id = ?";

        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, apellido);
            stmt.setString(3, correo);
            stmt.setString(4, tipo);
            stmt.setInt(5, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar la persona: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarPersona(int id) {
        String sql = "DELETE FROM persona WHERE id = ?";

        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar la persona: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}