<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa è la pagina di shop del sito, server per visualizzare e inserire i biglietti che si vogliono acquistare al carrello">
    <title>SHOP</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/shop.css" type="text/css">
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
        alert("Biglietto aggiunto al carrello");
    </script>

    <%
            }
        }
    %>

    <h1 align="center">BIGLIETTI ACQUISTABILI</h1>

    <div align="center">
        <form action="visualizza-servlet-pubblico" method="post">
            <input type="hidden" name="pageName" value="carrello">
            <input class="bottone-cont" type="submit" value="Visualizza carrello">
        </form>
    </div>

    <c:forEach items="${biglietti}" var="biglietto">
        <div class="biglietto-container">

            <div class="prima-parte"></div>

            <div class="seconda-parte">
                <h2>${biglietto.tipo}</h2>
                <p><strong>A chi e' rivolto:</strong> ${biglietto.note}</p>
                <p><strong>Tariffa:</strong> ${biglietto.tariffa}</p>

                <form action="visualizza-servlet-pubblico" method="post">
                    <input type="hidden" name="pageName" value="shop">
                    <input type="hidden" name="parametro" value="1">
                    <input type="hidden" name="id" value="${biglietto.ID}">
                    <label for="select"><strong>Quantita':</strong></label>
                    <select id="select" name="quantita">
                        <option value="1">1</option>
                        <option value="2">2</option>
                        <option value="3">3</option>
                        <option value="4">4</option>
                        <option value="5">5</option>
                        <option value="6">6</option>
                        <option value="7">7</option>
                        <option value="8">8</option>
                        <option value="9">9</option>
                        <option value="10">10</option>
                    </select>
                    <input class="bottone-cont" type="submit" value="Aggiungi al Carrello">
                </form>
            </div>

        </div>
    </c:forEach>

</body>
</html>
