<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 21/05/2024
  Time: 17:34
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

    <meta charset="UTF-8" name="description" content="Questa pagina serve per la gestione delle newsletter da parte degli admin, permette di aggiungere e-mail, mostrare le newsletter già inoltrate in precedenza, eliminare delle registrazioni ed inviare nuove newsletter">
    <title>Gestione Newsletter</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/newsletter.css" type="text/css">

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

            <div class="sbagliato">Email già presente nel database</div>

            <%
                    }
                    else if(message.equals("1"))
                    {
            %>

            <div class="sbagliato">Errore nell'inserimento</div>

            <%
                    }
                    else if(message.equals("2"))
                    {
            %>

            <div class="corretto">Inserimento avvenuto con successo</div>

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

            <div class="titolo">GESTIONE NEWSLETTER</div>

            <div class="contenitore">
                <div class="inserimento">
                    <form action="visualizza-servlet-admin?pageName=inserisciNewsletter" method="post">
                        <input type="hidden">
                        <input type="submit" value="Aggiungi e-mail">
                    </form>
                </div>
                <div class="inserimento">
                    <form action="visualizza-servlet-admin?pageName=newsletterInoltrata" method="post">
                        <input type="hidden">
                        <input type="submit" value="Mostra Newsletter inoltrate">
                    </form>
                </div>
                <div class="inserimento">
                    <form action="visualizza-servlet-admin?pageName=creazioneNewsletter" method="post">
                        <input type="hidden">
                        <input type="submit" value="Crea nuova newsletter">
                    </form>
                </div>
            </div>

            <table>
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Email</th>
                    <th align="left">Data Registrazione</th>
                    <th align="center">Azione</th>
                </tr>
                <c:forEach var="news" items="${listaNewsletter}">
                    <tr>
                        <td>${news.ID}</td>
                        <td>${news.email}</td>
                        <td>${news.data_Registrazione}</td>

                        <form action="elimina-servlet-admin" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${news.ID}">
                                <input type="hidden" name="pageName" value="newsletter">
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
