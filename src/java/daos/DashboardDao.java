package daos;

import beans.DashboardEstudiante;
import config.Conexion;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class DashboardDao {

    public List<DashboardEstudiante> obtenerDatos()
            throws SQLException {

        List<DashboardEstudiante> lista =
                new ArrayList<>();

        String sql = "{CALL dashboard_estudiantes()}";

        try (Connection c = Conexion.getConexion();
                CallableStatement stmt = c.prepareCall(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                DashboardEstudiante dato =
                        new DashboardEstudiante(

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
}