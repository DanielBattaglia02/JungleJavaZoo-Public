<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String headerPath = "/WEB-INF/results/pubblico/template/header.jsp";
    String footerPath = "/WEB-INF/results/pubblico/template/footer.jsp";

    String pageName = request.getParameter("pageName");

    if(pageName==null || pageName.isEmpty())
    {
        pageName = "/WEB-INF/results/pubblico/components/home.jsp";
    }
%>

<html>
<head>

    <title>Homepage</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/homepage.css" type="text/css">

</head>
<body>
        <!-- comprende loghi e navbar -->
    <jsp:include page="<%= headerPath %>" />

        <!-- comprende il main della pagina in cui si vuole navigare -->
    <jsp:include page="<%= pageName %>" />

        <!-- comprende newsletter, collegamento a pagine e documenti -->
    <jsp:include page="<%= footerPath %>" />

</body>
</html>
