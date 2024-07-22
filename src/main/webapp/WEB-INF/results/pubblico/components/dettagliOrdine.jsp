<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%
    int IDo = (Integer) request.getAttribute("IDordine");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina permette all'utente di visualizzare i dettagli del proprio ordine">
    <title>Dettagli ordine</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/dettagliOrdine.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

<h1 align="center">DETTAGLI ORDINE</h1>

    <div align="center">
        <form action="visualizza-loggato" method="post">
            <input type="hidden" name="pageName" value="cronologiaOrdini">
            <input class="bottone-cont" type="submit" value="Raggiungi cronologia ordini">
        </form>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>Costo totale</th>
            <th>Quantita</th>
            <th>Costo singolo</th>
            <th>Tipo biglietto</th>
            <th>Registrazione</th>
        </tr>
        <c:forEach var="dettaglio" items="${listaDettagli}">
            <tr>
                <td>${dettaglio.ID}</td>
                <td>${dettaglio.costo}</td>
                <td>${dettaglio.quantita}</td>
                <td>
                    <button type="button" class="bottone" onclick="calcolaCostoSingolo(${dettaglio.costo}, ${dettaglio.quantita})">Mostra</button>
                </td>
                <td>${dettaglio.tipo_Biglietto}</td>
                <td>${dettaglio.data_Registrazione}</td>
            </tr>
        </c:forEach>
    </table>

    <div align="center">
        <form action="PDF-servlet" method="post">
            <input type="hidden" name="pageName" value="scaricaPDF">
            <input type="hidden" name="IDo" value="<%= IDo %>">
            <input class="bottone-cont" type="submit" value="Scarica PDF">
        </form>
    </div>

    <script>
        function calcolaCostoSingolo(costo, quantita)
        {
            var costoSingolo = costo / quantita;
            alert('Il costo singolo del biglietto è: ' + costoSingolo.toFixed(2));
        }
    </script>

</body>
</html>