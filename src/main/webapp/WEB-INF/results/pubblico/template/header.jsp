<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>

    <title>Header</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/template/header.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <div class="header">

        <div class="sezione-user">
            <div class="profilo">
                <img class="icona" src="${pageContext.request.contextPath}/img/user/iconaProfilo.png">

                <div class="login">LOGIN</div>
            </div>
        </div>

        <div class="contenitore-navbar">
            <a href="">
                <img class="logo" src="${pageContext.request.contextPath}/img/aziendale/logo.png">
            </a>

            <navbar class="menu1">
                <ul>
                    <li><a href="">HOME</a></li>
                    <li><a href="">CHI SIAMO</a></li>
                    <li class="dropdown">
                        <a class="dropbtn">SCOPRI IL PARCO<span class="arrow">&#9662;</span></a>
                        <!-- Tendina sotto "Scopri il parco" -->
                        <ul id="myDropdown" class="dropdown-content">
                            <li><a href="">ANIMALI</a></li>
                            <li><a href="">HABITAT</a></li>
                        </ul>
                    </li>
                    <li><a href="">TARIFFE</a></li>
                    <li><a href="">CONTATTACI</a></li>
                    <li><a href="">ACQUISTA IL TUO BIGLIETTO</a></li>
                </ul>
            </navbar>

            <navbar class="menu2">
                <ul>
                    <li><a href="">CARRELLO</a></li>
                </ul>
            </navbar>

            <div class="hamburger">
                <div class="bar"></div>
                <div class="bar"></div>
                <div class="bar"></div>
            </div>
        </div>

    </div>

    <script>

        /********per rimpicciolire il menù*********/

        let hamburger = document.querySelector('.hamburger');
        let menu1 = document.querySelector('.menu1');

        hamburger.addEventListener("click", function() {
            menu1.classList.toggle("show");
        });

        /**********per mostrare il dropdown, ovvero il menù a tendina********************/

        document.querySelector('.arrow').addEventListener("click", function() {
            document.getElementById("myDropdown").classList.toggle("show2");
        });

        // Close the dropdown if the user clicks outside of it
        window.onclick = function(event) {
            if (!event.target.matches('.dropbtn') && !event.target.matches('.arrow')) {
                var dropdowns = document.getElementsByClassName("dropdown-content");
                for (var i = 0; i < dropdowns.length; i++) {
                    var openDropdown = dropdowns[i];
                    if (openDropdown.classList.contains('show2')) {
                        openDropdown.classList.remove('show2');
                    }
                }
            }
        }
    </script>

</body>
</html>