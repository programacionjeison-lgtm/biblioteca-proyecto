<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="java.util.List" %>
<%@ page import="co.edu.biblioteca.web.modelo.Libro" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Lista de Libros - Biblioteca</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: #f4f4f4;
        }
        .container {
            max-width: 1000px;
            margin: 0 auto;
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            text-align: center;
            border-bottom: 2px solid #28a745;
            padding-bottom: 10px;
        }
        .actions {
            margin-bottom: 20px;
            text-align: right;
        }
        .btn {
            display: inline-block;
            padding: 8px 16px;
            background-color: #28a745;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-weight: bold;
            margin-left: 10px;
        }
        .btn:hover {
            background-color: #218838;
        }
        .btn-outline {
            background-color: transparent;
            color: #28a745;
            border: 2px solid #28a745;
        }
        .btn-outline:hover {
            background-color: #28a745;
            color: white;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #28a745;
            color: white;
        }
        tr:hover {
            background-color: #f5f5f5;
        }
        .disponible { color: #28a745; font-weight: bold; }
        .no-disponible { color: #dc3545; font-weight: bold; }
        .empty {
            text-align: center;
            padding: 40px;
            color: #666;
        }
        .msg {
            padding: 15px;
            background-color: #d4edda;
            color: #155724;
            border-radius: 5px;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>

<div class="container">
    <h1>📚 Lista de Libros</h1>

    <div class="actions">
        <a href="${pageContext.request.contextPath}/libros?accion=nuevo" class="btn">➕ Nuevo Libro</a>
        <a href="${pageContext.request.contextPath}/index.html" class="btn btn-outline">🏠 Inicio</a>
    </div>

    <%-- Mensaje de éxito --%>
    <% if (request.getParameter("msg") != null) { %>
        <div class="msg">✅ <%= request.getParameter("msg") %></div>
    <% } %>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>ISBN</th>
                <th>Título</th>
                <th>Año</th>
                <th>Disponible</th>
                <th>Autor ID</th>
                <th>Categoría ID</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Libro> libros = (List<Libro>) request.getAttribute("libros");
                if (libros == null || libros.isEmpty()) {
            %>
            <tr>
                <td colspan="8" class="empty">No hay libros registrados.</td>
            </tr>
            <%
                } else {
                    for (Libro libro : libros) {
            %>
            <tr>
                <td><%= libro.getIdLibro() %></td>
                <td><%= libro.getIsbn() %></td>
                <td><%= libro.getTitulo() %></td>
                <td><%= libro.getAnioPublicacion() %></td>
                <td class="<%= libro.isDisponible() ? "disponible" : "no-disponible" %>">
                    <%= libro.isDisponible() ? "Sí" : "No" %>
                </td>
                <td><%= libro.getIdAutor() %></td>
                <td><%= libro.getIdCategoria() %></td>
                <td>
                    <a href="libros?accion=editar&amp;id=<%= libro.getIdLibro() %>" class="btn btn-outline" style="padding:6px 12px; font-size:0.9em;">✏️ Editar</a>
                    <a href="libros?accion=eliminar&amp;id=<%= libro.getIdLibro() %>" 
                       class="btn" style="background-color:#dc3545;padding:6px 12px;font-size:0.9em;"
                       onclick="return confirm('¿Está seguro de eliminar este libro?')">🗑️ Eliminar</a>
                </td>
            </tr>
            <%
                    }
                }
            %>
        </tbody>
    </table>
</div>

</body>
</html>
