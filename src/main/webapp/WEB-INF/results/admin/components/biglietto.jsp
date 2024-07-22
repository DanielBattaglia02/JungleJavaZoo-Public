<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 21/05/2024
  Time: 23:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per la gestione dei biglietti da parte degli admin, con possibilità di aggiungere, modificare ed eliminare i biglietti dal sito">
    <title>Gestione biglietti</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/biglietto.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <%
                if(message!=null)
                {
                    if(message.equals("1"))
                    {
            %>

            <div class="corretto">Eliminazione avvenuta con successo</div>

            <%
                    }
                    else if(message.equals("2"))
                    {
            %>

            <div class="sbagliato">Errore nell'eliminazione</div>

            <%
                    }
                    else if(message.equals("3"))
                    {
            %>

            <div class="sbagliato">Impossibile, biglietto presente in altre tabelle</div>

            <%
                    }
                    else if(message.equals("4"))
                    {
            %>

            <div class="corretto">Modifica avvenuta con successo</div>

            <%
                    }
                    else if(message.equals("5"))
                    {
            %>

            <div class="sbagliato">Errore nella modifica</div>

            <%
                    }
                    else if(message.equals("6"))
                    {
            %>

            <div class="corretto">Inserimento avvenuto con successo</div>

            <%
                    }
                    else if(message.equals("7"))
                    {
            %>

            <div class="sbagliato">Errore nell'inserimento</div>

            <%
                    }
                }
            %>

            <div class="titolo">GESTIONE BIGLIETTI</div>

            <div class="inserimento">
                <form action="inserisci-servlet-admin" method="post">
                    <input type="hidden" name="pageName" value="inserisciBiglietto">
                    <input type="submit" value="Inserisci nuovo biglietto">
                </form>
            </div>

            <table>
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Tariffa</th>
                    <th align="left">Tipo</th>
                    <th align="left">Note</th>
                    <th align="left">Data Registrazione</th>
                    <th colspan="2" align="center">Azioni</th>
                </tr>
                <c:forEach var="biglietto" items="${listaBiglietti}">
                    <tr>
                        <td>${biglietto.ID}</td>
                        <td>${biglietto.tariffa}</td>
                        <td>${biglietto.tipo}</td>
                        <td>${biglietto.note}</td>
                        <td>${biglietto.data_Registrazione}</td>

                        <form action="visualizza-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${biglietto.ID}">
                                <input type="hidden" name="pageName" value="modificaBiglietto">
                                <input class="bottone" type="submit" value="Modifica">
                            </td>
                        </form>

                        <form action="elimina-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${biglietto.ID}">
                                <input type="hidden" name="pageName" value="biglietto">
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
