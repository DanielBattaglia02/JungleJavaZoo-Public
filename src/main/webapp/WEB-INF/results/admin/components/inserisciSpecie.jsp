<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina permette l'aggiunta di una nuova specie al sito">
    <title>Inserisci nuova specie</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/inserisciSpecie.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">INSERIMENTO SPECIE</div>

            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
            <!-- form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="specie">
            </form>

            <div class="contenitore-modifica-inserimento">
                <form action="inserisci-servlet-admin" method="post">
                    <input type="hidden" name="pageName" value="specie">

                    <label>NOME</label>
                    <input type="text" name="nome" required>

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
