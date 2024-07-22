<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina mostra la lista degli admin del sito">
    <title>Lista admin</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/admin.css" type="text/css">


</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">LISTA ADMIN</div>

            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
            <!-- form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="utente">
            </form>

            <table>
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Username</th>
                    <th align="left">Registrazione</th>
                    <th align="left">Ultimo accesso</th>
                </tr>
                <c:forEach var="utente" items="${listaAdmin}">
                    <tr>
                        <td>${utente.ID}</td>
                        <td>${utente.username}</td>
                        <td>${utente.data_Registrazione}</td>
                        <td>${utente.data_Ultimo_Accesso}</td>
                    </tr>
                </c:forEach>
            </table>

        </div>
    </div>

    <script>
        function tornaIndietro(){
            document.getElementById('tornaIndietro').submit();
        }
    </script>

</body>
</html>
