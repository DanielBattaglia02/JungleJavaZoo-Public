<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina permette la modifica di una specie presente nel sito">
    <title>Modifica specie</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/modificaSpecie.css" type="text/css">

</head>
<body>

<div class="main-container">
    <div class="main">

        <div class="titolo">MODIFICA SPECIE</div>

        <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
        <!-- form nascosto -->
        <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
            <input type="hidden" name="pageName" value="specie">
        </form>

        <div class="contenitore-modifica-inserimento">
            <form action="modifica-servlet-admin" method="post">
                <input type="hidden" name="ID" value="${specie.ID}">
                <input type="hidden" name="pageName" value="specie">

                <label>NOME</label>
                <input type="text" name="nome" value="${specie.nome}" required>

                <input type="submit" value="AGGIORNA">
            </form>
        </div>

    </div>
</div>

<script>
    function tornaIndietro(){
        document.getElementById('tornaIndietro').submit();
    }
</script>

</body>
</html>
