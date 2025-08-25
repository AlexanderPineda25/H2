package POO;

import POO.Persistencia.CursosInscritosDAO;
import java.util.ArrayList;
import java.util.List;

public class CursosInscritos implements Servicios {

    private List<Inscripcion> listado = new ArrayList<>();
    private CursosInscritosDAO inscritosDAO = new CursosInscritosDAO();

    public void cargarDatos() {
        this.listado = inscritosDAO.listarInscripciones();
        System.out.println("✅ Datos de inscripciones cargados en memoria.");
    }

    public void guardarInformacion() {
        cargarDatos();
    }

    public boolean inscribir(int estudianteId, int cursoId, int anio, int semestre) {
        return inscritosDAO.inscribirEstudiante(estudianteId, cursoId, anio, semestre);
    }

    public void eliminar(Inscripcion inscripcion) {
        System.out.println("Funcionalidad de eliminar pendiente de implementar correctamente.");
    }

    public void actualizar(Inscripcion inscripcion) {
        System.out.println("Funcionalidad de actualizar pendiente de implementar correctamente.");
    }

    @Override
    public String imprimirPosicion(int posicion) {
        if (posicion >= 0 && posicion < listado.size()) {
            return listado.get(posicion).toString();
        }
        return "❌ Posición no válida. La lista tiene " + listado.size() + " elementos.";
    }

    @Override
    public Integer cantidadActual() {
        return listado.size();
    }

    @Override
    public List<String> imprimirListado() {
        List<String> listadoImpreso = new ArrayList<>();
        for (Inscripcion ins : listado) {
            listadoImpreso.add(ins.toString());
        }
        return listadoImpreso;
    }
}