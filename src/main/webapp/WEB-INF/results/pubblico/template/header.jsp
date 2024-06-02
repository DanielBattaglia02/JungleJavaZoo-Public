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

    <title>Header</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/template/header.css" type="text/css">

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

            <navbar class="menu">
                <ul>
                    <li><a href="">HOME</a></li>
                    <li><a href="">CHI SIAMO</a></li>
                    <li><a href="">SCOPRI IL PARCO</a></li>
                    <li><a href="">TARIFFE</a></li>
                    <li><a href="">CONTATTACI</a></li>
                </ul>
            </navbar>

            <navbar class="menu">
                <ul>
                    <li><a href="">ACQUISTA IL TUO BIGLIETTO</a></li>
                    <li><a href="">CARRELLO</a></li>
                </ul>
            </navbar>
        </div>

    </div>

</body>
</html>
