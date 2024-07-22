<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questo è l'header del sito, presenta la navbar con tutte le pagine del sito e il pulsante per il login">
    <title>Header</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/template/header.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <div class="header">

        <div class="sezione-user">
            <div class="profilo">

                <img alt="Icona profilo" class="icona" src="${pageContext.request.contextPath}/img/user/iconaProfilo.png">

                <%
                    HttpSession httpSession = request.getSession();

                    if(httpSession!=null && httpSession.getAttribute("ruolo")!=null)
                    {
                        if(httpSession.getAttribute("ruolo").equals("utente"))
                        {
                %>

                <div class="areaRiservata" onclick="redirectTo2('areaRiservata')">AREA RISERVATA</div>

                <%
                        }
                        else
                        {
                %>

                <div class="login" onclick="redirectTo('login')">LOGIN</div>

                <%
                        }
                    }
                    else
                    {

                %>

                <div class="login" onclick="redirectTo('login')">LOGIN</div>

                <%
                    }
                %>

            </div>
        </div>

        <div class="contenitore-navbar">
            <a onclick="redirectTo('home')">
                <img alt="Logo sito" class="logo" src="${pageContext.request.contextPath}/img/aziendale/logo.png">
            </a>

            <navbar class="menu1">
                <ul>
                    <li><a onclick="redirectTo('home')">HOME</a></li>
                    <li><a onclick="redirectTo('chiSiamo')">CHI SIAMO</a></li>
                    <li class="dropdown">
                        <a class="dropbtn">SCOPRI IL PARCO<span class="arrow">&#9662;</span></a>
                        <!-- Tendina sotto "Scopri il parco" -->
                        <ul id="myDropdown" class="dropdown-content">
                            <li><a onclick="redirectTo('habitat')">HABITAT ED ANIMALI</a></li>
                        </ul>
                    </li>
                    <li><a onclick="redirectTo('tariffe')">TARIFFE</a></li>
                    <li><a onclick="redirectTo('contattaci')">CONTATTACI</a></li>
                    <li><a onclick="redirectTo('shop')">ACQUISTA IL TUO BIGLIETTO</a></li>
                </ul>
            </navbar>

            <!-- form nascosto1 -->
            <form id="hiddenForm" action="visualizza-servlet-pubblico" method="post" style="display:none;">
                <input type="hidden" name="pageName" id="hiddenPageName" value="">
            </form>

            <!-- form nascosto2 -->
            <form id="hiddenForm2" action="visualizza-loggato" method="post" style="display:none;">
                <input type="hidden" name="pageName" id="hiddenPageName2" value="">
            </form>

            <navbar class="menu2">
                <ul>
                    <li><a onclick="redirectTo('carrello')">CARRELLO</a></li>
                </ul>
            </navbar>

            <div class="hamburger">
                <div class="bar"></div>
                <div class="bar"></div>
                <div class="bar"></div>
            </div>
        </div>

    </div>

    <!-- rimpicciolire il menù1 -->
    <script>
        let hamburger = document.querySelector('.hamburger');
        let menu1 = document.querySelector('.menu1');

        hamburger.addEventListener("click", function() {
            menu1.classList.toggle("show");
        });
    </script>

    <!-- per mostrare il dropdown, ovvero il menù a tendina -->
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            var dropbtn = document.querySelector('.dropbtn');
            var dropdown = document.querySelector('.dropdown-content');

            // Funzione per mostrare il dropdown
            function showDropdown() {
                dropdown.classList.add('show2');
            }

            // Mostra il dropdown quando il mouse passa sopra il bottone
            dropbtn.addEventListener('mouseenter', showDropdown);

            // Nasconde il dropdown quando il mouse lascia il dropdown
            dropdown.addEventListener('mouseleave', function(event) {
                if (!dropbtn.contains(event.relatedTarget)){
                    dropdown.classList.remove('show2');
                }
            });

            // Nasconde il dropdown quando il mouse lascia il bottone
            dropbtn.addEventListener('mouseleave', function(event) {
                if (!dropdown.contains(event.relatedTarget)) {
                    dropdown.classList.remove('show2');
                }
            });
        });
    </script>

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