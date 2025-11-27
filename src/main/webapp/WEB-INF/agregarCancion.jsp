<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Agregar Canción</title>
</head>
<body>
    <h2>Agregar Nueva Canción</h2>

    <form:form modelAttribute="cancion" action="/canciones/procesa/agregar" method="POST">

        <p>
            <label for="titulo">Título:</label>
            <form:input type="text" path="titulo"/>
            <form:errors path="titulo"/>
        </p>

        <p>
            <label for="artista">Artista:</label>
            <form:input type="text" path="artista"/>
            <form:errors path="artista"/>
        </p>

        <p>
            <label for="album">Álbum:</label>
            <form:input type="text" path="album"/>
            <form:errors path="album"/>
        </p>

        <p>
            <label for="genero">Género:</label>
            <form:input type="text" path="genero"/>
            <form:errors path="genero"/>
        </p>

        <p>
            <label for="idioma">Idioma:</label>
            <form:input type="text" path="idioma"/>
            <form:errors path="idioma"/>
        </p>

        <input type="submit" value="Guardar Canción"/>
    </form:form>

    <br>

    <a href="/canciones">Volver a lista de canciones</a>
</body>
</html>