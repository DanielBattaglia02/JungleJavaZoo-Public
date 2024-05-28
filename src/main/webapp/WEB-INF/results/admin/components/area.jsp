<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 20/05/2024
  Time: 13:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>

    <title>Gestione aree</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/area.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <div class="titolo">GESTIONE AREE</div>

            <div class="inserimento">
                <form action="">
                    <input type="hidden">
                    <input type="submit" value="Inserisci nuova area">
                </form>
            </div>

            <table>
                <tr>
                    <th align="left">ID</th>
                    <th align="left">Nome</th>
                    <th align="left">Note</th>
                    <th align="left">Data Registrazione</th>
                    <th colspan="2" align="center">Azioni</th>
                </tr>
                <c:forEach var="area" items="${listaAree}">
                    <tr>
                        <td>${area.ID}</td>
                        <td>${area.nome}</td>
                        <td>${area.note}</td>
                        <td>${area.data_Registrazione}</td>

                        <form action="" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${area.ID}">
                                <input class="bottone" type="submit" value="Modifica">
                            </td>
                        </form>

                        <form action="" method="post">
                            <td>
                                <input type="hidden" name="ID" value="${area.ID}">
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
