<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa è una pagina di controllo in fase di registrazione per le e-mail già utilizzate">
    <title>Email già utilizzata</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/emailgiautilizzata.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <h2>Email Già Registrata</h2>
    <p class="message">L'email inserita è già stata registrata.</p>
    <div class="button">
        <form action="visualizza-servlet-pubblico" method="post">
            <input type="hidden" name="pageName" value="home">
            <input type="submit" value="RITORNA ALLA HOMEPAGE">
        </form>
    </div>

</body>
</html>
