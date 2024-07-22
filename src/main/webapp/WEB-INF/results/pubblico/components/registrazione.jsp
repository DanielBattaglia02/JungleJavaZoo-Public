<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String message = (String) request.getAttribute("message");
%>

<%
    if(message!=null)
    {
        if(message.equals("1"))
        {
%>

        <script>
            alert("Registrazione non possibile! E-mail già in uso.");
        </script>

<%
        }
        else if(message.equals("2"))
        {
%>

        <script>
            alert("Registrazione non possibile! Username già in uso.");
        </script>

<%
        }
    }
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina serve per fare la registrazione al sito qualora non si avesse già un account registrato">
    <title>Modulo di registrazione</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/registrazione.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

<div class="login-container">
    <h1>MODULO DI REGISTRAZIONE</h1>
    <form action="visualizza-servlet-pubblico" method="POST">
        <input type="hidden" name="pageName" value="registrazioneEffettuata">

        <label for="nome">Nome:</label>
        <input type="text" id="nome" name="nome" required>

        <label for="cognome">Cognome:</label>
        <input type="text" id="cognome" name="cognome" required>

        <label for="username">Nome utente:</label>
        <input type="text" id="username" name="username" required>

        <label for="email">Email:</label>
        <input type="email" id="email" name="email" required>

        <label for="data">Data di nascita:</label>
        <input type="date" id="data" name="data" required>

        <label>Sesso:</label>
        <div class="radio-group">
            <label for="uomo">
                <input type="radio" id="uomo" name="sesso" value="uomo" required> Uomo
            </label>
            <label for="donna">
                <input type="radio" id="donna" name="sesso" value="donna" required> Donna
            </label>
        </div>

        <label for="password">Password:</label>
        <div class="info">
            (1 carattere maiuscolo, uno minuscolo, un numero e un carattere speciale tra i seguenti: !?@_.,;:%$=' )
        </div>
        <input type="password" name="password" id="password" pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[!?@_.,;:%$=']).{8,}" title="Di lunghezza minima pari a 8, deve contenere una lettera maiuscola, minuscola, un numero e un carattere speciale tra !?@_.,;:%$='" required>

        <label>
            <input type="checkbox" name="terms" required> Accetto termini e condizioni
        </label>

        <button type="submit">Conferma</button>
    </form>
</div>

</body>
</html>
