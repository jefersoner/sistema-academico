package daos;

import beans.Escuela;
import beans.Facultad;
import config.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EscuelaDao {

// Mapeo de escuela sin nombre de facultad
    private Escuela mapearEscuela(ResultSet rs)
            throws SQLException {

        Facultad facultad = new Facultad();
        facultad.setIdFacultad(rs.getInt("idfacultad"));

        return new Escuela(
                rs.getInt("idescuela"),
                facultad,
                rs.getString("nombre_escuela"),
                rs.getString("sigla"),
                rs.getInt("estado"));
    }

// Mapeo de escuela con información de facultad
    private Escuela mapearEscuelaVista(ResultSet rs)
            throws SQLException {

        Escuela es = mapearEscuela(rs);

        es.getFacultad().setNombreFacultad(
                rs.getString("nombre_facultad"));

        return es;
    }

    // Metodos utilizados en Estudiante
    public List<Escuela> listarEscuelasActivas()
            throws SQLException {

        String sql = "{CALL escuela_listar_activas()}";
        List<Escuela> lista = new ArrayList<>();

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearEscuela(rs));
                }
            }
        }

        return lista;
    }

    public List<Escuela> listarEscuelasPorFacultad(int idFacultad)
            throws SQLException {

        String sql = "{CALL escuela_listar_por_facultad(?)}";
        List<Escuela> lista = new ArrayList<>();

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, idFacultad);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearEscuela(rs));
                }
            }
        }

        return lista;
    }

    // Metodos del mantenimiento de Escuela
    private List<Escuela> ejecutarListado(
            String sql, String... parametros) throws SQLException {

        List<Escuela> lista = new ArrayList<>();

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            for (int i = 0; i < parametros.length; i++) {
                stmt.setString(i + 1, parametros[i]);
            }

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearEscuelaVista(rs));
                }
            }
        }

        return lista;
    }

    public List<Escuela> listarEscuelas()
            throws SQLException {

        String sql = "{CALL escuela_listar()}";

        return ejecutarListado(sql);
    }

    public List<Escuela> buscarEscuelas(String busqueda)
            throws SQLException {

        String sql = "{CALL escuela_buscar(?)}";

        return ejecutarListado(sql, busqueda);
    }

    public Escuela obtenerEscuela(int idEscuela)
            throws SQLException {

        String sql = "{CALL escuela_obtener(?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, idEscuela);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return mapearEscuelaVista(rs);
                }
            }
        }

        return null;
    }

    public boolean insertarEscuela(Escuela es)
            throws SQLException {

        String sql = "{CALL escuela_insertar(?,?,?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, es.getFacultad().getIdFacultad());
            stmt.setString(2, es.getNombreEscuela());
            stmt.setString(3, es.getSigla());

            stmt.execute();

            return true;
        }
    }

    public boolean actualizarEscuela(Escuela es)
            throws SQLException {

        String sql = "{CALL escuela_actualizar(?,?,?,?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, es.getIdEscuela());
            stmt.setInt(2, es.getFacultad().getIdFacultad());
            stmt.setString(3, es.getNombreEscuela());
            stmt.setString(4, es.getSigla());

            stmt.execute();

            return true;
        }
    }

    public boolean eliminarEscuela(int idEscuela)
            throws SQLException {

        String sql = "{CALL escuela_eliminar(?)}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql)) {

            stmt.setInt(1, idEscuela);

            stmt.execute();

            return true;
        }
    }
}
