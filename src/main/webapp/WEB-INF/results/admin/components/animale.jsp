<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per la gestione degli animali da parte degli admin, con possibilità di aggiungere, modificare ed eliminare animali dal sito">
    <title>Gestione animali</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/animale.css" type="text/css">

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

            <div class="titolo">GESTIONE ANIMALI</div>

            <div class="inserimento">
                <form action="visualizza-servlet-admin" method="post">
                    <input type="hidden" name="pageName" value="inserisciAnimale">
                    <input type="submit" value="Inserisci nuovo animale">
                </form>
            </div>

            <table>
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Immagine</th>
                    <th align="left">Nome</th>
                    <th align="left">Note</th>
                    <th align="left">IDSpecie</th>
                    <th align="left">NomeSpecie</th>
                    <th align="left">IDhabitat</th>
                    <th align="left">NomeHabitat</th>
                    <th align="left">Data Registrazione</th>
                    <th colspan="2" align="center">Azioni</th>
                </tr>
                <c:forEach var="animale" items="${listaAnimali}">
                    <tr>
                        <td>${animale.ID}</td>
                        <td style="text-align: center"><a href="${pageContext.request.contextPath}/img/animali/${animale.img}" target="_blank"><img class="imgInterna" src="${pageContext.request.contextPath}/img/animali/${animale.img}"></a></td>
                        <td>${animale.nome}</td>
                        <td>${animale.note}</td>
                        <td>${animale.IDspecie}</td>
                        <td>${animale.nomeSpecie}</td>
                        <td>${animale.IDhabitat}</td>
                        <td>${animale.nomeHabitat}</td>
                        <td>${animale.data_Registrazione}</td>

                        <form action="visualizza-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${animale.ID}">
                                <input type="hidden" name="pageName" value="modificaAnimale">
                                <input class="bottone" type="submit" value="Modifica">
                            </td>
                        </form>

                        <form action="elimina-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${animale.ID}">
                                <input type="hidden" name="pageName" value="animale">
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
