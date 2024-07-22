<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per la gestione delle aree da parte degli admin, con possibilità di aggiungere, modificare ed eliminare aree dal sito">
    <title>Gestione aree</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/area.css" type="text/css">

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

            <div class="corretto">Eliminazione avvenuta con successo!</div>

            <%
                    }
                    else if(message.equals("1"))
                    {
            %>

            <div class="sbagliato">Errore nell'eliminazione!</div>

            <%
                    }
                    else if(message.equals("2"))
                    {
            %>

            <div class="corretto">Aggiornamento dell'area avvenuto con successo!</div>

            <%
                    }
                    else if(message.equals("3"))
                    {
            %>

            <div class="sbagliato">Errore nell'aggiornamento!</div>

            <%
                    }
                    else if(message.equals("4"))
                    {
            %>

            <div class="corretto">Inserimento dell'area avvenuto con successo!</div>

            <%
                    }
                    else if(message.equals("5"))
                    {
            %>

            <div class="sbagliato">Errore nell'inserimento!</div>

            <%
                    }
                }
            %>

            <div class="titolo">GESTIONE AREE</div>

            <div class="inserimento">
                <form action="visualizza-servlet-admin">
                    <input type="hidden" name="pageName" value="inserisciArea">
                    <input type="submit" value="Inserisci nuova area">
                </form>
            </div>

            <table>
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Nome</th>
                    <th align="left">Note</th>
                    <th align="left">Data Registrazione</th>
                    <th colspan="2" align="center">Azioni</th>
                </tr>
                <c:forEach var="area" items="${listaAree}">
                    <tr>
                        <td>${area.ID}</td>
                        <td>${area.nome}</td>
                        <td>${area.note}</td>
                        <td>${area.data_Registrazione}</td>

                        <form action="modifica-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${area.ID}">
                                <input type="hidden" name="pageName" value="modificaArea">
                                <input class="bottone" type="submit" value="Modifica">
                            </td>
                        </form>

                        <form action="elimina-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${area.ID}">
                                <input type="hidden" name="pageName" value="area">
                                <input class="bottone" type="submit" value="Elimina">
                            </td>
                        </form>

                    </tr>
                </c:forEach>
            </table>

        </div>
    </div>

</body>
</html>
