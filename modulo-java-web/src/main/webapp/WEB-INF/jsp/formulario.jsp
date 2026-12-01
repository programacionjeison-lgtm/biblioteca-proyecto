<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="co.edu.biblioteca.web.modelo.Libro" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulario de Libro - Biblioteca</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: #f4f4f4;
        }
        .container {
            max-width: 600px;
            margin: 0 auto;
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            text-align: center;
            border-bottom: 2px solid #007bff;
            padding-bottom: 10px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #555;
        }
        input[type="text"],
        input[type="number"],
        select {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            box-sizing: border-box;
        }
        input[type="checkbox"] {
            margin-right: 10px;
        }
        .checkbox-group {
            display: flex;
            align-items: center;
        }
        .btn-submit {
            width: 100%;
            padding: 12px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: background 0.3s;
        }
        .btn-submit:hover {
            background-color: #0056b3;
        }
        .btn-cancel {
            display: inline-block;
            padding: 10px 20px;
            background-color: #6c757d;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            margin-top: 10px;
        }
        .btn-cancel:hover {
            background-color: #545b62;
        }
        .hidden {
            display: none;
        }
        .error {
            color: #dc3545;
            font-size: 0.9em;
            margin-top: 5px;
        }
    </style>
</head>
<body>

<div class="container">
    <h1>
        <%
            Libro libro = (Libro) request.getAttribute("libro");
            boolean esEdicion = libro != null && libro.getIdLibro() > 0;
            out.print(esEdicion ? "✏️ Editar Libro" : "➕ Registrar Libro");
        %>
    </h1>

    <form action="libros" method="POST">
        <%
            String accion = esEdicion ? "actualizar" : "insertar";
        %>
        <input type="hidden" name="accion" value="<%= accion %>">
        <% if (esEdicion) { %>
            <input type="hidden" name="id_libro" value="<%= libro.getIdLibro() %>">
        <% } %>

        <div class="form-group">
            <label for="isbn">ISBN:</label>
            <input type="text" id="isbn" name="isbn" 
                   value="<%= esEdicion ? libro.getIsbn() : "" %>" required>
        </div>

        <div class="form-group">
            <label for="titulo">Título:</label>
            <input type="text" id="titulo" name="titulo" 
                   value="<%= esEdicion ? libro.getTitulo() : "" %>" required>
        </div>

        <div class="form-group">
            <label for="anio_publicacion">Año de Publicación:</label>
            <input type="number" id="anio_publicacion" name="anio_publicacion" 
                   value="<%= esEdicion ? libro.getAnioPublicacion() : "" %>" required>
        </div>

        <div class="form-group">
            <label for="autor_id">ID del Autor:</label>
            <input type="number" id="autor_id" name="autor_id" 
                   value="<%= esEdicion ? libro.getIdAutor() : "1" %>" required>
        </div>

        <div class="form-group">
            <label for="categoria_id">ID de Categoría:</label>
            <input type="number" id="categoria_id" name="categoria_id" 
                   value="<%= esEdicion ? libro.getIdCategoria() : "1" %>" required>
        </div>

        <div class="form-group checkbox-group">
            <input type="checkbox" id="disponible" name="disponible" value="on" 
                   <%= esEdicion && libro.isDisponible() ? "checked" : "" %>>
            <label for="disponible">¿Está disponible?</label>
        </div>

        <button type="submit" class="btn-submit">
            <%= esEdicion ? "Actualizar Libro" : "Registrar Libro" %>
        </button>
    </form>

    <a href="libros?accion=listar" class="btn-cancel">🔙 Volver a la lista</a>
</div>

</body>
</html>
