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
                <form method="post" action="">
                    <input type="hidden" name="" value="">
                    <input type="email" name="email" id="email">
                    <input type="submit" value="INVIA">
                </form>
            </div>
        </div>

        <div class="pagine-container">
            <div class="box">
                <div class="tipo">PAGINE</div>
                <a href="">Home</a>
                <a href="">Chi siamo</a>
                <a href="">Animali</a>
                <a href="">Habitat</a>
                <a href="">Tariffe</a>
                <a href="">Contattaci</a>
            </div>
            <div class="box">
                <div class="tipo">ACQUISTI</div>
                <a href="">Area personale</a>
                <a href="">Acquisto biglietti</a>
                <a href="">Carrello</a>
            </div>
            <div class="box">
                <div class="tipo">DOCUMENTI</div>
                <a href="">&copy;Copyright 2024</a>
                <a href="">Cookie policy</a>
                <a href="">Privacy policy</a>
            </div>
            <div class="box">
                <div class="tipo">CONTATTI</div>
                <a href="">email@gmail.com</a>
                <a href="">pec@pec.it</a>
                <a href="">fax:fax000asdsaf</a>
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

            <div class="box-right"><a href="">JungleJavaZoo</a></div>
        </div>
    </div>

</body>
</html>
