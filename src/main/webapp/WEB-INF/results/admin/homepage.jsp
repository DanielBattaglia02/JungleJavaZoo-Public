<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String PageN = request.getParameter("pageName");
    String message = (String) request.getAttribute("message");
    request.setAttribute("message", message);
%>

<html>
<head>

    <title>Homepage admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/template/template.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

        <!-- Header -->
    <div class="header">
        <div class="boxScritta">
            <div class="scritta">
                <img src="${pageContext.request.contextPath}/img/aziendale/scrittaLatoAdmin.png">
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
                <li><a href="${pageContext.request.contextPath}/statistiche-servlet">STATISTICHE</a></li>
                <li><a href="${pageContext.request.contextPath}/visualizza-servlet-admin?pageName=editprofile">EDIT PROFILE</a></li>
                <li><a href="${pageContext.request.contextPath}/logout-servlet-admin">LOGOUT</a></li>
            </ul>
        </div>
        <div class="logo">
            <img src="${pageContext.request.contextPath}/img/aziendale/logo.png">
        </div>
    </div>

    <%@ page import="jakarta.servlet.RequestDispatcher" %>
    <% RequestDispatcher dispatcher = request.getRequestDispatcher("components/" + PageN + ".jsp"); %>
    <% dispatcher.include(request, response); %>

</body>
</html>