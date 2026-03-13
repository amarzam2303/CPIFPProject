import java.util.ArrayList;
import java.util.List;

public class CPIFP {
    private String nombre;
    private String direccion;
    private String telefono;
    private List<Departamento> listaDepartamentos = new ArrayList<Departamento> ();
    private List<Estudiante> listaEstudiantes = new ArrayList<Estudiante> ();

    public Estudiante getEstudiante(final String identificador) {
        // TODO Auto-generated return
        return null;
    }

    public void quitarEstudiantes(final Estudiante p1) {
    }

    public void añadirEstudiante(final Estudiante p1) {
    }

    public List<Estudiante> getListaEstudiantes() {
        // TODO Auto-generated return
        return null;
    }

    public void añadirDepartamento(final Departamento departamento) {
    }

    public Departamento getDepartamento(final String nombre) {
        // TODO Auto-generated return
        return null;
    }

    public void quitarDepartamento(final Departamento departamento) {
    }

    public List<Departamento> getListaDepartamentos() {
        // TODO Auto-generated return
        return null;
    }

    public List<Departamento> getListaDepartamentos() {
        // Automatically generated method. Please delete this comment before entering specific code.
        return this.listaDepartamentos;
    }

    public void setListaDepartamentos(final List<Departamento> value) {
        // Automatically generated method. Please delete this comment before entering specific code.
        this.listaDepartamentos = value;
    }

    public Estudiante getListaEstudiantes() {
        // Automatically generated method. Please delete this comment before entering specific code.
        return this.listaEstudiantes;
    }

    public void setListaEstudiantes(final Estudiante value) {
        // Automatically generated method. Please delete this comment before entering specific code.
        this.listaEstudiantes = value;
    }

}
