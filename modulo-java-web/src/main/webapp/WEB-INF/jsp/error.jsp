<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page isErrorPage="true" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Error - Biblioteca</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 40px; background: #f8d7da; color: #721c24; }
        .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; border: 1px solid #f5c6cb; }
        h1 { color: #721c24; }
        .error-msg { background: #f8d7da; padding: 15px; border-radius: 5px; margin: 20px 0; font-family: monospace; }
        a.btn { display: inline-block; padding: 10px 20px; background: #dc3545; color: white; text-decoration: none; border-radius: 5px; }
        a.btn:hover { background: #c82333; }
    </style>
</head>
<body>
<div class="container">
    <h1>❌ Ocurrió un error</h1>
    <div class="error-msg">
        <%= exception != null ? exception.getMessage() : request.getAttribute("error") %>
    </div>
    <a href="libros?accion=listar" class="btn">Volver a la lista de libros</a>
</div>
</body>
</html>
