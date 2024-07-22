<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 24/05/2024
  Time: 12:10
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

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina mostra la lista di tutte le newsletter che sono state inoltrate">
    <title>Gestione Newsletter</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/newsletterInoltrata.css" type="text/css">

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

            <div class="sbagliato">Errore nell'invio della newsletter</div>

            <%
                    }
                    else if(message.equals("2"))
                    {
            %>

            <div class="corretto">Newsletter inviata con successo</div>

            <%
                    }
                    else if(message.equals("3"))
                    {
            %>

            <div class="sbagliato">Errore nell'eliminazione</div>

            <%
                    }
                    else if(message.equals("4"))
                    {
            %>

            <div class="corretto">Eliminazione avvenuta con successo</div>

            <%
                    }
                }
            %>

            <div class="titolo">NEWSLETTER INVIATE AGLI UTENTI</div>

            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
            <!-- form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="newsletter">
            </form>

            <div class="inserimento">
                <form action="visualizza-servlet-admin?pageName=creazioneNewsletter" method="post">
                    <input type="hidden">
                    <input type="submit" value="Crea nuova newsletter">
                </form>
            </div>

            <!----------------------------------------------------------------------------->

            <table>
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Titolo</th>
                    <th align="left">Immagine</th>
                    <th align="left">Descrizione</th>
                    <th align="left">Data Registrazione</th>
                    <th align="center">Azione</th>
                </tr>
                <c:forEach var="news" items="${listaNewsletterInoltrate}">
                    <tr>
                        <td>${news.ID}</td>
                        <td>${news.titolo}</td>
                        <td style="text-align: center"><a href="${pageContext.request.contextPath}/img/newsletter/${news.img}" target="_blank"><img class="imgInterna" src="${pageContext.request.contextPath}/img/newsletter/${news.img}"></a></td>
                        <td>${news.descrizione}</td>
                        <td>${news.data_Registrazione}</td>

                        <form action="elimina-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${news.ID}">
                                <input type="hidden" name="pageName" value="newsletterInoltrata">
                                <input class="bottone" type="submit" value="Elimina">
                            </td>
                        </form>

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

