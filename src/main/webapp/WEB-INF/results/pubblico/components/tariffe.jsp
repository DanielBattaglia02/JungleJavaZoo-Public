<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Biglietto" %>

<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tariffe</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/tariffe.css" type="text/css">
</head>
<body>
<div class="container">
    <h1 class="table-title">Tariffe</h1>
    <table>
        <thead>
        <tr>
            <th>Biglietto</th>
            <th>Tariffa</th>
            <th>Note</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="biglietto" items="${applicationScope.biglietti}" varStatus="loop">
            <tr>
                <td><span class="bold-orange-text"><c:out value="${biglietto.tipo}"/></span></td>
                <td><c:out value="${biglietto.tariffa}"/></td>
                <td><c:out value="${biglietto.note}"/></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    <div class="button-container">
        <button class="shopping-button" onclick="">Vai alla Pagina di Shopping</button>
    </div>
</div>
<div class="note">
    <p>*Nota: I biglietti saranno nominativi e non rimborsabili in seguito all'acquisto</p>
</div>
</body>
</html>
