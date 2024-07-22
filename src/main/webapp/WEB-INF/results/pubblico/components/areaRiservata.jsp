<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa è l'area riservata di un utente loggato al sito">
    <title>Chi siamo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/areaRiservata.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <h1 align="center">AREA RISERVATA</h1>

    <div class="box-area-riservata" onclick="logout()">LOGOUT</div>
    <div class="box-area-riservata" onclick="ordini()">CRONOLOGIA ORDINI</div>

        <!-- form nascosto 1-->
    <form action="logout-servlet-pubblico" id="form1" method="post" style="display: none">
    </form>

        <!-- form nascosto 2-->
    <form action="visualizza-loggato" id="form2" method="post" style="display: none">
        <input type="hidden" name="pageName" value="cronologiaOrdini">
    </form>

    <script>
        function logout() {
            if (confirm("Sei sicuro di voler effettuare il logout?")) {
                document.getElementById('form1').submit();
            }
        }

        function ordini() {
            document.getElementById('form2').submit();
        }
    </script>

</body>
</html>
