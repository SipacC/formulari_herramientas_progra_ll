package Controlador;

import Modelo.Usuario;
import Modelo.Vehiculo;
import Modelo.Catalogo;
import ModeloDAO.CatalogoDAO;
import ModeloDAO.VehiculoDAO;
import Gestion_bitacora.RegistroBitacora;

import com.google.gson.Gson;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ControladorUsuario extends HttpServlet {

    // Rutas JSP
    String menuUsuario = "vistasUsuario/menuUsuario.jsp";
    String agregarVehiculo = "vistasUsuario/agregarVehiculo.jsp";

    CatalogoDAO catalogoDAO = new CatalogoDAO();
    VehiculoDAO vehiculoDAO = new VehiculoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Usuario usr = (Usuario) (session != null ? session.getAttribute("usuario") : null);

        // Verificar sesión y rol
        if (usr == null || !"usuario".equalsIgnoreCase(usr.getRol())) {
            response.sendRedirect(request.getContextPath() + "/ControladorLogin?accion=login");
            return;
        }

        String action = request.getParameter("accion");
        if (action == null || action.isEmpty()) {
            action = "menu";
        }

        String acceso;

        switch (action.toLowerCase()) {
            case "agregarvehiculo":
                RegistroBitacora.log(request, "Ingreso a formulario de agregar vehículo", "Vehículos");
                acceso = agregarVehiculo;
                break;

            case "guardarvehiculo":
                Vehiculo v = new Vehiculo();
                v.setMarca(request.getParameter("marca"));
                v.setLinea(request.getParameter("linea"));
                v.setModelo(request.getParameter("modelo"));
                v.setSerie(request.getParameter("serie"));
                v.setPropietario(request.getParameter("propietario"));

                boolean registrado = vehiculoDAO.agregar(v);
                if (registrado) {
                    RegistroBitacora.log(request, "Registró un nuevo vehículo", "Vehículos");
                    request.setAttribute("mensaje", "Vehículo agregado con éxito.");
                } else {
                    request.setAttribute("error", "Error al registrar el vehículo.");
                }
                
                request.setAttribute("listaVehiculos", vehiculoDAO.listar());
                acceso = menuUsuario;
                break;

            case "listarmarcas":
                listarMarcas(response);
                return;

            case "listarlineas":
                int codigoMarca = Integer.parseInt(request.getParameter("codigoMarca"));
                listarLineas(response, codigoMarca);
                return;

            case "listarmodelos":
                listarModelos(response);
                return;

            case "listarseries":
                listarSeries(response);
                return;

            case "editarvehiculo":
                try {
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Vehiculo vEditar = vehiculoDAO.buscarPorId(idEditar);

                    if (vEditar != null) {
                        request.setAttribute("vehiculo", vEditar);
                        acceso = "vistasUsuario/editarVehiculo.jsp";
                    } else {
                        request.setAttribute("error", "No se encontró el vehículo con ID " + idEditar);
                        acceso = "index.jsp";
                    }
                } catch (NumberFormatException e) {
                    request.setAttribute("error", "El ID del vehículo no es válido.");
                    acceso = "index.jsp";
                }
                break;

            case "actualizarvehiculo":
                Vehiculo vAct = new Vehiculo();
                vAct.setIdVehiculo(Integer.parseInt(request.getParameter("idVehiculo")));
                vAct.setMarca(request.getParameter("marca"));
                vAct.setLinea(request.getParameter("linea"));
                vAct.setModelo(request.getParameter("modelo"));
                vAct.setSerie(request.getParameter("serie"));
                vAct.setPropietario(request.getParameter("propietario"));

                if (vehiculoDAO.edit(vAct)) {
                    RegistroBitacora.log(request, "Actualizó vehículo con ID " + vAct.getIdVehiculo(), "Vehículos");
                    request.setAttribute("mensaje", "Vehículo actualizado correctamente.");
                    request.setAttribute("listaVehiculos", vehiculoDAO.listar());
                    acceso = menuUsuario;
                } else {
                    request.setAttribute("error", "No se pudo actualizar el vehículo.");
                    acceso = "index.jsp";
                }
                break;

            case "eliminarvehiculo":
                try {
                    int idEliminar = Integer.parseInt(request.getParameter("id"));
                    boolean eliminado = vehiculoDAO.eliminar(idEliminar);

                    if (eliminado) {
                        RegistroBitacora.log(request, "Eliminó un vehículo con ID " + idEliminar, "Vehículos");
                        request.setAttribute("mensaje", "Vehículo eliminado correctamente.");
                    } else {
                        request.setAttribute("error", "No se pudo eliminar el vehículo con ID " + idEliminar);
                    }

                    request.setAttribute("listaVehiculos", vehiculoDAO.listar());
                    acceso = menuUsuario;

                } catch (NumberFormatException e) {
                    request.setAttribute("error", "El ID del vehículo no es válido para eliminar.");
                    acceso = "index.jsp";
                }
                break;

            case "menu":
            default:
                try {
                    List<Vehiculo> lista = vehiculoDAO.listar();
                    if (lista != null) {
                        request.setAttribute("listaVehiculos", lista);
                        RegistroBitacora.log(request, "Ingreso al menú de usuario", "Usuario");
                        acceso = menuUsuario;
                    } else {
                        request.setAttribute("error", "No se pudieron obtener los vehículos.");
                        acceso = "index.jsp";
                    }
                } catch (Exception e) {
                    request.setAttribute("error", "Error inesperado al cargar el menú: " + e.getMessage());
                    acceso = "index.jsp";
                }
                break;
        }

        RequestDispatcher vista = request.getRequestDispatcher(acceso);
        vista.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    // ========================
    // Métodos auxiliares JSON
    // ========================

    private void listarMarcas(HttpServletResponse response) throws IOException {
        List<Catalogo> marcas = catalogoDAO.listarMarcas();
        enviarJson(response, marcas);
    }

    private void listarLineas(HttpServletResponse response, int codigoMarca) throws IOException {
        List<Catalogo> lineas = catalogoDAO.listarLineasPorMarca(codigoMarca);
        enviarJson(response, lineas);
    }

    private void listarModelos(HttpServletResponse response) throws IOException {
        List<Catalogo> modelos = catalogoDAO.listarModelos();
        enviarJson(response, modelos);
    }

    private void listarSeries(HttpServletResponse response) throws IOException {
        List<Catalogo> series = catalogoDAO.listarSeries();
        enviarJson(response, series);
    }

    private void enviarJson(HttpServletResponse response, Object data) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.print(new Gson().toJson(data));
        out.flush();
    }
}
