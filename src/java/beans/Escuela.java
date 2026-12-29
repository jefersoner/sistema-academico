package beans;

/**
 *
 * @author JEFERSON
 */
public class Escuela {

    private int idEscuela;
    private int idFacultad;
    private String nombreFacultad;
    private String nombreEscuela;
    private String sigla;
    private int estado;

    public Escuela() {
    }

    public Escuela(int idEscuela, int idFacultad, String nombreEscuela, String sigla, int estado) {
        this.idEscuela = idEscuela;
        this.idFacultad = idFacultad;
        this.nombreEscuela = nombreEscuela;
        this.sigla = sigla;
        this.estado = estado;
    }
    
    
    
    public Escuela(int idEscuela, int idFacultad, String nombreFacultad, String nombreEscuela, String sigla, int estado) {
        this.idEscuela = idEscuela;
        this.idFacultad = idFacultad;
        this.nombreFacultad = nombreFacultad;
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

    public int getIdFacultad() {
        return idFacultad;
    }

    public void setIdFacultad(int idFacultad) {
        this.idFacultad = idFacultad;
    }

    public String getNombreFacultad() {
        return nombreFacultad;
    }

    public void setNombreFacultad(String nombreFacultad) {
        this.nombreFacultad = nombreFacultad;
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
