<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Panel Adoptante - Compañeros Peludos</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<div class="container">
    <h1>🐾 Bienvenido, ${sessionScope.nombre}</h1>
    <p>Este es tu panel de adoptante</p>

    <ul>
        <li><a href="listar-animales.jsp">🐕 Ver animales disponibles</a></li>
    </ul>

    <br>
    <a href="login.jsp">Cerrar sesión</a>
</div>
</body>
</html>