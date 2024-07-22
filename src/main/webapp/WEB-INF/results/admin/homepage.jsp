<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String PageN = request.getParameter("pageName");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina è la homepage del lato admin">
    <title>Homepage admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/template/template.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

        <!-- Header -->
    <div class="header">
        <div class="hamburger">
            <div class="bar"></div>
            <div class="bar"></div>
            <div class="bar"></div>
        </div>

        <div class="boxScritta">
            <div class="scritta">
                <a href="${pageContext.request.contextPath}/visualizza-servlet-admin?pageName=dashboard"><img src="${pageContext.request.contextPath}/img/aziendale/scrittaLatoAdmin.png"></a>
            </div>
        </div>

        <div class="boxUsername">
            <div class="username">
                Admin: <%= session.getAttribute("username") %>
            </div>
        </div>
    </div>


    <div class="leftside">
        <div class="verticalNav">
            <ul>
                <li><a href="${pageContext.request.contextPath}/visualizza-servlet-admin?pageName=dashboard">DASHBOARD</a></li>
                <li><a href="${pageContext.request.contextPath}/visualizza-servlet-admin?pageName=editProfile">EDIT PROFILE</a></li>
                <li><a onclick="confirmLogout(event)">LOGOUT</a></li>
            </ul>
        </div>
        <div class="logo">
            <a href="${pageContext.request.contextPath}/visualizza-servlet-admin?pageName=dashboard"><img alt="Logo sito" src="${pageContext.request.contextPath}/img/aziendale/logo.png"></a>
        </div>
    </div>

    <%@ page import="jakarta.servlet.RequestDispatcher" %>
    <% RequestDispatcher dispatcher = request.getRequestDispatcher("components/" + PageN + ".jsp"); %>
    <% dispatcher.include(request, response); %>

    <script>
        function confirmLogout(event)
        {
            if (confirm("Sei sicuro di voler effettuare il logout?"))
            {
                window.location.href = "${pageContext.request.contextPath}/logout-servlet-admin";
            }
            else
            {
                event.preventDefault();
            }
        }
    </script>

    <script>
        let hamburger = document.querySelector('.hamburger');
        let leftside = document.querySelector('.leftside');

        hamburger.addEventListener("click", function()
        {
            leftside.classList.toggle("show");
        });
    </script>

</body>
</html>