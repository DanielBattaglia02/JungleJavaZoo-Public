<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="In questa pagina si possono visualizzare tutti gli habitat disponibili e visitabili al nostro zoo">
    <title>Lista habitat</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/habitat.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>

    <h1 align="center">I NOSTRI HABITAT</h1>

    <c:forEach var="habitat" items="${listaHabitat}">
        <div class="container">
            <img alt="Un habitat del nostro zoo" src="${pageContext.request.contextPath}/img/habitatAnimali/${habitat.img}">
            <div class="nome">${habitat.nome}</div>
            <div class="descrizione">${habitat.descrizione}</div>
            <div class="bottone-animali" onclick="inviaForm(${habitat.ID})">VISUALIZZA ANIMALI</div>

            <!-- form nascosto -->
            <form action="visualizza-servlet-pubblico" id="formAnimali${habitat.ID}" method="post" style="display: none">
                <input type="hidden" name="pageName" value="animale">
                <input type="hidden" name="ID" value="${habitat.ID}">
            </form>
        </div>
    </c:forEach>

    <script>
        function inviaForm(index) {
            document.getElementById('formAnimali' + index).submit();
        }
    </script>
</body>
</html>
