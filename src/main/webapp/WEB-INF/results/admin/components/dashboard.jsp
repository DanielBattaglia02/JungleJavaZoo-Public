<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="desctription" content="Questa pagina è la dashboard del lato admin">
    <title>Dashboard</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/dashboard.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">DASHBOARD</div>

            <!-- riga1 ------------------------------------------------------------------------------->

            <div class="row">

                <div class="colonna">
                    <div class="box" onclick="visualizzaUtenti()">
                        <div class="titolo">UTENTI</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="utenti" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="utente">
                </form>

                <div class="colonna">
                    <div class="box" onclick="visualizzaOrdini()">
                        <div class="titolo">ORDINI</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="ordine" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="ordine">
                </form>

                <div class="colonna">
                    <div class="box" onclick="visualizzaBiglietti()">
                        <div class="titolo">BIGLIETTI</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="biglietti" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="biglietto">
                </form>

                <div class="colonna">
                    <div class="box" onclick="visualizzaNewsletter()">
                        <div class="titolo">NEWSLETTER</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="newsletter" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="newsletter">
                </form>

            </div>

            <!-- riga2 ------------------------------------------------------------------------------->

            <div class="row">

                <div class="colonna">
                    <div class="box" onclick="visualizzaSpecie()">
                        <div class="titolo">SPECIE</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="specie" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="specie">
                </form>

                <div class="colonna">
                    <div class="box" onclick="visualizzaAnimali()">
                        <div class="titolo">ANIMALI</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="animali" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="animale">
                </form>

                <div class="colonna">
                    <div class="box" onclick="visualizzaAree()">
                        <div class="titolo">AREE</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="aree" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="area">
                </form>

                <div class="colonna">
                    <div class="box" onclick="visualizzaHabitat()">
                        <div class="titolo">HABITAT</div>
                    </div>
                </div>
                <!-- Form nascosto -->
                <form id="habitat" action="visualizza-servlet-admin" method="post" style="display:none;">
                    <input type="hidden" name="pageName" value="habitat">
                </form>

            </div>

        </div>
    </div>

    <script>

        /****************riga1**********************/

        function visualizzaUtenti() {
            document.getElementById('utenti').submit();
        }
        function visualizzaOrdini() {
            document.getElementById('ordine').submit();
        }
        function visualizzaBiglietti() {
            document.getElementById('biglietti').submit();
        }
        function visualizzaNewsletter() {
            document.getElementById('newsletter').submit();
        }

        /****************riga2**********************/

        function visualizzaAnimali() {
            document.getElementById('animali').submit();
        }
        function visualizzaSpecie() {
            document.getElementById('specie').submit();
        }
        function visualizzaAree() {
            document.getElementById('aree').submit();
        }
        function visualizzaHabitat() {
            document.getElementById('habitat').submit();
        }
    </script>

</body>
</html>
