<%--
  Created by IntelliJ IDEA.
  User: 2joke
  Date: 18/06/2024
  Time: 14:33
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per verificare che l'email che si staregistrato sia corretta, tramite un codice OTP">
    <title>Verifica email newsletter</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pubblico/components/verifica.css" type="text/css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <script>
        function startTimer(duration, display)
        {
            var timer = duration;
            var intervalId = setInterval(function ()
            {
                var seconds = parseInt(timer % 60, 10);
                seconds = seconds < 10 ? "0" + seconds : seconds;

                display.textContent = seconds;

                if (--timer < 0)
                {
                    clearInterval(intervalId);
                    timer = 0;
                    alert("Il tempo per inserire il codice OTP è scaduto!");
                    document.getElementById("otpForm").submit();
                }
            }, 1000);
        }

        window.onload = function () {
            var seconds = 60,
                display = document.querySelector('#time');
            startTimer(seconds, display);
        };
    </script>

</head>
<body>

    <div class="container">
        <h2>Verifica Email</h2>
        <p>Abbiamo inviato un codice OTP al tuo indirizzo email. Inseriscilo qui per verificare la tua email.</p>
        <form id="otpForm" action="visualizza-servlet-pubblico" method="post">
            <input type="hidden" name="pageName" value="verificaOTP">
            <div class="form-group">
                <label for="otp">Codice OTP:</label>
                <input type="text" id="otp" name="otp" required>
            </div>
            <div class="form-group">
                <button type="submit">Verifica</button>
            </div>
        </form>
        <p class="timer">Tempo rimanente per inserire il codice: <span id="time">60</span> secondi.</p>
    </div>

</body>
</html>
