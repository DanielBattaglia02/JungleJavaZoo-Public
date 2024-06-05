<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 02/06/2024
  Time: 17:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>

    <title>Homepage</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/home.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <!-- slideshow -->
    <div class="slideshow-container">

        <div class="mySlides fade">
            <div class="numbertext">1 / 2</div>
            <img src="${pageContext.request.contextPath}/img/slideshow/tigre.jpg">
            <div class="text">SCOPRI I NOSTRI ANIMALI</div>
        </div>

        <div class="mySlides fade">
            <div class="numbertext">2 / 2</div>
            <img src="${pageContext.request.contextPath}/img/slideshow/serpente.jpg">
            <div class="text">GUARDA I NOSTRI HABITAT</div>
        </div>

        <a class="prev" onclick="plusSlides(-1)">❮</a>
        <a class="next" onclick="plusSlides(1)">❯</a>

    </div>
    <br>

    <div style="text-align:center">
        <span class="dot" onclick="currentSlide(1)"></span>
        <span class="dot" onclick="currentSlide(2)"></span>
    </div>

    <div class="gallery-container">
        <div class="box1">
            <a>
                <img src="${pageContext.request.contextPath}/img/galleria/elefante.jpg">
            </a>
        </div>
        <div class="box2">
            <a>
                <img src="${pageContext.request.contextPath}/img/galleria/lemure.jpg">
            </a>
        </div>
        <div class="box3">
            <a>
                <img src="${pageContext.request.contextPath}/img/galleria/aquila.png">
            </a>
        </div>
        <div class="box4">
            <a>
                <img src="${pageContext.request.contextPath}/img/galleria/squalo.png">
            </a>
        </div>
    </div>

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

</body>
</html>
