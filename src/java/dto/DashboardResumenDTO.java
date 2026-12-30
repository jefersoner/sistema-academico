package dto;

public class DashboardResumenDTO {

    private int totalEstudiantesActivos;
    private int facultadesConEstudiantes;
    private int escuelasConEstudiantes;
    private double participacionInstitucional;

    public DashboardResumenDTO() {
    }

    public DashboardResumenDTO(int totalEstudiantesActivos,
            int facultadesConEstudiantes,
            int escuelasConEstudiantes,
            double participacionInstitucional) {

        this.totalEstudiantesActivos = totalEstudiantesActivos;
        this.facultadesConEstudiantes = facultadesConEstudiantes;
        this.escuelasConEstudiantes = escuelasConEstudiantes;
        this.participacionInstitucional = participacionInstitucional;
    }

    public int getTotalEstudiantesActivos() {
        return totalEstudiantesActivos;
    }

    public void setTotalEstudiantesActivos(int totalEstudiantesActivos) {
        this.totalEstudiantesActivos = totalEstudiantesActivos;
    }

    public int getFacultadesConEstudiantes() {
        return facultadesConEstudiantes;
    }

    public void setFacultadesConEstudiantes(int facultadesConEstudiantes) {
        this.facultadesConEstudiantes = facultadesConEstudiantes;
    }

    public int getEscuelasConEstudiantes() {
        return escuelasConEstudiantes;
    }

    public void setEscuelasConEstudiantes(int escuelasConEstudiantes) {
        this.escuelasConEstudiantes = escuelasConEstudiantes;
    }

    public double getParticipacionInstitucional() {
        return participacionInstitucional;
    }

    public void setParticipacionInstitucional(double participacionInstitucional) {
        this.participacionInstitucional = participacionInstitucional;
    }
}