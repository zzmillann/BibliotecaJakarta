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
  Autor autor = (Autor) request.getAttribute("autor");
  boolean esEdicion = autor != null;
  String titulo = esEdicion ? "Editar" : "Insertar nuevo producto";
  String accion = esEdicion?"editar":"crear";
%>
<div class="container">
  <div class="form-container">
    <h2 class="text-center text-primary mb-4"><%= titulo %></h2>

    <%
      List<Autor> autores = (List<Autor>) request.getAttribute("autores");
      List<Libro> libros = (List<Libro>) request.getAttribute("libros");
    %>

    <form action="<%=request.getContextPath()%>/autor/<%=accion%>" method="post">
      <!-- CÓDIGO DEL PRODUCTO -->
      <div class="mb-3">
        <label for="id" class="form-label">Id del autor</label>
        <input type="text" id="id" name="id" class="form-control"
               required placeholder="Ej: 101"
               value="<%= esEdicion ? autor.getId() : "" %>"
          <%= esEdicion ? "readonly" : "" %>>
        <div class="form-text text-muted">
          El código identifica de forma única al producto en la base de datos.
          <% if (esEdicion) { %>
          (No se puede modificar)
          <% } %>
        </div>
      </div>
      <div class="mb-3">
        <label for="nombre" class="form-label">Nombre del autor</label>
        <input type="text" id="nombre" name="nombre"
               value="<%=esEdicion? autor.getNombre() : ""%>"
               class="form-control"
               required placeholder="Ej: Portátil Lenovo">
      </div>

      <div class="d-flex justify-content-between">
        <a href="<%= request.getContextPath() %>/authors/list" class="btn btn-secondary">⬅️ Cancelar</a>
        <button type="submit" class="btn btn-success">💾 Guardar producto</button>
      </div>
    </form>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>