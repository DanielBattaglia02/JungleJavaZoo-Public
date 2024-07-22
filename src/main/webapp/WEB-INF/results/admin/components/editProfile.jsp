<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    String message = (String) request.getAttribute("message");
%>


<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per modificare il proprio profilo da admin">
    <title>My profile</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/editProfile.css" type="text/css">
</head>
<body>

    <div class="main-container">
        <div class="main">

            <%
                if(message!=null)
                {
                    if(message.equals("0"))
                    {
            %>

            <div class="sbagliato">Errore aggiornamento! Username già presente</div>

            <%
                    }
                    else if (message.equals("1"))
                    {
            %>

            <div class="corretto">Aggiornamento dell'username avvenuto con successo!</div>

            <%
                    }
                    else if (message.equals("2"))
                    {
            %>

            <div class="sbagliato">Errore nell'aggiornamento dell'username!</div>

            <%
                    }
                    else if (message.equals("3"))
                    {
            %>

            <div class="corretto">Password aggiornata con successo!</div>

            <%
                    }
                    else if (message.equals("4"))
                    {
            %>

            <div class="sbagliato">Errore aggiornamento della password!</div>

            <%
                    }
                }
            %>

            <div class="titolo">EDIT PROFILE</div>

            <div class="contenitore-modifica-inserimento">
                <form action="modifica-servlet-admin" id="form" method="post">
                    <input type="hidden" name="ID" value="${admin.ID}">
                    <input type="hidden" name="pageName" value="editProfile">

                    <label>USERNAME</label>
                    <input type="text" name="username" id="username" value="${admin.username}" required>

                    <input type="submit" value="AGGIORNA">
                </form>

                <form action="visualizza-servlet-admin" method="post">
                    <input type="hidden" name="ID" value="${admin.ID}">
                    <input type="hidden" name="pageName" value="cambioPasswordAdmin">
                    <input type="submit" value="VAI AL CAMBIO DELLA PASSWORD">
                </form>
            </div>

        </div>
    </div>

    <script>
        document.getElementById('form').addEventListener('submit', function(event)
        {
            if (!confirm("Confermi?"))
            {
                event.preventDefault();
            }
        });
    </script>

</body>
</html>
