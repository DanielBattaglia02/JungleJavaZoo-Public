<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 23/05/2024
  Time: 17:43
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina permette l'aggiunta di una email alla newsletter del sito">
    <title>Inserimento Newsletter</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/inserisciNewsletter.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">INSERIMENTO NEWSLETTER</div>

            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
                <!-- form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="newsletter">
            </form>

            <!----------------------------------------------------------------------------->

            <form action="inserisci-servlet-admin" method="post">
                <input type="hidden" name="pageName" value="newsletter">
                <label for="email">Email</label>
                <input type="email" name="email" id="email" required>
                <input type="submit" value="Conferma">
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
