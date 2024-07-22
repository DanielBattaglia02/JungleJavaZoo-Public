<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina permette la modifica di un animale presente nel sito">
    <title>Modifica animale</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/modificaAnimale.css" type="text/css">

</head>
<body>

<div class="main-container">
    <div class="main">

        <div class="titolo">MODIFICA ANIMALE</div>

        <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
        <!-- form nascosto -->
        <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
            <input type="hidden" name="pageName" value="animale">
        </form>

        <div class="contenitore-modifica-inserimento">
            <form action="modifica-servlet-admin" method="post" enctype="multipart/form-data">
                <input type="hidden" name="pageName" value="animale">
                <input type="hidden" name="ID" value="${animale.ID}">
                <input type="hidden" name="imgCorrente" value="${animale.img}">

                <label>NOME:</label>
                <input type="text" id="nome" name="nome" value="${animale.nome}" required>

                <label>IMMAGINE CORRENTE:</label>
                <a href="${pageContext.request.contextPath}/img/animali/${animale.img}" target="_blank"><img src="${pageContext.request.contextPath}/img/animali/${animale.img}" alt="Immagine corrente" style="max-width:200px; max-height:200px; margin-top:10px;"></a>

                <label>SCEGLI NUOVA IMMAGINE (solo jpeg, jpg, png):</label>
                <input type="file" id="img" name="img" accept=".jpeg, .jpg, .png" value="${pageContext.request.contextPath}/img/animali/${animale.img}">

                <label>NOTE:</label>
                <textarea id="note" name="note" cols="30" rows="5">${animale.note}</textarea>

                <label>SPECIE:</label>
                <select id="specie" name="IDspecie" disabled>
                    <option value="${animale.IDspecie}" selected>${animale.nomeSpecie}</option>
                </select>

                <label>HABITAT:</label>
                <select id="habitat" name="IDhabitat">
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

    // Creazione dell'array JavaScript listaHabitat nel JSP
    const listaHabitat = [
        <c:forEach var="habitat" items="${listaHabitat}" varStatus="status">
        {
            id: "${habitat.ID}",
            nome: "${habitat.nome}",
            numMaxAnimali: ${habitat.numMaxAnimali},
            numAnimali: ${habitat.num_Animali},
            idSpecie: "${habitat.IDspecie}"
        }<c:if test="${!status.last}">,</c:if>
        </c:forEach>
    ];

    // Funzione per aggiornare le opzioni degli habitat in base alla specie selezionata
    function updateHabitatOptions()
    {
        const specieId = document.getElementById('specie').value;
        const habitatSelect = document.getElementById('habitat');

        habitatSelect.innerHTML = ''; // Clear existing options

        const habitatOptions = listaHabitat.filter(habitat => habitat.idSpecie === specieId);
        habitatOptions.forEach(option => {
            const optionElement = document.createElement('option');
            optionElement.value = option.id;
            optionElement.textContent = option.nome + ' (Max: ' + option.numMaxAnimali + ', Presenti: ' + option.numAnimali + ')';

            // Check if this habitat is the current one for the animal
            if (option.id === "${animale.IDhabitat}") {
                optionElement.selected = true;
            }

            habitatSelect.appendChild(optionElement);
        });
    }

    // Esegui update delle opzioni habitat all'avvio, se una specie è già selezionata
    document.addEventListener('DOMContentLoaded', updateHabitatOptions);
</script>

</body>
</html>
