/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beans;

import java.time.LocalDate;

/**
 *
 * @author JEFERSON
 */
public class EstudianteVista {

    private int idEstudiante;
    private String codigo;
    private String nombreEstudiante;
    private String apellidoPa;
    private String apellidoMa;
    private String nombreCompleto;
    private String dni;
    private LocalDate fechaNac;
    private int estado;
    private int idEscuela;
    private String nombreEscuela;
    private int idFacultad;
    private String nombreFacultad;
    private String foto;

    public EstudianteVista() {
    }

    public EstudianteVista(int idEstudiante, String codigo, String nombreEstudiante, String apellidoPa, String apellidoMa, String nombreCompleto, String dni, LocalDate fechaNac, int estado, int idEscuela, String nombreEscuela, int idFacultad, String nombreFacultad, String foto) {
        this.idEstudiante = idEstudiante;
        this.codigo = codigo;
        this.nombreEstudiante = nombreEstudiante;
        this.apellidoPa = apellidoPa;
        this.apellidoMa = apellidoMa;
        this.nombreCompleto = nombreCompleto;
        this.dni = dni;
        this.fechaNac = fechaNac;
        this.estado = estado;
        this.idEscuela = idEscuela;
        this.nombreEscuela = nombreEscuela;
        this.idFacultad = idFacultad;
        this.nombreFacultad = nombreFacultad;
        this.foto = foto;
    }


    

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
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

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
    
    
}
