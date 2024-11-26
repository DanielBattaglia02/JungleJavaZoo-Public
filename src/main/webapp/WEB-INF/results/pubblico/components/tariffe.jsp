<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Biglietto" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>
    <meta charset="UTF-8" name="description" content="In questa pagina vengono visualizzate tutte le tariffe dei biglietti">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tariffe</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/tariffe.css" type="text/css">
</head>

<body>
    <div class="container">
        <h1>TARIFFE</h1>

        <table>
            <thead>
            <tr>
                <th>Biglietto</th>
                <th>Prezzo(euro)</th>
                <th>Dettagli</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="biglietto" items="${biglietti}">
                <tr>
                    <td>${biglietto.tipo}</td>
                    <td>${biglietto.tariffa}</td>
                    <td>${biglietto.note}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>

        <div class="note">
            <p>*Nota: I biglietti non saranno rimborsabili in seguito all'acquisto</p>
        </div>

        <div class="button-container">
            <button class="shopping-button" onclick="raggiungiShop()">Raggiungi lo store per l'acquisto dei biglietti</button>
        </div>

            <!-- form nascosto -->
        <form id="form-shop" action="visualizza-servlet-pubblico" method="post" style="display: none;">
            <input type="hidden" name="pageName" value="shop">
        </form>

    </div>

    <!-- script per collegare form a due div che fungono da bottono -->
    <script>
        function raggiungiShop()
        {
            document.getElementById('form-shop').submit();
        }
    </script>

</body>
</html>
