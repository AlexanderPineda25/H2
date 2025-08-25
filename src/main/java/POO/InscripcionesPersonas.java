package POO;

import POO.Persistencia.PersonaDAO;

import java.util.List;

public class InscripcionesPersonas {
    private PersonaDAO personaDAO;

    public InscripcionesPersonas() {
        this.personaDAO = new PersonaDAO();
    }

    public void cargarDatos() {
        List<Object[]> personas = personaDAO.listarPersonas();

        if (personas.isEmpty()) {
            System.out.println("No hay personas registradas en la base de datos.");
        } else {
            System.out.println("--- Listado de Personas ---");
            for (Object[] persona : personas) {
                System.out.println("ID: " + persona[0] +
                        ", Nombre: " + persona[1] +
                        ", Apellido: " + persona[2] +
                        ", Correo: " + persona[3] +
                        ", Tipo: " + persona[4]);
            }
            System.out.println("---------------------------");
        }
    }

    public boolean inscribir(String nombre, String apellido, String correo, String tipo) {
        boolean exito = personaDAO.agregarPersona(nombre, apellido, correo, tipo);
        if (exito) {
            System.out.println("✅ Persona inscrita en la base de datos.");
            return true;
        } else {
            System.out.println("❌ Error al inscribir persona.");
            return false;
        }
    }

    public boolean actualizar(int id, String nuevoNombre, String nuevoApellido, String nuevoCorreo, String nuevoTipo) {
        boolean exito = personaDAO.actualizarPersona(id, nuevoNombre, nuevoApellido, nuevoCorreo, nuevoTipo);
        if (exito) {
            System.out.println("✅ Persona actualizada correctamente.");
            return true;
        } else {
            System.out.println("❌ Error al actualizar persona.");
            return false;
        }
    }

    public boolean eliminar(int id) {
        boolean exito = personaDAO.eliminarPersona(id);
        if (exito) {
            System.out.println("✅ Persona eliminada correctamente.");
            return true;
        } else {
            System.out.println("❌ Error al eliminar persona.");
            return false;
        }
    }
}