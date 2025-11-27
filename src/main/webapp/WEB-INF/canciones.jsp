<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Lista de Canciones</title>
</head>
<body>
    <h2>Lista de Canciones</h2>
    <table border="1">
        <tr>
            <th>Título</th>
            <th>Artista</th>
            <th>Detalle</th>
        </tr>
        <c:forEach var="cancion" items="${listaCanciones}">
            <tr>
                <td>${cancion.titulo}</td>
                <td>${cancion.artista}</td>
                <td>
                    <a href="/canciones/detalle/${cancion.id}">Detalle</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <br><br>
    <!-- Agregar canción -->
    <form action="/canciones/formulario/agregar" method="GET">
        <button type="submit">Agregar Canción</button>
    </form>
</body>
</html>