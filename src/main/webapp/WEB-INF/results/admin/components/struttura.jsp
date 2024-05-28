<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 22/05/2024
  Time: 00:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>

    <title>Gestione strutture</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/struttura.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">GESTIONE STRUTTURE</div>

            <!-- riga1 ------------------------------------------------------------------------------->

            <div class="row">

                <div class="colonna">
                    <div class="box" onclick="visualizzaHabitat()">
                        <div class="titolo">HABITAT</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="habitat" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="habitat">
                </form>

                <div class="colonna">
                    <div class="box" onclick="visualizzaBarRistorante()">
                        <div class="titolo">BAR-RISTORANTI</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="bar_ristorante" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="bar_ristorante">
                </form>

            </div>

            <script>

                /****************riga1**********************/

                function visualizzaHabitat() {
                    document.getElementById('habitat').submit();
                }
                function visualizzaBarRistoranti() {
                    document.getElementById('bar_ristorante').submit();
                }

            </script>

        </div>
    </div>

</body>
</html>
