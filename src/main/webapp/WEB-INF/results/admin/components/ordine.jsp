<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina mostra la lista di tutti gli ordini effettuati dagli utenti">
    <title>Lista ordini</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/ordine.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">LISTA ORDINI</div>

            <div class="ricerca">
                <!-- Aggiungi l'input per la ricerca -->
                <input type="text" id="searchInput" onkeyup="searchOrdini()" placeholder="Cerca per nome...">
            </div>

            <table id="ordiniTable">
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Codice</th>
                    <th align="left">Costo totale</th>
                    <th align="left">Username</th>
                    <th align="left">Nome</th>
                    <th align="left">Cognome</th>
                    <th align="left">Note</th>
                    <th align="left">Data Registrazione</th>
                    <th colspan="1" align="center">Dettagli</th>
                    <th colspan="1" align="center">Usabile</th>
                </tr>
                <c:forEach var="ordine" items="${listaOrdini}">
                    <tr>
                        <td>${ordine.ID}</td>
                        <td>${ordine.codice}</td>
                        <td>${ordine.costo_Totale}</td>
                        <td>${ordine.username}</td>
                        <td>${ordine.nome_Utente}</td>
                        <td>${ordine.cognome_Utente}</td>
                        <td>${ordine.note}</td>
                        <td>${ordine.data_Registrazione}</td>

                        <form action="visualizza-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="pageName" value="dettagliOrdine">
                                <input type="hidden" name="IDordine" value="${ordine.ID}">
                                <input class="bottone" type="submit" value="Visualizza">
                            </td>
                        </form>

                        <form action="modifica-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="pageName" value="modificaUsabile">
                                <input type="hidden" name="IDordine" value="${ordine.ID}">
                                <input type="hidden" name="usabile" value="${ordine.usabile}">
                                <input class="bottone" type="submit" value="${ordine.usabile}" ${ordine.usabile == 'usato' ? 'disabled' : ''}>
                            </td>
                        </form>

                    </tr>
                </c:forEach>
            </table>

        </div>
    </div>

    <script>
        function searchOrdini()
        {
            var input = document.getElementById('searchInput');
            var filter = input.value.toUpperCase();
            var table = document.getElementById('ordiniTable');
            var rows = table.getElementsByTagName('tr');

            for (var i = 0; i < rows.length; i++)
            {
                var usernameColumn = rows[i].getElementsByTagName('td')[4];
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
