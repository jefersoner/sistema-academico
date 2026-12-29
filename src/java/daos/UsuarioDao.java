package daos;

import beans.Usuario;
import beans.Rol;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import config.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author JEFERSON
 */
public class UsuarioDao {

    public Usuario obtenerUsuario(String nomUsuario)
            throws SQLException {

        String sql = "{call usuario_obtener_login(?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setString(1, nomUsuario);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Rol rol = new Rol(
                            rs.getInt("idrol"),
                            rs.getString("nombre_rol"),
                            rs.getInt("estado_rol")
                    );

                    Usuario usuario = new Usuario(
                            rs.getInt("idusuario"),
                            rs.getString("nombre_usuario"),
                            rs.getString("contrasenia_hash"),
                            rs.getInt("estado"),
                            rol
                    );

                    return usuario;
                }
            }
        }

        return null;
    }

    public boolean insertarPrueba(Usuario u)
            throws SQLException {

        String sql = "INSERT INTO usuario "
                + "(idrol, nombre_usuario, contrasenia_hash, estado) "
                + "VALUES (?,?,?,?)";

        try (Connection c = Conexion.getConexion(); PreparedStatement stmt = c.prepareStatement(sql)) {

            stmt.setInt(1, u.getRol().getIdRol());
            stmt.setString(2, u.getNombreUsuario());
            stmt.setString(3, u.getContraseniaHash());
            stmt.setInt(4, u.getEstado());

            return stmt.executeUpdate() > 0;
        }
    }
}
