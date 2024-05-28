<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 22/05/2024
  Time: 01:01
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>

    <title>Gestione ordini</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/ordine.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">GESTIONE ORDINI</div>

            <!-- riga1 ------------------------------------------------------------------------------->

            <div class="row">

                <div class="colonna">
                    <div class="box" onclick="visualizzaOrdiniEffettuati()">
                        <div class="titolo">ORDINI EFFETTUATI</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="ordineEffettuato" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="ordineEffettuato">
                </form>

                <div class="colonna">
                    <div class="box" onclick="visualizzaOrdiniRimborsati()">
                        <div class="titolo">ORDINI RIMBORSATI</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="ordineRimborsato" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="ordineRimborsato">
                </form>

            </div>

        </div>
    </div>

    <script>

        /****************riga1**********************/

        function visualizzaOrdiniEffettuati() {
            document.getElementById('ordineEffettuato').submit();
        }
        function visualizzaOrdiniRimborsati() {
            document.getElementById('ordineRimborsato').submit();
        }

    </script>

</body>
</html>
