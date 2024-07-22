<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina mostra tutti gli animali presenti nell'habitat selezionato">
    <title>Lista habitat</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/animale.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>

    <h1 align="center">I NOSTRI ANIMALI</h1>

    <c:forEach var="animale" items="${listaAnimali}">
        <div class="container">
            <img alt="Un animale del nostro zoo appartenente a questo habitat" src="${pageContext.request.contextPath}/img/animali/${animale.img}">
            <div class="nome">${animale.nome}</div>
            <div class="descrizione">${animale.note}</div>
        </div>
    </c:forEach>

</body>
</html>
