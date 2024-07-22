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

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina serve per confermare giusto svolgimento nell'invio di una e-mail di contatto">
    <title>Conferma invio contatto</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/invioContatto.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <h2>Richiesta inoltrata</h2>
    <p class="message">La sua richiesta è stata ricevuta! La ricontatteremo quanto prima.</p>
    <div class="button">
        <form action="visualizza-servlet-pubblico" method="post">
            <input type="hidden" name="pageName" value="home">
            <input type="submit" value="RITORNA ALLA HOMEPAGE">
        </form>
    </div>

</body>
</html>
