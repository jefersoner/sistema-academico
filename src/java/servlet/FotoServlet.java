package servlet;

import beans.EstudianteVista;
import daos.EstudianteDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;

import util.FotoUtil;

@WebServlet(name = "FotoServlet",
        urlPatterns = {"/FotoServlet"})

@MultipartConfig(
        maxFileSize = 2 * 1024 * 1024,
        maxRequestSize = 3 * 1024 * 1024
)

public class FotoServlet extends HttpServlet {

    private final EstudianteDao dao = new EstudianteDao();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain;charset=UTF-8");

        try {

            Part archivo = request.getPart("foto");

            if (archivo == null || archivo.getSize() == 0) {

                response.setStatus(400);

                response.getWriter().write(
                        "Seleccione una fotografía.");

                return;
            }

            byte[] datos;

            try (InputStream entrada = archivo.getInputStream()) {

                datos = entrada.readAllBytes();
            }

            String extension;

            try {

                extension = FotoUtil.validarImagen(datos);

            } catch (IOException ex) {

                response.setStatus(400);

                response.getWriter().write(
                        "Seleccione una imagen JPG o PNG válida.");

                return;
            }

            HttpSession sesion = request.getSession();

            sesion.setAttribute("fotoTemporal", datos);

            sesion.setAttribute("extensionTemporal", extension);

            response.getWriter().write(
                    "Fotografía cargada correctamente.");

        } catch (IllegalStateException ex) {

            response.setStatus(413);

            response.getWriter().write(
                    "La fotografía no debe superar los 2 MB.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setHeader("Cache-Control", "no-store");

        response.setHeader("X-Content-Type-Options", "nosniff");

        String opcion = request.getParameter("opcion");

        if ("temporal".equals(opcion)) {

            mostrarTemporal(request, response);

        } else if ("estudiante".equals(opcion)) {

            mostrarFotoEstudiante(request, response);

        } else {

            response.sendError(400);
        }
    }

    private void mostrarTemporal(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession sesion = request.getSession(false);

        byte[] datos = sesion == null ? null
                : (byte[]) sesion.getAttribute("fotoTemporal");

        if (datos == null) {

            response.sendError(404);
            return;
        }

        String extension =
                (String) sesion.getAttribute("extensionTemporal");

        response.setContentType(
                ".png".equals(extension)
                ? "image/png" : "image/jpeg");

        response.getOutputStream().write(datos);
    }

    private void mostrarFotoEstudiante(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            EstudianteVista e = dao.obtenerEstudiante(id);

            if (e == null || e.getEstado() != 1
                    || e.getFoto() == null) {

                response.sendError(404);
                return;
            }

            Path archivo = FotoUtil.obtenerArchivo(e.getFoto());

            if (!Files.isRegularFile(archivo)) {

                response.sendError(404);
                return;
            }

            response.setContentType(
                    e.getFoto().endsWith(".png")
                    ? "image/png" : "image/jpeg");

            Files.copy(archivo, response.getOutputStream());

        } catch (NumberFormatException ex) {

            response.sendError(400);

        } catch (SQLException ex) {

            throw new ServletException(
                    "Error al recuperar la fotografía", ex);
        }
    }
}