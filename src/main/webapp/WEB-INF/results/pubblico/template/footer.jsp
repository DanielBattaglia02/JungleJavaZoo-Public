<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questo è il footer della pagina che presenza i collegamenti a tutto il resto del sito e il campo perl'iscrizione alla newsletter">
    <title>Footer</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/template/footer.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <div class="footer-container">
        <div class="newsletter-container">
            <div class="titolo">ISCRIZIONE NEWSLETTER</div>
            <div class="descrizione">
                Inserendo la tua e-mail, potrai rimanere aggiornato su tutte le novità del nostro zoo.
            </div>
            <div class="input-newsletter">
                <form method="post" action="visualizza-servlet-pubblico">
                    <input type="hidden" name="pageName" value="verifica">
                    <label for="e-mail" style="float:left;">E-mail</label><br>
                    <input id="e-mail" type="email" name="email" id="email">
                    <input type="submit" value="INVIA">
                </form>
            </div>
        </div>

        <div class="pagine-container">
            <div class="box">
                <div class="tipo">PAGINE</div>
                <a onclick="redirectTo('contattaci')">Home</a>
                <a onclick="redirectTo('chiSiamo')">Chi siamo</a>
                <a onclick="redirectTo('habitat')">Habitat e animali</a>
                <a onclick="redirectTo('tariffe')">Tariffe</a>
                <a onclick="redirectTo('contattaci')">Contattaci</a>
            </div>
            <div class="box">
                <div class="tipo">ACQUISTI</div>
                <a onclick="redirectTo2('areaRiservata')">Area riservata</a>
                <a onclick="redirectTo2('shop')">Acquisto biglietti</a>
                <a onclick="redirectTo('carrello')">Carrello</a>
            </div>
            <div class="box">
                <div class="tipo">DOCUMENTI</div>
                <a>&copy;Copyright 2024</a>
                <a>Cookie policy</a>
                <a>Privacy policy</a>
            </div>
            <div class="box">
                <div class="tipo">CONTATTI</div>
                <a>email@gmail.com</a>
                <a>pec@pec.it</a>
                <a>fax:fax000asdsaf</a>
            </div>
        </div>

        <div class="social-container">
            <div class="box-container">
                <div class="box">
                    <img alt="Instagram" class="icona" src="${pageContext.request.contextPath}/img/social/instagram.png">
                </div>
                <div class="box">
                    <img alt="Facebook" class="icona" src="${pageContext.request.contextPath}/img/social/facebook.png">
                </div>
                <div class="box">
                    <img alt="X" class="icona" src="${pageContext.request.contextPath}/img/social/x.png">
                </div>
                <div class="box">
                    <img alt="Tiktok" class="icona" src="${pageContext.request.contextPath}/img/social/tiktok.png">
                </div>
            </div>

            <div class="box-right"><a onclick="redirectTo('home')">JungleJavaZoo</a></div>

            <!-- form nascosto1 -->
            <form id="hiddenForm" action="visualizza-servlet-pubblico" method="post" style="display:none;">
                <input type="hidden" name="pageName" id="hiddenPageName" value="">
            </form>

            <!-- form nascosto2 -->
            <form id="hiddenForm2" action="visualizza-loggato" method="post" style="display:none;">
                <input type="hidden" name="pageName" id="hiddenPageName2" value="">
            </form>
        </div>
    </div>

    <script type="text/javascript">
        function redirectTo(pageName)
        {
            document.getElementById('hiddenPageName').value = pageName;
            document.getElementById('hiddenForm').submit();
        }

        function redirectTo2(pageName)
        {
            document.getElementById('hiddenPageName2').value = pageName;
            document.getElementById('hiddenForm2').submit();
        }
    </script>

</body>
</html>
