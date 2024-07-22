<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina permette l'aggiunta di un habitat al sito">
    <title>Inserimento nuovo animale</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/inserisciHabitat.css" type="text/css">
</head>
<body>

<div class="main-container">
    <div class="main">
        <div class="titolo">INSERIMENTO HABITAT</div>
        <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>

        <!-- Form nascosto -->
        <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
            <input type="hidden" name="pageName" value="habitat">
        </form>

        <form action="inserisci-servlet-admin" method="post" enctype="multipart/form-data">
            <input type="hidden" name="pageName" value="habitat">

            <label>NOME:</label>
            <input type="text" id="nome" name="nome" required>

            <label>SCEGLI UN'IMMAGINE (solo jpeg, jpg, png):</label>
            <input type="file" id="img" name="img" accept=".jpeg, .jpg, .png" required>

            <label>DESCRIZIONE:</label>
            <input type="text" id="descrizione" name="descrizione" required>

            <label>NUMERO MASSIMO ANIMALI:</label>
            <input type="text" id="numMaxAnimali" name="numMaxAnimali" required>

            <label>NOTE:</label>
            <textarea id="note" name="note" cols="30" rows="5"></textarea>

            <label>AREA:</label>
            <select id="area" name="IDarea" required>
                <option value="">Seleziona un'area</option>
                <c:forEach var="area" items="${listaAree}">
                    <option value="${area.ID}">${area.nome}</option>
                </c:forEach>
            </select>

            <label>SPECIE:</label>
            <select id="specie" name="IDspecie" required>
                <option value="">Seleziona una specie</option>
                <c:forEach var="specie" items="${listaSpecie}">
                    <option value="${specie.ID}">${specie.nome}</option>
                </c:forEach>
            </select>

            <button type="submit">Invia</button>
        </form>
    </div>
</div>

<script>
    function tornaIndietro(){
        document.getElementById('tornaIndietro').submit();
    }
</script>

</body>
</html>
