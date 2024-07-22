<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 22/05/2024
  Time: 01:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina serve per la gestione degli utenti del sito">
    <title>Gestione utenti</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/utente.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">GESTIONE UTENTI</div>

            <!-- riga1 ------------------------------------------------------------------------------->

            <div class="row">

                <div class="colonna">
                    <div class="box" onclick="visualizzaUtenti()">
                        <div class="titolo">UTENTI REGISTRATI</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="utenteIscritto" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="utenteRegistrato">
                </form>

                <div class="colonna">
                    <div class="box" onclick="visualizzaAdmin()">
                        <div class="titolo">ADMIN</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="admin" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="admin">
                </form>

            </div>

            <script>

                /****************riga1**********************/

                function visualizzaUtenti() {
                    document.getElementById('utenteIscritto').submit();
                }
                function visualizzaAdmin() {
                    document.getElementById('admin').submit();
                }

            </script>

        </div>
    </div>

</body>
</html>
