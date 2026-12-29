/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beans;

/**
 *
 * @author JEFERSON
 */
public class Facultad {
    private int idFacultad;
    private String nombreFacultad;
    private String sigla;
    private int estado;

    public Facultad() {
    }

    public Facultad(int idFacultad, String nombreFacultad, String sigla, int estado) {
        this.idFacultad = idFacultad;
        this.nombreFacultad = nombreFacultad;
        this.sigla = sigla;
        this.estado = estado;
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
