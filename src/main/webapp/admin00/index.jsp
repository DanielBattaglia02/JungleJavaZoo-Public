<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
        /*dopo il logout, non si potrà più accedere alle pagine protette poichè non saranno
        memorizzate nella cache del browser*/
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0
    response.setDateHeader("Expires", 0); // Proxies

    String result = request.getParameter("error");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per fare il log-in per gli amministratori del sito">
    <title>Pagina di login per gli amministratori</title>
    <link rel="stylesheet" href="../css/admin/login.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <div class="header">
        <img alt="scritta lato admin" src="../img/aziendale/scrittaLatoAdmin.png">
    </div>

    <div class="box">

        <div class="leftside">
            <div>
                <h1 align="center">AREA AMMINISTRATIVA</h1>
            </div>

            <form action="../login-servlet-admin" method="post" autocomplete="off">
                <input type="text" id="username" name="username" placeholder="Username" required>

                <input type="password" id="pass" name="pass" placeholder="Password" required>

                <input type="submit" value="ACCEDI">
            </form>
        </div>

        <div class="rightside">
            <img alt="logo junglejavazoo" src="../img/aziendale/logo.png">
        </div>

        <%
            if(result!=null && result.equals("1"))
            {
        %>

        <br>
        <p style="color:red;">Errore nelle credenziali</p>

        <%
            }
        %>

    </div>

</body>
</html>
