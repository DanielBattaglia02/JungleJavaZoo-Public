<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String headerPath = "/WEB-INF/results/pubblico/template/header.jsp";
    String footerPath = "/WEB-INF/results/pubblico/template/footer.jsp";

    String pageName = request.getParameter("pageName");
    String title = null;

    if(pageName==null || pageName.isEmpty())
    {
        pageName = "/WEB-INF/results/pubblico/components/home.jsp";
        title = "Homepage";
    }
    else
    {
        pageName = "/WEB-INF/results/pubblico/components/" + pageName +".jsp";
        title = request.getParameter("title");
    }

%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Il nostro sitoWeb">
    <title>${title}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/homepage.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>
<body>

<!-- comprende loghi e navbar -->
<jsp:include page="<%= headerPath %>" />

<div class="main-container">
    <div class="main">

        <!-- comprende il main della pagina in cui si vuole navigare -->
        <jsp:include page="<%= pageName %>" />

    </div>
</div>

<!-- comprende newsletter, collegamento a pagine e documenti -->
<jsp:include page="<%= footerPath %>" />

</body>
</html>
