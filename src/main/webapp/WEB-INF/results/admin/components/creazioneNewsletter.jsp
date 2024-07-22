<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 24/05/2024
  Time: 12:20
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per la creazione e l'invio di una newsletter agli utenti registrati">
    <title>Creazione newsletter</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/creazioneNewsletter.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">CREA ED INVIA NUOVA NEWSLETTER</div>

            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
            <!-- form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="newsletter">
            </form>

            <!----------------------------------------------------------------------------->

            <form action="inserisci-servlet-admin" method="post" enctype="multipart/form-data">
                <input type="hidden" name="pageName" value="newsletterInoltrata">

                <label for="img">Titolo:</label>
                <input type="text" id="titolo" name="titolo" required>

                <label for="img">Scegli un immagine(solo jpeg, jpg, png):</label>
                <input type="file" id="img" name="img" accept=".jpeg, .jpg, .png" required>

                <label for="descrizione">Descrizione:</label>
                <textarea id="descrizione" name="descrizione" cols="30" rows="5" required></textarea>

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
