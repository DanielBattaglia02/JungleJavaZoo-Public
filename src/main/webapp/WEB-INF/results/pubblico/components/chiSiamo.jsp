<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="descrtiption" content="In questa pagina ci sono informazioni riguardante i developer del sito">
    <title>Chi siamo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/chiSiamo.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>

    <div class="container">
        <div class="logo-uni">
            <img alt="Logo universita di provenienza dei founder del sito" src="${pageContext.request.contextPath}/img/chiSiamo/unisa.png" alt="logo università">
        </div>

        <div class="gallery">
            <div class="Daniel">
                <div class="image">
                    <img src="${pageContext.request.contextPath}/img/chiSiamo/Daniel.jpeg" alt="Foto Founder Daniel">
                    <div class="text-overlay1">Daniel Battaglia - 22 anni - studente al secondo anno della facoltà di informatica</div>
                </div>
            </div>

            <div class="Francesco">
                <div class="image">
                    <img src="${pageContext.request.contextPath}/img/chiSiamo/Francesco.jpeg" alt="Foto Founder Francesco">
                    <div class="text-overlay2">Francesco Vaiano - 20 anni - studente al secondo anno della facoltà di informatica</div>
                </div>
            </div>

            <div class="Mattia">
                <div class="image">
                    <img src="${pageContext.request.contextPath}/img/chiSiamo/Mattia.png" alt="Foto Founder Mattia">
                    <div class="text-overlay3">Mattia Sicignano - 21 anni - studente al secondo anno della facoltà di informatica</div>
                </div>
            </div>
        </div>
    </div>

</body>
</html>
