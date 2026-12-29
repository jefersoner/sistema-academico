package beans;

public class DashboardEstudiante {

    private int idFacultad;
    private String nombreFacultad;
    private String siglaFacultad;

    private int idEscuela;
    private String nombreEscuela;

    private int estado;
    private int edad;
    private int cantidad;

    public DashboardEstudiante() {
    }

    public DashboardEstudiante(
            int idFacultad,
            String nombreFacultad,
            String siglaFacultad,
            int idEscuela,
            String nombreEscuela,
            int estado,
            int edad,
            int cantidad) {

        this.idFacultad = idFacultad;
        this.nombreFacultad = nombreFacultad;
        this.siglaFacultad = siglaFacultad;
        this.idEscuela = idEscuela;
        this.nombreEscuela = nombreEscuela;
        this.estado = estado;
        this.edad = edad;
        this.cantidad = cantidad;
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

    public String getSiglaFacultad() {
        return siglaFacultad;
    }

    public void setSiglaFacultad(String siglaFacultad) {
        this.siglaFacultad = siglaFacultad;
    }

    public int getIdEscuela() {
        return idEscuela;
    }

    public void setIdEscuela(int idEscuela) {
        this.idEscuela = idEscuela;
    }

    public String getNombreEscuela() {
        return nombreEscuela;
    }

    public void setNombreEscuela(String nombreEscuela) {
        this.nombreEscuela = nombreEscuela;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}