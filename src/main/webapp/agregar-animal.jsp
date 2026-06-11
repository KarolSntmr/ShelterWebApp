<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Agregar Animal - Compañeros Peludos</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<div class="container">
    <h1>➕ Agregar nuevo animal</h1>

    <% if (request.getAttribute("error") != null) { %>
    <div class="error-message"><%= request.getAttribute("error") %></div>
    <% } %>

    <form action="agregar-animal" method="post">
        <div class="form-group">
            <label>Nombre:</label>
            <input type="text" name="nombre" required>
        </div>
        <div class="form-group">
            <label>Especie (perro/gato):</label>
            <input type="text" name="especie" required>
        </div>
        <div class="form-group">
            <label>Edad (años):</label>
            <input type="number" name="edad" required>
        </div>
        <button type="submit">Guardar animal</button>
    </form>

    <br>
    <a href="listar-animales.jsp">← Volver a la lista</a>
</div>
</body>
</html>