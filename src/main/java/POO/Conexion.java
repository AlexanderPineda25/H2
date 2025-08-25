package POO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {
    private static final String URL = "jdbc:h2:./database/cursosdb";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public Connection conectar() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión exitosa a H2");
        } catch (SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }
        return conn;
    }

    // Nuevo método para crear tablas solo si no existen
    public void crearTablas() {
        String sql =
                "CREATE TABLE IF NOT EXISTS persona (" +
                        "  id INT AUTO_INCREMENT PRIMARY KEY," +
                        "  nombre VARCHAR(100) NOT NULL," +
                        "  apellido VARCHAR(100)," +
                        "  correo VARCHAR(100) NOT NULL UNIQUE," +
                        "  tipo VARCHAR(20) NOT NULL" +
                        ");" +

                        "CREATE TABLE IF NOT EXISTS facultad (" +
                        "  id INT AUTO_INCREMENT PRIMARY KEY," +
                        "  nombre VARCHAR(100) NOT NULL," +
                        "  decano_id INT," +
                        "  FOREIGN KEY (decano_id) REFERENCES persona(id) ON DELETE SET NULL" +
                        ");" +

                        "CREATE TABLE IF NOT EXISTS programa (" +
                        "  id INT AUTO_INCREMENT PRIMARY KEY," +
                        "  nombre VARCHAR(100) NOT NULL," +
                        "  duracion DOUBLE," +
                        "  registro DATE," +
                        "  facultad_id INT," +
                        "  FOREIGN KEY (facultad_id) REFERENCES facultad(id) ON DELETE SET NULL" +
                        ");" +

                        "CREATE TABLE IF NOT EXISTS profesor (" +
                        "  id INT PRIMARY KEY," +
                        "  facultad_id INT," +
                        "  tipo_contrato VARCHAR(50)," +
                        "  FOREIGN KEY (id) REFERENCES persona(id) ON DELETE CASCADE," +
                        "  FOREIGN KEY (facultad_id) REFERENCES facultad(id) ON DELETE SET NULL" +
                        ");" +

                        "CREATE TABLE IF NOT EXISTS estudiante (" +
                        "  id INT PRIMARY KEY," +
                        "  codigo DOUBLE," +
                        "  programa_id INT," +
                        "  activo BOOLEAN," +
                        "  promedio DOUBLE," +
                        "  FOREIGN KEY (id) REFERENCES persona(id) ON DELETE CASCADE," +
                        "  FOREIGN KEY (programa_id) REFERENCES programa(id) ON DELETE SET NULL" +
                        ");" +

                        "CREATE TABLE IF NOT EXISTS curso (" +
                        "  id INT AUTO_INCREMENT PRIMARY KEY," +
                        "  nombre VARCHAR(100) NOT NULL," +
                        "  programa_id INT," +
                        "  activo BOOLEAN NOT NULL DEFAULT TRUE," +
                        "  FOREIGN KEY (programa_id) REFERENCES programa(id) ON DELETE SET NULL" +
                        ");" +

                        "CREATE TABLE IF NOT EXISTS cursoprofesor (" +
                        "  curso_id INT NOT NULL," +
                        "  profesor_id INT NOT NULL," +
                        "  anio INT," +
                        "  semestre INT," +
                        "  PRIMARY KEY (curso_id, profesor_id)," +
                        "  FOREIGN KEY (curso_id) REFERENCES curso(id) ON DELETE CASCADE," +
                        "  FOREIGN KEY (profesor_id) REFERENCES profesor(id) ON DELETE CASCADE" +
                        ");" +

                        "CREATE TABLE IF NOT EXISTS inscripcion (" +
                        "  id INT AUTO_INCREMENT PRIMARY KEY," +
                        "  curso_id INT," +
                        "  anio INT," +
                        "  semestre INT," +
                        "  estudiante_id INT," +
                        "  FOREIGN KEY (curso_id) REFERENCES curso(id) ON DELETE CASCADE," +
                        "  FOREIGN KEY (estudiante_id) REFERENCES estudiante(id) ON DELETE CASCADE" +
                        ");";

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement()) {

            String[] sentencias = sql.split(";");
            for (String sentencia : sentencias) {
                if (!sentencia.trim().isEmpty()) {
                    stmt.executeUpdate(sentencia);
                }
            }
            System.out.println("✅ Esquema de base de datos creado/verificado exitosamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al crear las tablas: " + e.getMessage());
        }
    }

    public void insertarDatosIniciales() {
        String sql =
                "INSERT INTO persona (id, nombre, apellido, correo, tipo) VALUES " +
                        "(1,'Alejandro','Piñeros','alejo@gmail.com','Estudiante')," +
                        "(2,'Sofia',NULL,'sofia@gmail.com','Estudiante')," +
                        "(3,'Profe',NULL,'profe@gmail.com','Profesor')," +
                        "(4,'Jose','Leona','jose@gmail.com','Profesor')," +
                        "(5,'Anyelo','Pineda','anyelo@gmail.com','Estudiante');" +
                        "ALTER TABLE persona ALTER COLUMN id RESTART WITH 6;" +

                        "INSERT INTO facultad (id, nombre, decano_id) VALUES" +
                        "(1,'Facultad de Ingeniería',3)," +
                        "(2,'Facultad de Ciencias',4);" +
                        "ALTER TABLE facultad ALTER COLUMN id RESTART WITH 3;" +

                        "INSERT INTO programa (id, nombre, duracion, registro, facultad_id) VALUES" +
                        "(1,'Ingeniería de Sistemas',5,'2020-01-15',1)," +
                        "(2,'Matemáticas',4,'2019-06-10',2);" +
                        "ALTER TABLE programa ALTER COLUMN id RESTART WITH 3;" +

                        "INSERT INTO profesor (id, facultad_id, tipo_contrato) VALUES" +
                        "(3,1,'Tiempo Completo')," +
                        "(4,2,'Medio Tiempo');" +

                        "INSERT INTO estudiante (id, codigo, programa_id, activo, promedio) VALUES" +
                        "(1,2025001,1,TRUE,4.5)," +
                        "(2,2025002,2,TRUE,3.9);" +

                        "INSERT INTO curso (id, nombre, programa_id, activo) VALUES" +
                        "(1, 'Bases de Datos', 1, TRUE)," +
                        "(2, 'Álgebra Lineal', 2, TRUE);" +
                        "ALTER TABLE curso ALTER COLUMN id RESTART WITH 3;" +

                        "INSERT INTO cursoprofesor (curso_id, profesor_id, anio, semestre) VALUES" +
                        "(1,3,2025,1);" +

                        "INSERT INTO inscripcion (id, curso_id, anio, semestre, estudiante_id) VALUES" +
                        "(1,1,2025,1,1);" +
                        "ALTER TABLE inscripcion ALTER COLUMN id RESTART WITH 2;";

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement()) {

            String[] sentencias = sql.split(";");
            for (String sentencia : sentencias) {
                if (!sentencia.trim().isEmpty()) {
                    stmt.executeUpdate(sentencia);
                }
            }
            System.out.println("✅ Datos iniciales insertados exitosamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al insertar datos iniciales: " + e.getMessage());
        }
    }

}
