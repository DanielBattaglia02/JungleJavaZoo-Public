<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 18/06/2024
  Time: 14:33
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina viene visualizzata quando la verifica dell'email è andata a buon fine e la registrazione ha avuto successo">
    <title>Verifica riuscita</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/verificaRiuscita.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <h2>Verifica Riuscita</h2>
    <p class="message">Il codice OTP è stato verificato con successo!</p>
    <p class="message">Email registrata alla Newsletter</p>
    <div class="button">
        <form action="visualizza-servlet-pubblico" method="post">
            <input type="hidden" name="pageName" value="home">
            <input type="submit" value="RITORNA ALLA HOMEPAGE">
        </form>
    </div>

</body>
</html>
