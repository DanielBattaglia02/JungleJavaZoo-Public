<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina permette la modifica di un habitat del sito">
    <title>Modifica Habitat</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/modificaHabitat.css" type="text/css">

</head>
<body>

<div class="main-container">
    <div class="main">

        <div class="titolo">MODIFICA HABITAT</div>

        <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
        <!-- form nascosto -->
        <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
            <input type="hidden" name="pageName" value="habitat">
        </form>

        <div class="contenitore-modifica-inserimento">
            <form action="modifica-servlet-admin" method="post" enctype="multipart/form-data">
                <input type="hidden" name="pageName" value="habitat">
                <input type="hidden" name="ID" value="${habitat.ID}">
                <input type="hidden" name="imgCorrente" value="${habitat.img}">

                <label>NOME:</label>
                <input type="text" id="nome" name="nome" value="${habitat.nome}" required>

                <label>IMMAGINE CORRENTE:</label>
                <a href="${pageContext.request.contextPath}/img/habitatAnimali/${habitat.img}" target="_blank"><img src="${pageContext.request.contextPath}/img/habitatAnimali/${habitat.img}" alt="Immagine corrente" style="max-width:200px; max-height:200px; margin-top:10px;"></a>

                <label>SCEGLI NUOVA IMMAGINE (solo jpeg, jpg, png):</label>
                <input type="file" id="img" name="img" accept=".jpeg, .jpg, .png" value="${pageContext.request.contextPath}/img/habitatAnimali/${habitat.img}">

                <label>DESCRIZIONE:</label>
                <textarea id="descrizione" name="descrizione" cols="30" rows="5" required>${habitat.descrizione}</textarea>

                <label>NOTE:</label>
                <textarea id="note" name="note" cols="30" rows="5">${habitat.note}</textarea>

                <label>NUMERO MAX ANIMALI:</label>
                <input type="text" id="numMaxAnimali" name="numMaxAnimali" value="${habitat.numMaxAnimali}" required>

                <label>ANIMALI PRESENTI:</label>
                <input type="text" id="num_Animali" name="num_Animali" value="${habitat.num_Animali}" disabled>

                <label>SPECIE:</label>
                <select id="specie" name="IDspecie" disabled>
                    <option value="${animale.IDspecie}" selected>${habitat.nomeSpecie}</option>
                </select>

                <label>AREA:</label>
                <select id="area" name="IDarea" disabled>
                    <option value="${habitat.IDarea}" selected>${habitat.nomeArea}</option>
                </select>

                <button type="submit">Invia</button>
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
