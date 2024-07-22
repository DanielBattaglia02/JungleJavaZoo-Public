<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina permette l'aggiunta di un biglietto al sito">
    <title>Inserisci biglietto</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/inserisciBiglietto.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">INSERISCI NUOVO BIGLIETTO</div>

            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
            <!-- form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="biglietto">
            </form>

            <div class="contenitore-modifica-inserimento">
                <form action="inserisci-servlet-admin" method="post">
                    <input type="hidden" name="pageName" value="biglietto">

                    <label>TIPO</label>
                    <input type="text" name="tipo">

                    <label>TARIFFA</label>
                    <input type="text" name="tariffa">

                    <label>NOTE</label>
                    <textarea name="note"></textarea>

                    <input type="submit" value="SALVA">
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
