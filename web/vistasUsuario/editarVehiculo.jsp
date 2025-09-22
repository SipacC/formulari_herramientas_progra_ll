<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Modelo.Usuario" %>
<%@ page import="Modelo.Vehiculo" %>
<%
    Usuario usr = (Usuario) session.getAttribute("usuario");
    if (usr == null) {
        response.sendRedirect(request.getContextPath() + "/ControladorLogin?accion=login");
        return;
    }

    Vehiculo vehiculo = (Vehiculo) request.getAttribute("vehiculo");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Editar Vehículo</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow-lg">
                <div class="card-header bg-primary text-white text-center">
                    <h4>Editar Vehículo</h4>
                </div>
                <div class="card-body">
                    <form action="<%= request.getContextPath() %>/ControladorUsuario?accion=actualizarVehiculo" method="post">
                        <!-- ID oculto -->
                        <input type="hidden" name="idVehiculo" value="<%= vehiculo.getIdVehiculo() %>">

                        <!-- Marca -->
                        <div class="mb-3">
                            <label for="marca" class="form-label">Marca</label>
                            <select id="marca" name="marca" class="form-select" required>
                                <option value="">Seleccione una marca</option>
                            </select>
                        </div>

                        <!-- Línea -->
                        <div class="mb-3">
                            <label for="linea" class="form-label">Línea</label>
                            <select id="linea" name="linea" class="form-select" required>
                                <option value="<%= vehiculo.getLinea() %>" selected><%= vehiculo.getLinea() %></option>
                            </select>
                        </div>

                        <!-- Modelo -->
                        <div class="mb-3">
                            <label for="modelo" class="form-label">Modelo</label>
                            <select id="modelo" name="modelo" class="form-select" required>
                                <option value="<%= vehiculo.getModelo() %>" selected><%= vehiculo.getModelo() %></option>
                            </select>
                        </div>

                        <!-- Serie -->
                        <div class="mb-3">
                            <label for="serie" class="form-label">Serie</label>
                            <select id="serie" name="serie" class="form-select" required>
                                <option value="<%= vehiculo.getSerie() %>" selected><%= vehiculo.getSerie() %></option>
                            </select>
                        </div>

                        <!-- Propietario -->
                        <div class="mb-3">
                            <label for="propietario" class="form-label">Propietario</label>
                            <input type="text" id="propietario" name="propietario"
                                   value="<%= vehiculo.getPropietario() %>"
                                   class="form-control" required>
                        </div>

                        <div class="d-flex justify-content-between">
                            <a href="<%= request.getContextPath() %>/ControladorUsuario?accion=menu" class="btn btn-secondary">
                                Regresar al Menú
                            </a>
                            <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Scripts Bootstrap y AJAX -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>
    $(document).ready(function() {
        // Cargar marcas
        $.getJSON("<%= request.getContextPath() %>/ControladorUsuario?accion=listarMarcas", function(data) {
            $.each(data, function(i, item) {
                $("#marca").append(
                    $("<option>", { value: item.marca, text: item.marca })
                        .prop("selected", item.marca === "<%= vehiculo.getMarca() %>")
                );
            });
        });

        // Cargar líneas al seleccionar marca
        $("#marca").change(function() {
            var codigoMarca = $(this).val();
            $("#linea").empty().append('<option value="">Seleccione línea</option>');
            $.getJSON("<%= request.getContextPath() %>/ControladorUsuario?accion=listarLineas&codigoMarca=" + codigoMarca, function(data) {
                $.each(data, function(i, item) {
                    $("#linea").append(
                        $("<option>", { value: item.linea, text: item.linea })
                            .prop("selected", item.linea === "<%= vehiculo.getLinea() %>")
                    );
                });
            });
        });

        // Cargar modelos
        $.getJSON("<%= request.getContextPath() %>/ControladorUsuario?accion=listarModelos", function(data) {
            $.each(data, function(i, item) {
                $("#modelo").append(
                    $("<option>", { value: item.modelo, text: item.modelo })
                        .prop("selected", item.modelo === "<%= vehiculo.getModelo() %>")
                );
            });
        });

        // Cargar series
        $.getJSON("<%= request.getContextPath() %>/ControladorUsuario?accion=listarSeries", function(data) {
            $.each(data, function(i, item) {
                $("#serie").append(
                    $("<option>", { value: item.serie, text: item.serie })
                        .prop("selected", item.serie === "<%= vehiculo.getSerie() %>")
                );
            });
        });
    });
</script>
</body>
</html>
