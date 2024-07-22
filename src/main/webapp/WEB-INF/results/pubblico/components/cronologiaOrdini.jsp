<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="Questa pagina all'interno dell'area riservata permette all'utente loggato di visualizzare la cronologia dei suoi ordini">
    <title>Cronologia ordini</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/cronologiaOrdini.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

    <h1 align="center">CRONOLOGIA ORDINI</h1>

    <div align="center">
        <form action="visualizza-loggato" method="post">
            <input type="hidden" name="pageName" value="areaRiservata">
            <input class="bottone-cont" type="submit" value="Raggiungi la tua area riservata">
        </form>
    </div>

    <table>
        <th>Codice</th>
        <th>Costo totale</th>
        <th>Note</th>
        <th>Data</th>
        <th>Azione</th>
        <th>Stato</th>

        <c:forEach items="${listaOrdini}" var="ordine">
            <tr>
                <td>${ordine.codice}</td>
                <td>${ordine.costo_Totale}</td>
                <td>${ordine.note}</td>
                <td>${ordine.data_Registrazione}</td>
                <form action="visualizza-loggato" method="post">
                    <td>
                        <input type="hidden" name="pageName" value="dettagliOrdine">
                        <input type="hidden" name="ID" value="${ordine.ID}">
                        <input class="form-rimuovi" type="submit" value="Dettagli">
                    </td>
                </form>
                <td style="${ordine.usabile == 'usato' ? 'text-decoration: line-through;' : ''}">${ordine.usabile}</td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>

