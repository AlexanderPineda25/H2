package POO;

import POO.Persistencia.CursoProfesorDAO;
import java.util.ArrayList;
import java.util.List;

public class CursosProfesores implements Servicios {

    private CursoProfesorDAO profesoresDAO;
    private List<CursoProfesor> listado;

    public CursosProfesores() {
        this.profesoresDAO = new CursoProfesorDAO();
        this.listado = new ArrayList<>();
    }

    public boolean inscribir(int cursoId, int profesorId, int anio, int semestre) {
        return profesoresDAO.asignarProfesorACurso(cursoId, profesorId, anio, semestre);
    }

    public void cargarDatos() {
        this.listado = profesoresDAO.listarCursoProfesores();
        System.out.println("✅ Datos de cursos de profesores cargados en memoria.");
    }

    @Override
    public String imprimirPosicion(int posicion) {
        if (posicion >= 0 && posicion < listado.size()) {
            return listado.get(posicion).toString();
        }
        return "❌ Posición inválida";
    }

    @Override
    public Integer cantidadActual() {
        return listado.size();
    }

    @Override
    public List<String> imprimirListado() {
        List<String> listadoImpreso = new ArrayList<>();
        for (CursoProfesor cp : listado) {
            listadoImpreso.add(cp.toString());
        }
        return listadoImpreso;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("📋 Lista de Cursos y Profesores:\n");
        for (CursoProfesor cp : listado) {
            sb.append(cp).append("\n");
        }
        return sb.toString();
    }
}