<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina permette l'aggiunta di un animale al sito">
    <title>Inserimento nuovo animale</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/inserisciAnimale.css" type="text/css">
</head>
<body>

    <div class="main-container">
        <div class="main">
            <div class="titolo">INSERIMENTO ANIMALE</div>
            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>

            <!-- Form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="animale">
            </form>

            <form action="inserisci-servlet-admin" method="post" enctype="multipart/form-data">
                <input type="hidden" name="pageName" value="animale">

                <label>NOME:</label>
                <input type="text" id="nome" name="nome" required>

                <label>SCEGLI UN'IMMAGINE (solo jpeg, jpg, png):</label>
                <input type="file" id="img" name="img" accept=".jpeg, .jpg, .png" required>

                <label>NOTE:</label>
                <textarea id="note" name="note" cols="30" rows="5"></textarea>

                <label>SPECIE:</label>
                <select id="specie" name="IDspecie" required>
                    <option value="">Seleziona una specie</option>
                    <c:forEach var="specie" items="${listaSpecie}">
                        <option value="${specie.ID}">${specie.nome}</option>
                    </c:forEach>
                </select>

                <label>HABITAT:</label>
                <select id="habitat" name="IDhabitat" required disabled>
                    <option value="">Seleziona un habitat</option>
                </select>

                <button type="submit">Invia</button>
            </form>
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
            habitatSelect.innerHTML = '<option value="">Seleziona un habitat</option>';

            if (specieId)
            {
                const habitatOptions = listaHabitat.filter(habitat => habitat.idSpecie === specieId && habitat.numAnimali < habitat.numMaxAnimali);
                habitatOptions.forEach(option => {
                    const optionElement = document.createElement('option');
                    optionElement.value = option.id;
                    optionElement.textContent = option.nome +'(Max: ' + option.numMaxAnimali + ', Presenti: ' + option.numAnimali + ')';
                    habitatSelect.appendChild(optionElement);
                });

                habitatSelect.removeAttribute('disabled');
            } else {
                habitatSelect.setAttribute('disabled', 'disabled');
            }
        }

        // Aggiungi un listener per l'evento change sulla select delle specie
        document.getElementById('specie').addEventListener('change', updateHabitatOptions);

        // Esegui update delle opzioni habitat all'avvio, se una specie è già selezionata
        document.addEventListener('DOMContentLoaded', updateHabitatOptions);
    </script>

</body>
</html>
