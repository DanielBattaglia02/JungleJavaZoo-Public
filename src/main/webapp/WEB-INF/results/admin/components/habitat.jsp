<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per la gestione degli habitat da parte degli admin, con possibilità di aggiungere, modificare ed eliminare habitat dal sito">
    <title>Gestione habitat</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/habitat.css" type="text/css">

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

        <div class="corretto">Aggiornamento avvenuto con successo!</div>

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

        <div class="corretto">Inserimento avvenuto con successo!</div>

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

        <div class="titolo">GESTIONE HABITAT</div>

        <div class="inserimento">
            <form action="visualizza-servlet-admin" method="post">
                <input type="hidden" name="pageName" value="inserisciHabitat">
                <input type="submit" value="Inserisci nuovo habitat">
            </form>
        </div>

        <table>
            <tr>
                <th align="left">ID</th>
                <th align="center">Immagine</th>
                <th align="left">Nome</th>
                <th align="left">Descrizione</th>
                <th align="left">NumMaxAnimali</th>
                <th align="left">NumAnimaliPresenti</th>
                <th align="left">IDArea</th>
                <th align="left">NomeArea</th>
                <th align="left">IDSpecie</th>
                <th align="left">NomeSpecie</th>
                <th align="left">Note</th>
                <th align="left">Data Registrazione</th>
                <th colspan="2" align="center">Azioni</th>
            </tr>
            <c:forEach var="habitat" items="${listaHabitat}">
                <tr>
                    <td>${habitat.ID}</td>
                    <td align="center"><a href="${pageContext.request.contextPath}/img/habitatAnimali/${habitat.img}" target="_blank"><img class="imgInterna" src="${pageContext.request.contextPath}/img/habitatAnimali/${habitat.img}"></a></td>
                    <td>${habitat.nome}</td>
                    <td>${habitat.descrizione}</td>
                    <td>${habitat.numMaxAnimali}</td>
                    <td>${habitat.num_Animali}</td>
                    <td>${habitat.IDarea}</td>
                    <td>${habitat.nomeArea}</td>
                    <td>${habitat.IDspecie}</td>
                    <td>${habitat.nomeSpecie}</td>
                    <td>${habitat.note}</td>
                    <td>${habitat.data_Registrazione}</td>

                    <form action="visualizza-servlet-admin" method="post">
                        <td>
                            <input type="hidden" name="ID" value="${habitat.ID}">
                            <input type="hidden" name="pageName" value="modificaHabitat">
                            <input class="bottone" type="submit" value="Modifica">
                        </td>
                    </form>

                    <form action="elimina-servlet-admin" method="post">
                        <td>
                            <input type="hidden" name="ID" value="${habitat.ID}">
                            <input type="hidden" name="pageName" value="habitat">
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