<%@ page contentType="text/html;charset=UTF-8" language="java" %>


<%@ page import="java.util.List" %>
<%@ page import="es.daw.dada.model.Libro" %>
<%@ page import="es.daw.dada.utils.Utils" %>
<%@ page import="es.daw.dada.model.Autor" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de Productos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .table-custom tbody tr:nth-child(odd) {
            background-color: #f8f9fa;
        }
        .table-custom tbody tr:nth-child(even) {
            background-color: #e9f2fa;
        }
        .table-custom tbody tr:hover {
            background-color: #d0e7f9;
        }
    </style>
</head>
<body class="bg-light">

<%
    List<Libro> libros = (List<Libro>)request.getAttribute("libros");
    List<Autor> autores = (List<Autor>) request.getAttribute("autores");
%>

<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="text-primary mb-0">📚 Books </h2>
        <a href="<%=request.getContextPath()%>/libro/create" class="btn btn-success">➕ Add books</a>
    </div>


    <div class="table-responsive">
        <table class="table table-bordered table-custom">
            <thead class="table-dark">
            <tr>
                <th scope="col">Id</th>
                <th scope="col">Title</th>
                <th scope="col">Date</th>
                <th scope="col">Author</th>
                <th scope="col">Edit</th>
                <th scope="col">Delete</th>
            </tr>
            </thead>
            <tbody>
            <%

                if(libros != null){
                for(Libro libro : libros) {
                    String nombreautor = Utils.nombrarAutorLibro(libro.getAuthor_id(), autores);


            %>
            <tr>
                <td><%=libro.getId()%></td>
                <td><%=libro.getTitle()%></td>
                <td><%=libro.getPublication_date()%></td>
                <td><%=nombreautor%></td>

                <td>
                    <form action="<%= request.getContextPath() %>/libro/editar" method="get">
                        <input type="hidden" name="codigo" value="<%= libro.getId() %>">
                        <button type="submit" class="btn btn-warning btn-sm">✏️</button>
                    </form>
                </td>
                <td>
                    <form action="<%= request.getContextPath() %>/libros/borrar" method="post" onsubmit="return confirm('¿Seguro que deseas borrar este producto?');">
                        <input type="hidden" name="codigo" value="<%=libro.getId()%>">
                        <button type="submit" class="btn btn-danger btn-sm">🗑️</button>
                    </form>
                </td>
            </tr>
            <% }%>
            </tbody>
        </table>
    </div>

    <% } else { %>
    <div class="alert alert-warning" role="alert">
        ⚠️ There are not products available
    </div>
    <% } %>

    <div class="mt-4">
        <a href="<%= request.getContextPath() %>/" class="btn btn-secondary">⬅️ Go home</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>