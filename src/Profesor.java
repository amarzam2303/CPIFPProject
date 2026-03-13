import java.util.ArrayList;
import java.util.List;

public class Profesor {
    public String nombre;
    public String especialidad;
    private List<Modulo> listaModulos = new ArrayList<Modulo> ();
    private Departamento departamento;
    private Departamento esJefe;

    public void impartir() {
    }

    public List<Modulo> getListaModulos() {
        // Automatically generated method. Please delete this comment before entering specific code.
        return this.listaModulos;
    }

    public void setListaModulos(final List<Modulo> value) {
        // Automatically generated method. Please delete this comment before entering specific code.
        this.listaModulos = value;
    }

    public Departamento getDepartamento() {
        // Automatically generated method. Please delete this comment before entering specific code.
        return this.departamento;
    }

    public void setDepartamento(final Departamento value) {
        // Automatically generated method. Please delete this comment before entering specific code.
        this.departamento = value;
    }

    public Departamento getJefe() {
        // Automatically generated method. Please delete this comment before entering specific code.
        return this.jefe;
    }

    public void setJefe(final Departamento value) {
        // Automatically generated method. Please delete this comment before entering specific code.
        this.jefe = value;
    }

    public void añadirProfesor(final Profesor profesor) {
    }

}
