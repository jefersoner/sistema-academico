package dto;

public class DashboardDistribucionFacultadDTO {

    private int idFacultad;
    private String nombreFacultad;
    private int totalEstudiantes;

    public DashboardDistribucionFacultadDTO() {
    }

    public DashboardDistribucionFacultadDTO(int idFacultad,
            String nombreFacultad,
            int totalEstudiantes) {

        this.idFacultad = idFacultad;
        this.nombreFacultad = nombreFacultad;
        this.totalEstudiantes = totalEstudiantes;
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

    public int getTotalEstudiantes() {
        return totalEstudiantes;
    }

    public void setTotalEstudiantes(int totalEstudiantes) {
        this.totalEstudiantes = totalEstudiantes;
    }
}