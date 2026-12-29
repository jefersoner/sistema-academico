package beans;

public class Usuario {

    private int idUsuario;
    private String nombreUsuario;
    private String contraseniaHash;
    private int estado;

    private Rol rol;

    public Usuario() {
    }

    public Usuario(String nombreUsuario, String contraseniaHash) {
        this.nombreUsuario = nombreUsuario;
        this.contraseniaHash = contraseniaHash;
    }

    public Usuario(int idUsuario, String nombreUsuario,
            String contraseniaHash, int estado, Rol rol) {

        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.contraseniaHash = contraseniaHash;
        this.estado = estado;
        this.rol = rol;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContraseniaHash() {
        return contraseniaHash;
    }

    public void setContraseniaHash(String contraseniaHash) {
        this.contraseniaHash = contraseniaHash;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
    
    

}
