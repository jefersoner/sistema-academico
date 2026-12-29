package daos;

import beans.Estudiante;
import beans.EstudianteVista;
import config.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDao {

    private EstudianteVista mapearEstudiante(ResultSet rs)
            throws SQLException {

        EstudianteVista e = new EstudianteVista(
                rs.getInt("idestudiante"),
                rs.getString("codigo"),
                rs.getString("nombre_estudiante"),
                rs.getString("apellido_pa"),
                rs.getString("apellido_ma"),
                rs.getString("nombre_completo"),
                rs.getString("dni"),
                rs.getDate("fecha_nac").toLocalDate(),
                rs.getInt("estado"),
                rs.getInt("idescuela"),
                rs.getString("nombre_escuela"),
                rs.getInt("idfacultad"),
                rs.getString("nombre_facultad"),
                rs.getString("foto")
        );

        return e;
    }

    private List<EstudianteVista> ejecutarListado(
            String sql, String... parametros) throws SQLException {

        List<EstudianteVista> lista = new ArrayList<>();

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            for (int i = 0; i < parametros.length; i++) {
                stmt.setString(i + 1, parametros[i]);
            }

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearEstudiante(rs));
                }
            }
        }

        return lista;
    }

    public List<EstudianteVista> listarEstudiantes()
            throws SQLException {

        String sql = "{CALL estudiante_listar()}";

        return ejecutarListado(sql);
    }

    public List<EstudianteVista> buscarPorNombre(String nombre)
            throws SQLException {

        String sql = "{CALL estudiante_buscar_nombre(?)}";

        return ejecutarListado(sql, nombre);
    }

    public List<EstudianteVista> buscarPorDni(String dni)
            throws SQLException {

        String sql = "{CALL estudiante_buscar_dni(?)}";

        return ejecutarListado(sql, dni);
    }

    public EstudianteVista obtenerEstudiante(int idEstudiante)
            throws SQLException {

        String sql = "{CALL estudiante_obtener(?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, idEstudiante);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return mapearEstudiante(rs);
                }
            }
        }

        return null;
    }

    public boolean insertarEstudiante(Estudiante e)
            throws SQLException {

        String sql = "{CALL estudiante_insertar(?,?,?,?,?,?,?,?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, e.getIdEscuela());
            stmt.setString(2, e.getCodigo());
            stmt.setString(3, e.getDni());
            stmt.setString(4, e.getNombreEstudiante());
            stmt.setString(5, e.getApellidoPa());
            stmt.setString(6, e.getApellidoMa());
            stmt.setDate(7, Date.valueOf(e.getFechaNac()));
            stmt.setString(8, e.getFoto());
            stmt.execute();

            return true;
        }
    }

    public boolean actualizarEstudiante(Estudiante e)
            throws SQLException {

        String sql = "{CALL estudiante_actualizar(?,?,?,?,?,?,?,?,?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, e.getIdEstudiante());
            stmt.setInt(2, e.getIdEscuela());
            stmt.setString(3, e.getCodigo());
            stmt.setString(4, e.getDni());
            stmt.setString(5, e.getNombreEstudiante());
            stmt.setString(6, e.getApellidoPa());
            stmt.setString(7, e.getApellidoMa());
            stmt.setDate(8, Date.valueOf(e.getFechaNac()));
            stmt.setString(9, e.getFoto());
            stmt.execute();

            return true;
        }
    }

    public boolean eliminarEstudiante(int idEstudiante)
            throws SQLException {

        String sql = "{CALL estudiante_eliminar(?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, idEstudiante);

            stmt.execute();

            return true;
        }
    }

    public List<EstudianteVista> listarPorFacultad(int idFacultad)
            throws SQLException {

        String sql = "{CALL estudiante_listar_por_facultad(?)}";

        return ejecutarListado(
                sql, String.valueOf(idFacultad));
    }

    public List<EstudianteVista> listarPorEscuela(int idEscuela)
            throws SQLException {

        String sql = "{CALL estudiante_listar_por_escuela(?)}";

        return ejecutarListado(
                sql, String.valueOf(idEscuela));
    }
}
