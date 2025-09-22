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
                            <label class="form-label">Marca</label>
                            <select class="form-select" id="marca" name="marca">
                                <option value="">-- Selecciona una marca --</option>
                            </select>
                        </div>

                        <!-- Línea -->
                        <div class="mb-3">
                            <label class="form-label">Línea</label>
                            <select class="form-select" id="linea" name="linea">
                                <option value="">-- Selecciona una línea --</option>
                            </select>
                        </div>

                        <!-- Modelo -->
                        <div class="mb-3">
                            <label class="form-label">Modelo</label>
                            <select class="form-select" id="modelo" name="modelo">
                                <option value="">-- Selecciona un modelo --</option>
                            </select>
                        </div>

                        <!-- Serie -->
                        <div class="mb-3">
                            <label class="form-label">Serie</label>
                            <select class="form-select" id="serie" name="serie">
                                <option value="">-- Selecciona una serie --</option>
                            </select>
                        </div>

                        <!-- Propietario -->
                        <div class="mb-3">
                            <label class="form-label">Propietario</label>
                            <input type="text" class="form-control" id="propietario" name="propietario"
                                   value="<%= vehiculo.getPropietario() %>" required>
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

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script>
    // Cargar marcas al inicio
    window.addEventListener("DOMContentLoaded", () => {
        fetch("<%= request.getContextPath() %>/ControladorUsuario?accion=listarMarcas")
            .then(res => res.json())
            .then(data => {
                let selectMarca = document.getElementById("marca");
                data.forEach(m => {
                    let opt = document.createElement("option");
                    opt.value = m.marca;
                    opt.textContent = m.marca;
                    opt.dataset.codigoMarca = m.codigoMarca;
                    selectMarca.appendChild(opt);
                });
            });

        // Cargar modelos
        fetch("<%= request.getContextPath() %>/ControladorUsuario?accion=listarModelos")
            .then(res => res.json())
            .then(data => {
                let selectModelo = document.getElementById("modelo");
                data.forEach(m => {
                    let opt = document.createElement("option");
                    opt.value = m.modelo;
                    opt.textContent = m.modelo;
                    selectModelo.appendChild(opt);
                });
            });

        // Cargar series
        fetch("<%= request.getContextPath() %>/ControladorUsuario?accion=listarSeries")
            .then(res => res.json())
            .then(data => {
                let selectSerie = document.getElementById("serie");
                data.forEach(s => {
                    let opt = document.createElement("option");
                    opt.value = s.serie;
                    opt.textContent = s.serie;
                    selectSerie.appendChild(opt);
                });
            });
    });

    // Cargar líneas al cambiar marca
    document.getElementById("marca").addEventListener("change", function () {
        let codigoMarca = this.options[this.selectedIndex].dataset.codigoMarca;
        let selectLinea = document.getElementById("linea");
        selectLinea.innerHTML = "<option value=''>-- Selecciona una línea --</option>";

        if (codigoMarca) {
            fetch("<%= request.getContextPath() %>/ControladorUsuario?accion=listarLineas&codigoMarca=" + codigoMarca)
                .then(res => res.json())
                .then(data => {
                    data.forEach(l => {
                        let opt = document.createElement("option");
                        opt.value = l.linea;
                        opt.textContent = l.linea;
                        selectLinea.appendChild(opt);
                    });
                })
                .catch(err => console.error("Error cargando líneas:", err));
        }
    });
</script>
</body>
</html>
