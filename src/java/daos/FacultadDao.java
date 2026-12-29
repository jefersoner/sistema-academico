package daos;

import beans.Facultad;
import config.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FacultadDao {

    private Facultad mapearFacultad(ResultSet rs)
            throws SQLException {

        return new Facultad(
                rs.getInt("idfacultad"),
                rs.getString("nombre_facultad"),
                rs.getString("sigla"),
                rs.getInt("estado"));
    }

    private List<Facultad> ejecutarListado(
            String sql, String... parametros) throws SQLException {

        List<Facultad> lista = new ArrayList<>();

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            for (int i = 0; i < parametros.length; i++) {
                stmt.setString(i + 1, parametros[i]);
            }

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearFacultad(rs));
                }
            }
        }

        return lista;
    }

    public List<Facultad> listarFacultades()
            throws SQLException {

        String sql = "{CALL facultad_listar()}";

        return ejecutarListado(sql);
    }

    public List<Facultad> listarFacultadesActivas()
            throws SQLException {

        String sql = "{CALL facultad_listar_activas()}";

        return ejecutarListado(sql);
    }

    public List<Facultad> buscarFacultades(String busqueda)
            throws SQLException {

        String sql = "{CALL facultad_buscar(?)}";

        return ejecutarListado(sql, busqueda);
    }

    public Facultad obtenerFacultad(int idFacultad)
            throws SQLException {

        String sql = "{CALL facultad_obtener(?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, idFacultad);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return mapearFacultad(rs);
                }
            }
        }

        return null;
    }

    public boolean insertarFacultad(Facultad f)
            throws SQLException {

        String sql = "{CALL facultad_insertar(?,?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setString(1, f.getNombreFacultad());
            stmt.setString(2, f.getSigla());

            stmt.execute();

            return true;
        }
    }

    public boolean actualizarFacultad(Facultad f)
            throws SQLException {

        String sql = "{CALL facultad_actualizar(?,?,?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, f.getIdFacultad());
            stmt.setString(2, f.getNombreFacultad());
            stmt.setString(3, f.getSigla());

            stmt.execute();

            return true;
        }
    }

    public boolean eliminarFacultad(int idFacultad)
            throws SQLException {

        String sql = "{CALL facultad_eliminar(?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, idFacultad);

            stmt.execute();

            return true;
        }
    }
}
