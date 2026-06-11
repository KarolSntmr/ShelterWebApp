<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Panel Administrador - Compañeros Peludos</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<div class="container">
    <h1>👑 Panel de Administración</h1>
    <p>Bienvenido, ${sessionScope.nombre}</p>

    <ul>
        <li><a href="listar-animales.jsp">📋 Gestionar animales</a></li>
        <li><a href="agregar-animal.jsp">➕ Agregar nuevo animal</a></li>
    </ul>

    <br>
    <a href="login.jsp">Cerrar sesión</a>
</div>
</body>
</html>