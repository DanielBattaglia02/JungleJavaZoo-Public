<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina serve per fare il login al sito">
    <title>Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/login.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <div class="login-container">

        <%
            if(message!=null)
            {
                if(message.equals("1"))
                {
        %>

        <script>
            alert("Errore! Credenziali errate");
        </script>

        <%
                }
                else if(message.equals("3"))
                {
        %>

            <script>
                alert("Registrazione effettuata con successo!");
            </script>

            <%
                }
                else if(message.equals("4"))
                {
            %>

        <script>
            alert("Problemi nella registrazione!");
        </script>

        <%
                }
                else if(message.equals("5"))
                {
        %>

        <script>
            alert("Registrazione fallita! OTP non corretto");
        </script>

        <%
                }
            }
        %>

        <h1>LOGIN</h1>
        <form action="login-servlet-pubblico" method="POST">
            <label for="username">Username:</label>
            <input type="text" id="username" name="username" required>

            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>

            <button type="submit">Accedi</button>
        </form>
        <a class="register-link" onclick="redirectTo('registrazione')">Non hai un account? Registrati</a>

        <form id="hiddenForm" action="visualizza-servlet-pubblico" method="post" style="display:none;">
            <input type="hidden" name="pageName" id="hiddenPageName" value="">
        </form>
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
