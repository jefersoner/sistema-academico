package beans;

/**
 *
 * @author JEFERSON
 */
public class Escuela {

    private int idEscuela;
    private Facultad facultad;
    private String nombreEscuela;
    private String sigla;
    private int estado;

    public Escuela() {
    }

    public Escuela(int idEscuela, Facultad facultad, String nombreEscuela, String sigla, int estado) {
        this.idEscuela = idEscuela;
        this.facultad = facultad;
        this.nombreEscuela = nombreEscuela;
        this.sigla = sigla;
        this.estado = estado;
    }

    public int getIdEscuela() {
        return idEscuela;
    }

    public void setIdEscuela(int idEscuela) {
        this.idEscuela = idEscuela;
    }

    public Facultad getFacultad() {
        return facultad;
    }

    public void setFacultad(Facultad facultad) {
        this.facultad = facultad;
    }

    public String getNombreEscuela() {
        return nombreEscuela;
    }

    public void setNombreEscuela(String nombreEscuela) {
        this.nombreEscuela = nombreEscuela;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

}
