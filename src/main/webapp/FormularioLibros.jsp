<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="es.daw.dada.model.Libro" %>
<%@ page import="es.daw.dada.model.Autor" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nuevo Producto</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .form-container {
            max-width: 600px;
            margin: 3rem auto;
            padding: 2rem;
            border-radius: 1rem;
            background: #fff;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>
<%
    //si viene a null es insert si viene lleno es update
    Libro libro = (Libro) request.getAttribute("libro");
    boolean esEdicion = libro != null;
    String titulo = esEdicion ? "Editar" : "Insertar nuevo producto";
    String accion = esEdicion?"editar":"create";
%>
<div class="container">
    <div class="form-container">
        <h2 class="text-center text-primary mb-4"><%= titulo %></h2>

        <%
            List<Autor> autores = (List<Autor>) request.getAttribute("autores");
            List<Libro> libros = (List<Libro>) request.getAttribute("libros");
        %>

        <form action="<%=request.getContextPath()%>/libro/<%=accion%>" method="post">
            <!-- CÓDIGO DEL PRODUCTO -->
            <div class="mb-3">
                <label for="codigo" class="form-label">Id del libro</label>
                <input type="text" id="codigo" name="codigo" class="form-control"
                       required placeholder="Ej: 101"
                       value="<%= esEdicion ? libro.getId() : "" %>"
                    <%= esEdicion ? "readonly" : "" %>>
                <div class="form-text text-muted">
                    El código identifica de forma única al producto en la base de datos.
                    <% if (esEdicion) { %>
                    (No se puede modificar)
                    <% } %>
                </div>
            </div>
            <div class="mb-3">
                <label for="titulo" class="form-label">Titulo del libro</label>
                <input type="text" id="titulo" name="titulo"
                       value="<%=esEdicion? libro.getTitle() : ""%>"
                       class="form-control"
                       required placeholder="Ej: Portátil Lenovo">
            </div>

            <div class="mb-3">
                <label for="fechalibro" class="form-label">Fecha del libro</label>
                <input type="date" step="0.01" id="fechalibro" name="fechalibro"
                       value="<%=esEdicion? libro.getPublication_date() : ""%>"

                       class="form-control" required placeholder="Ej: 599.99">
            </div>

            <div class="mb-3">
                <label for="autor" class="form-label">Autores</label>
                <select id="autor" name="autor" class="form-select" required>
                    <option value="">-- Selecciona un fabricante --</option>
                    <%
                        if (autores != null && !autores.isEmpty()) {
                            for (Autor f : autores) {
                                boolean seleccionado =false;

                                if (esEdicion) seleccionado =  f.getId().equals(libro.getAuthor_id());
                    %>
                    <option value="<%= f.getId() %>"
                            <%=seleccionado ? "selected" : ""%>><%= f.getNombre() %></option>
                    <%
                        }
                    } else {
                    %>
                    <option disabled>No hay fabricantes disponibles</option>
                    <% } %>
                </select>
            </div>

            <div class="d-flex justify-content-between">
                <a href="<%= request.getContextPath() %>/books/list" class="btn btn-secondary">⬅️ Cancelar</a>
                <button type="submit" class="btn btn-success">💾 Guardar producto</button>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>