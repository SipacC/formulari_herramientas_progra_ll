package Controlador;

import Modelo.Usuario;
import ModeloDAO.UsuarioDAO;
import Gestion_bitacora.RegistroBitacora;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ControladorLogin extends HttpServlet {

    private UsuarioDAO dao = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");
        if (action == null || action.isEmpty()) {
            action = "login";
        }

        try {
            if (action.equalsIgnoreCase("login")) {
                RequestDispatcher vista = request.getRequestDispatcher("/vistasLogin/login.jsp");
                vista.forward(request, response);

            } else if (action.equalsIgnoreCase("logout")) {
                HttpSession sesion = request.getSession(false);
                if (sesion != null) {
                    Usuario u = (Usuario) sesion.getAttribute("usuario");
                    if (u != null) {
                        RegistroBitacora.log(request, "Cierre de sesión", "Login");
                    }
                    sesion.invalidate();
                }
                response.sendRedirect("ControladorLogin?accion=login");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error inesperado en Login: " + e.getMessage());
            RequestDispatcher vista = request.getRequestDispatcher("/index.jsp"); // fallback global
            vista.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");

        try {
            if ("validar".equalsIgnoreCase(action)) {
                String nombre = request.getParameter("usuario");
                String contrasena = request.getParameter("contrasena");

                // Validar usuario en BD
                Usuario usuario = dao.login(nombre, contrasena);

                if (usuario != null) {
                    // Reiniciar sesión
                    request.getSession().invalidate();
                    HttpSession newSession = request.getSession(true);

                    newSession.setAttribute("usuario", usuario);
                    newSession.setAttribute("rol", usuario.getRol().toLowerCase());

                    RegistroBitacora.log(request, "Inicio de sesión", "Login");

                    String rol = usuario.getRol().toLowerCase();

                    if ("admin".equals(rol)) {
                        response.sendRedirect("ControladorAdmin?accion=menu");
                    } else if ("usuario".equals(rol)) {
                        response.sendRedirect("ControladorUsuario?accion=menu");
                    } else {
                        newSession.invalidate();
                        request.setAttribute("error", "Rol no autorizado");
                        RequestDispatcher vista = request.getRequestDispatcher("/vistasLogin/login.jsp");
                        vista.forward(request, response);
                    }

                } else {
                    // Credenciales incorrectas
                    request.setAttribute("error", "Usuario o contraseña incorrectos");
                    RequestDispatcher vista = request.getRequestDispatcher("/vistasLogin/login.jsp");
                    vista.forward(request, response);
                }
            } else {
                doGet(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error inesperado en validación de Login: " + e.getMessage());
            RequestDispatcher vista = request.getRequestDispatcher("/index.jsp"); // fallback global
            vista.forward(request, response);
        }
    }
}
