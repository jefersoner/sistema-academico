package daos;

import dto.DashboardEstudiante;
import config.Conexion;
import dto.DashboardDistribucionFacultadDTO;
import dto.DashboardResumenDTO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class DashboardDao {

    public List<DashboardEstudiante> obtenerDatos()
            throws SQLException {

        List<DashboardEstudiante> lista
                = new ArrayList<>();

        String sql = "{CALL dashboard_estudiantes()}";

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                DashboardEstudiante dato
                        = new DashboardEstudiante(
                                rs.getInt("idfacultad"),
                                rs.getString("nombre_facultad"),
                                rs.getString("sigla_facultad"),
                                rs.getInt("idescuela"),
                                rs.getString("nombre_escuela"),
                                rs.getInt("estado"),
                                rs.getInt("edad"),
                                rs.getInt("cantidad")
                        );

                lista.add(dato);
            }
        }

        return lista;
    }

    public DashboardResumenDTO obtenerResumenDistribucion(
            int idFacultad, int idEscuela) throws SQLException {

        DashboardResumenDTO resumen = null;

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(
                "{CALL dashboard_distribucion_resumen(?,?)}")) {

            stmt.setInt(1, idFacultad);
            stmt.setInt(2, idEscuela);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    resumen = new DashboardResumenDTO(
                            rs.getInt("total_estudiantes_activos"),
                            rs.getInt("facultades_con_estudiantes"),
                            rs.getInt("escuelas_con_estudiantes"),
                            rs.getDouble("participacion_institucional")
                    );

                }
            }
        }

        return resumen;
    }

    // Obtener la distribución de estudiantes por facultad
    public List<DashboardDistribucionFacultadDTO> listarDistribucionFacultades(
            int idFacultad, int idEscuela) throws SQLException {

        List<DashboardDistribucionFacultadDTO> lista = new ArrayList<>();

        try (Connection c = Conexion.getConexion(); CallableStatement stmt = c.prepareCall(
                "{CALL dashboard_distribucion_facultades(?,?)}")) {

            stmt.setInt(1, idFacultad);
            stmt.setInt(2, idEscuela);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    DashboardDistribucionFacultadDTO f
                            = new DashboardDistribucionFacultadDTO(
                                    rs.getInt("idfacultad"),
                                    rs.getString("nombre_facultad"),
                                    rs.getInt("total_estudiantes")
                            );

                    lista.add(f);
                }
            }
        }

        return lista;
    }
}
