<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questo è il carrello del sito dove si possono acquistare i biglietti per la visita allo zoo">
    <title>CARRELLO</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/carrello.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <%
        if(message!=null)
        {
            if(message.equals("1"))
            {
    %>

    <script>
        alert("Ordine effettuato con successo");
    </script>

    <%
            }
            else if(message.equals("2"))
            {
    %>

    <script>
        alert("Ordine non effettuato! Carrello vuoto");
    </script>

    <%
            }
        }
    %>

    <h1 align="center">IL TUO CARRELLO (${carrello.costo_Totale})</h1>

    <div align="center">
        <form action="visualizza-servlet-pubblico" method="post">
            <input type="hidden" name="pageName" value="shop">
            <input class="bottone-cont" type="submit" value="Visualizza shop">
        </form>
    </div>

    <table>
        <th>Tipo</th>
        <th>Costo</th>
        <th>Quantità</th>
        <th>Azione</th>

        <%
            HttpSession session1 = request.getSession();

            if(session1!=null && session1.getAttribute("ruolo")!=null)
            {
                if(session1.getAttribute("ruolo").equals("utente"))
                {
        %>

            <c:forEach items="${dettagli}" var="dettaglio">
                <tr>
                    <td>${dettaglio.tipo_Biglietto}</td>
                    <td>${dettaglio.costo}</td>
                    <form action="visualizza-servlet-pubblico" method="post">
                        <td>
                            <input type="hidden" name="pageName" value="modificaDettaglioCarrello">
                            <input type="hidden" name="IDd" value="${dettaglio.ID}">
                            <input type="number" name="quantita" value="${dettaglio.quantita}" min="1">
                            <input type="submit" value="Aggiorna">
                        </td>
                    </form>
                    <form action="visualizza-servlet-pubblico" method="post">
                        <td>
                            <input type="hidden" name="pageName" value="rimuoviDettaglioCarrello">
                            <input type="hidden" name="ID" value="${dettaglio.ID}">
                            <input class="form-rimuovi" type="submit" value="Rimuovi">
                        </td>
                    </form>
                </tr>
            </c:forEach>

        <%
                }
            }
            else
            {
        %>

            <c:forEach items="${carrelloSessione}" var="dettaglio">
                <tr>
                    <td>${dettaglio.tipo_Biglietto}</td>
                    <td>${dettaglio.costo}</td>
                    <form action="visualizza-servlet-pubblico" method="post">
                        <td>
                            <input type="hidden" name="pageName" value="modificaDettaglioCarrello">
                            <input type="hidden" name="IDd" value="${dettaglio.ID}">
                            <input type="number" name="quantita" value="${dettaglio.quantita}" min="1">
                            <input type="submit" value="Aggiorna">
                        </td>
                    </form>
                    <form action="visualizza-servlet-pubblico" method="post">
                        <td>
                            <input type="hidden" name="pageName" value="rimuoviDettaglioCarrello">
                            <input type="hidden" name="ID" value="${dettaglio.ID}">
                            <input class="form-rimuovi" type="submit" value="Rimuovi">
                        </td>
                    </form>
                </tr>
            </c:forEach>

        <%
            }
        %>

    </table>

    <div class="note">
        <p>*I biglietti non saranno rimborsabili in seguito all'acquisto. Dopo aver effettuato l'ordine, è possibile scaricare i biglietti dalla propria area riservata.</p>
    </div>

    <div align="center">
        <form action="visualizza-servlet-pubblico" method="post">
            <input type="hidden" name="pageName" value="acquista">
            <input class="bottone-cont" type="submit" value="Completa acquisto">
        </form>
    </div>

</body>
</html>
