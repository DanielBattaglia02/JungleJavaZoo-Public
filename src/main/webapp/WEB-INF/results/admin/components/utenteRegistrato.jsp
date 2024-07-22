<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina serve per visualizzare tutti gli utenti registrati al sito">
    <title>Gestione Utenti registrati</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/utenteRegistrato.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">GESTIONE UTENTI REGISTRATI</div>

            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
            <!-- form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="utente">
            </form>

            <div class="ricerca">
                <!-- Aggiungi l'input per la ricerca -->
                <input type="text" id="searchInput" onkeyup="searchOrdini()" placeholder="Cerca per nome...">
            </div>

            <table id="ordiniTable">
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Username</th>
                    <th align="center">Nome</th>
                    <th align="left">Cognome</th>
                    <th align="left">Sesso</th>
                    <th align="left">E-mail</th>
                    <th align="left">Nascita</th>
                    <th align="center">Carrello</th>
                    <th align="left">Registrazione</th>
                    <th align="left">Ultimo accesso</th>
                </tr>
                <c:forEach var="utente" items="${listaUtenti}">
                    <tr>
                        <td>${utente.ID}</td>
                        <td>${utente.username}</td>
                        <td>${utente.nome}</td>
                        <td>${utente.cognome}</td>
                        <td>${utente.sesso}</td>
                        <td>${utente.email}</td>
                        <td>${utente.data_Di_Nascita}</td>
                        <form action="visualizza-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="carrello" value="${utente.IDcarrello}">
                                <input type="hidden" name="pageName" value="carrello">
                                <input class="bottone" type="submit" value="Dettagli">
                            </td>
                        </form>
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

    <script>
        function searchOrdini()
        {
            var input = document.getElementById('searchInput');
            var filter = input.value.toUpperCase();
            var table = document.getElementById('ordiniTable');
            var rows = table.getElementsByTagName('tr');

            for (var i = 0; i < rows.length; i++)
            {
                var usernameColumn = rows[i].getElementsByTagName('td')[2];
                if (usernameColumn)
                {
                    var usernameValue = usernameColumn.textContent || usernameColumn.innerText;
                    if (usernameValue.toUpperCase().indexOf(filter) > -1)
                    {
                        rows[i].style.display = '';
                    }
                    else
                    {
                        rows[i].style.display = 'none';
                    }
                }
            }
        }
    </script>

</body>
</html>
