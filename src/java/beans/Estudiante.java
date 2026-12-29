
package beans;

import java.time.LocalDate;

/**
 *
 * @author JEFERSON
 */
public class Estudiante {

    private int idEstudiante;
    private int idEscuela;
    private String codigo;
    private String dni;
    private String nombreEstudiante;
    private String apellidoPa;
    private String apellidoMa;
    private LocalDate fechaNac;
    private String foto;
    private int estado;

    public Estudiante() {
    }

    public Estudiante(int idEstudiante, int idEscuela, String codigo, String dni, String nombreEstudiante, String apellidoPa, String apellidoMa, LocalDate fechaNac, int estado) {
        this.idEstudiante = idEstudiante;
        this.idEscuela = idEscuela;
        this.codigo = codigo;
        this.dni = dni;
        this.nombreEstudiante = nombreEstudiante;
        this.apellidoPa = apellidoPa;
        this.apellidoMa = apellidoMa;
        this.fechaNac = fechaNac;
        this.estado = estado;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public int getIdEscuela() {
        return idEscuela;
    }

    public void setIdEscuela(int idEscuela) {
        this.idEscuela = idEscuela;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getApellidoPa() {
        return apellidoPa;
    }

    public void setApellidoPa(String apellidoPa) {
        this.apellidoPa = apellidoPa;
    }

    public String getApellidoMa() {
        return apellidoMa;
    }

    public void setApellidoMa(String apellidoMa) {
        this.apellidoMa = apellidoMa;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
    
    

  
    
}
