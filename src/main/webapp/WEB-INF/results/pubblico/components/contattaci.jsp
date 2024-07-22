<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="In quesat pagina è presente un form da compilare per contattare gli admin del sito e chiedere informazioni di ogni tipo">
    <title>Contattaci</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/contattaci.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <h1>MODULO DI CONTATTO</h1>
    <div class="container">
        <form action="visualizza-servlet-pubblico" method="post">
            <input type="hidden" name="pageName" value="invioContatto">
            <div class="form-group">
                <label for="nome">NOME:</label>
                <input type="text" id="nome" name="nome" required>
            </div>
            <div class="form-group">
                <label for="cognome">COGNOME:</label>
                <input type="text" id="cognome" name="cognome" required>
            </div>
            <div class="form-group">
                <label for="email">EMAIL:</label>
                <input type="email" id="email" name="email" required>
            </div>
            <div class="form-group">
                <label for="oggetto">OGGETTO:</label>
                <input type="text" id="oggetto" name="oggetto" required></input>
            </div>
            <div class="form-group">
                <label for="testo">MESSAGGIO/RICHIESTA:</label>
                <textarea id="testo" name="testo" required></textarea>
            </div>
            <div class="form-group">
                <button type="submit">INVIA</button>
            </div>
        </form>
    </div>

</body>
</html>

