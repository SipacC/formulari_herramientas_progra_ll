<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="Modelo.Usuario" %>
<%@ page import="Modelo.Vehiculo" %>
<%
    Usuario usr = (Usuario) session.getAttribute("usuario");
    if (usr == null) {
        response.sendRedirect(request.getContextPath() + "/ControladorLogin?accion=login");
        return;
    }
    List<Vehiculo> listaVehiculos = (List<Vehiculo>) request.getAttribute("listaVehiculos");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Menú Usuario</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">Sistema Vehículos</a>
        <div class="d-flex">
            <span class="navbar-text text-white me-3">
                Bienvenido, <strong><%= usr.getNombre() %></strong>
            </span>
            <a href="<%= request.getContextPath() %>/ControladorLogin?accion=logout" class="btn btn-outline-light btn-sm">
                Cerrar sesión
            </a>
        </div>
    </div>
</nav>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-10">
            <div class="card shadow-lg">
                <div class="card-header bg-primary text-white text-center">
                    <h4>Menú de Usuario</h4>
                </div>
                <div class="card-body">
                    <p class="lead text-center">Gestión de tus vehículos:</p>
                    <div class="d-grid gap-3 col-6 mx-auto mb-4">
                        <!-- Botón para agregar vehículo -->
                        <a href="<%= request.getContextPath() %>/ControladorUsuario?accion=agregarVehiculo" 
                           class="btn btn-outline-primary">
                           ➕ Agregar Vehículo
                        </a>
                    </div>

                    <!-- Mensajes de éxito o error -->
                    <% if (request.getAttribute("mensaje") != null) { %>
                        <div class="alert alert-success text-center"><%= request.getAttribute("mensaje") %></div>
                    <% } %>
                    <% if (request.getAttribute("error") != null) { %>
                        <div class="alert alert-danger text-center"><%= request.getAttribute("error") %></div>
                    <% } %>

                    <!-- Tabla de vehículos -->
                    <h5 class="text-center">Vehículos Registrados</h5>
                    <% if (listaVehiculos != null && !listaVehiculos.isEmpty()) { %>
                        <table class="table table-bordered table-striped mt-3 align-middle">
                            <thead class="table-primary text-center">
                                <tr>
                                    <th>ID</th>
                                    <th>Marca</th>
                                    <th>Línea</th>
                                    <th>Modelo</th>
                                    <th>Serie</th>
                                    <th>Propietario</th>
                                    <th>Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                            <% for (Vehiculo v : listaVehiculos) { %>
                                <tr>
                                    <td><%= v.getIdVehiculo() %></td>
                                    <td><%= v.getMarca() %></td>
                                    <td><%= v.getLinea() %></td>
                                    <td><%= v.getModelo() %></td>
                                    <td><%= v.getSerie() %></td>
                                    <td><%= v.getPropietario() %></td>
                                    <td class="text-center">
                                        <a href="<%= request.getContextPath() %>/ControladorUsuario?accion=editarVehiculo&id=<%= v.getIdVehiculo() %>"
                                           class="btn btn-sm btn-warning">✏️ Editar</a>

                                        <a href="<%= request.getContextPath() %>/ControladorUsuario?accion=eliminarVehiculo&id=<%= v.getIdVehiculo() %>"
                                           class="btn btn-sm btn-danger"
                                           onclick="return confirm('¿Seguro que deseas eliminar este vehículo?')">
                                           🗑️ Eliminar
                                        </a>
                                    </td>
                                </tr>
                            <% } %>
                            </tbody>
                        </table>
                    <% } else { %>
                        <p class="text-center text-muted mt-3">No hay vehículos registrados.</p>
                    <% } %>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
