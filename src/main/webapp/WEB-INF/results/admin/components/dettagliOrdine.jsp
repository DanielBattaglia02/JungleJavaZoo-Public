<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per visualizzare i dettagli degli ordini effettuati">
    <title>Dettagli ordine</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/dettagliOrdine.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">DETTAGLI ORDINE</div>

            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
            <!-- form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="ordine">
            </form>

            <table>
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Costo totale</th>
                    <th align="left">Quantita</th>
                    <th align="left">Costo singolo</th>
                    <th align="left">IDbiglietto</th>
                    <th align="left">Tipo biglietto</th>
                    <th align="left">Registrazione</th>
                </tr>
                <c:forEach var="dettaglio" items="${listaDettagliOrdine}">
                    <tr>
                        <td>${dettaglio.ID}</td>
                        <td>${dettaglio.costo}</td>
                        <td>${dettaglio.quantita}</td>
                        <td>
                            <button type="button" class="bottone" onclick="calcolaCostoSingolo(${dettaglio.costo}, ${dettaglio.quantita})">Mostra</button>
                        </td>
                        <td>${dettaglio.IDbiglietto}</td>
                        <td>${dettaglio.tipo_Biglietto}</td>
                        <td>${dettaglio.data_Registrazione}</td>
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

    <script>
        function calcolaCostoSingolo(costo, quantita)
        {
            var costoSingolo = costo / quantita;
            alert('Il costo singolo del biglietto è: ' + costoSingolo.toFixed(2));
        }
    </script>

</body>
</html>
