<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 02/06/2024
  Time: 17:55
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>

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
                    <input type="email" name="email" id="email">
                    <input type="submit" value="INVIA">
                </form>
            </div>
        </div>

        <div class="pagine-container">
            <div class="box">
                <div class="tipo">PAGINE</div>
                <a  onclick="redirectTo('contattaci')">Home</a>
                <a  onclick="redirectTo('chiSiamo')">Chi siamo</a>
                <a href="">Animali</a>
                <a href="">Habitat</a>
                <a  onclick="redirectTo('tariffe')">Tariffe</a>
                <a onclick="redirectTo('contattaci')">Contattaci</a>
            </div>
            <div class="box">
                <div class="tipo">ACQUISTI</div>
                <a href="">Area personale</a>
                <a href="">Acquisto biglietti</a>
                <a href="">Carrello</a>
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
                    <a><img class="icona" src="${pageContext.request.contextPath}/img/social/instagram.png"></a>
                </div>
                <div class="box">
                    <a><img class="icona" src="${pageContext.request.contextPath}/img/social/facebook.png"></a>
                </div>
                <div class="box">
                    <a><img class="icona" src="${pageContext.request.contextPath}/img/social/x.png"></a>
                </div>
                <div class="box">
                    <a><img class="icona" src="${pageContext.request.contextPath}/img/social/tiktok.png"></a>
                </div>
            </div>

            <div class="box-right"><a onclick="redirectTo('home')">JungleJavaZoo</a></div>

            <form id="hiddenForm" action="visualizza-servlet-pubblico" method="post" style="display:none;">
                <input type="hidden" name="pageName" id="hiddenPageName" value="">
            </form>
        </div>
    </div>

    <script type="text/javascript">
        function redirectTo(pageName)
        {
            document.getElementById('hiddenPageName').value = pageName;
            document.getElementById('hiddenForm').submit();
        }
    </script>

</body>
</html>
