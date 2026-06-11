<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Lista de Animales - Compañeros Peludos</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<div class="container">
    <h1>🐕 Animales en el Shelter</h1>

    <table border="1">
        <thead>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Especie</th>
            <th>Edad</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="animal" items="${animales}">
            <tr>
                <td>${animal.id}</td>
                <td>${animal.nombre}</td>
                <td>${animal.especie}</td>
                <td>${animal.edad} años</td>
                <td>
                    <c:if test="${!animal.adoptado}">Disponible</c:if>
                    <c:if test="${animal.adoptado}">Adoptado</c:if>
                </td>
                <td>
                    <c:if test="${!animal.adoptado}">
                        <form action="adoptar-animal" method="post" style="display:inline">
                            <input type="hidden" name="id" value="${animal.id}">
                            <button type="submit">Adoptar</button>
                        </form>
                    </c:if>
                    <form action="eliminar-animal" method="post" style="display:inline">
                        <input type="hidden" name="id" value="${animal.id}">
                        <button type="submit">Eliminar</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <br>
    <a href="agregar-animal.jsp">➕ Agregar nuevo animal</a>
    <br>
    <a href="dashboard-admin.jsp">Volver al dashboard</a>
</div>
</body>
</html>