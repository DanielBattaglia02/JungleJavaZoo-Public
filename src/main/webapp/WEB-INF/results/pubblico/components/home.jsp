<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 02/06/2024
  Time: 17:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa è la home principale del sito, qui è presente una descrizione generale di quello che si può trovare sul nostro sito e al nostro zoo">
    <title>Homepage</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/home.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

        <!-- slideshow -->
    <div class="slideshow-container">

        <div class="mySlides fade">
            <div class="numbertext">1 / 2</div>
            <img alt="immagine per raggiungere pagine di habitat ed animali" src="${pageContext.request.contextPath}/img/slideshow/tigre.jpg">
            <div class="text" onclick="raggiungiHabitat()">SCOPRI I NOSTRI HABITAT ED ANIMALI</div>

            <!-- form nascosto -->
            <form id="habitat" action="visualizza-servlet-pubblico" method="post" style="display: none;">
                <input type="hidden" name="pageName" value="habitat">
            </form>
        </div>

        <div class="mySlides fade">
            <div class="numbertext">2 / 2</div>
            <img alt="immagine per raggiungere pagina chi siamo" src="${pageContext.request.contextPath}/img/slideshow/serpente.jpg">
            <div class="text" onclick="raggiungiChiSiamo()">SCOPRI CHI SIAMO</div>

            <!-- form nascosto -->
            <form id="chiSiamo" action="visualizza-servlet-pubblico" method="post" style="display: none;">
                <input type="hidden" name="pageName" value="chiSiamo">
            </form>
        </div>

        <a class="prev" onclick="plusSlides(-1)">❮</a>
        <a class="next" onclick="plusSlides(1)">❯</a>

    </div>
    <br>
    <div style="text-align:center">
        <span class="dot" onclick="currentSlide(1)"></span>
        <span class="dot" onclick="currentSlide(2)"></span>
    </div>

        <!-- primo contenuto -->
    <div class="main-part-container">
        <div class="img">
            <img alt="Immagine di un leone" src="${pageContext.request.contextPath}/img/galleria/leone.png">
        </div>
        <div class="contenuto">
            <div class="titolo">LE NOVITA'</div>
            <div class="descrizione">
                Benvenuti sul sito di <b>JungleJavaZoo</b>. L'apertura della struttura è da destinarsi a nuova data,
                ma siamo all'opera per la sua costruzione. Nel frattempo ti auguriamo una buona navigazione sulla
                nostro sito.
            </div>
        </div>
    </div>

        <!-- galleria -->
    <div class="gallery-container">
        <div class="box1">
            <a>
                <img alt="Immagine di un elefante" src="${pageContext.request.contextPath}/img/galleria/elefante.jpg">
            </a>
        </div>
        <div class="box2">
            <a>
                <img alt="Immagine di un lemure" src="${pageContext.request.contextPath}/img/galleria/lemure.jpg">
            </a>
        </div>
    </div>

        <!-- secondo contenuto -->
        <div class="main-part-container">
            <div class="img" style="float: right;">
                <img alt="Immagine di un lupo" src="${pageContext.request.contextPath}/img/galleria/lupo.png">
            </div>
            <div class="contenuto">
                <div class="titolo">LE NOSTRE TARIFFE</div>
                <div class="descrizione">
                    Accedendo al nostro tariffario ti sarà possibile conoscere le nostre
                    offerte e tutte le politiche che le riguardano. Ricordarti
                    che periodicamente ci saranno tariffe speciali in giorni caratteristici.
                    Visitando la pagina potrai anche acquistare i biglietti.
                </div>
                <div class="input" onclick="raggiungiTariffe()">SCOPRI TARIFFE</div>

                    <!-- form nascosto -->
                <form id="tariffe" action="visualizza-servlet-pubblico" method="post" style="display: none;">
                    <input type="hidden" name="pageName" value="tariffe">
                </form>
            </div>
        </div>

        <!-- seconda galleria -->
    <div class="gallery-container">
        <div class="box3">
            <a>
                <img alt="Immagine di un'aquila" src="${pageContext.request.contextPath}/img/galleria/aquila.png">
            </a>
        </div>
        <div class="box4">
            <a>
                <img alt="Immagine di uno squalo" src="${pageContext.request.contextPath}/img/galleria/squalo.png">
            </a>
        </div>
    </div>

            <!--terzo contenuto -->
        <div class="main-part-container">
            <div class="img">
                <img alt="Immagine di un tucano" src="${pageContext.request.contextPath}/img/galleria/tucano.png">
            </div>
            <div class="contenuto">
                <div class="titolo">COME CONTATTARCI</div>
                <div class="descrizione">
                    Attraverso il nostro form di contatto potrai chiedere supporto per qualsiasi
                    problematica e chiedere informazioni in merito a ciò che riguarda lo zoo.
                </div>
                <div class="input" onclick="raggiungiForm()">RAGGIUNGI MODULO DI CONTATTO</div>

                    <!-- form nascosto -->
                <form id="formContatto" action="visualizza-servlet-pubblico" method="post" style="display: none;">
                    <input type="hidden" name="pageName" value="contattaci">
                </form>
            </div>
        </div>

        <!-- calendario -->
    <div class="calendar-container">
        <div class="month">
            <ul>
                <li class="prev" id="prev">&#10094;</li>
                <li class="next" id="next">&#10095;</li>
                <li id="month-year"></li>
            </ul>
        </div>
        <ul class="weekdays">
            <li>Lun</li>
            <li>Mar</li>
            <li>Mer</li>
            <li>Gio</li>
            <li>Ven</li>
            <li>Sab</li>
            <li>Dom</li>
        </ul>
        <ul class="days" id="days">
            <!-- I giorni verranno generati dinamicamente con JavaScript -->
        </ul>
    </div>

    <script src="${pageContext.request.contextPath}/js/calendar.js"></script>
    <script src="${pageContext.request.contextPath}/js/slideshow.js"></script>

        <!-- script per adattare le immagini dei galleria-container -->
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            // Get the boxes
            const box1 = document.querySelector('.box1');
            const box2 = document.querySelector('.box2');
            const box3 = document.querySelector('.box3');
            const box4 = document.querySelector('.box4');

            // Function to set the height of box1 equal to box2 and box4 equal to box3
            function setBoxHeights() {
                box1.style.height = box2.clientHeight + "px";
                box4.style.height = box3.clientHeight + "px";
            }

            // Set the heights initially
            setBoxHeights();

            // Adjust heights when window is resized
            window.addEventListener('resize', setBoxHeights);
        });
    </script>

        <!-- script per collegare form a due div che fungono da bottono -->
    <script>
        function raggiungiTariffe()
        {
            document.getElementById('tariffe').submit();
        }

        function raggiungiForm()
        {
            document.getElementById('formContatto').submit();
        }

        function raggiungiChiSiamo()
        {
            document.getElementById('chiSiamo').submit();
        }

        function raggiungiHabitat()
        {
            document.getElementById('habitat').submit();
        }
    </script>

</body>
</html>
