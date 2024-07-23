<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per il cambio password degli admin>
    <title>Cambio password Admin</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/cambioPasswordAdmin.css" type="text/css">
</head>
<body>

<div class="main-container">
    <div class="main">

        <div class="titolo">CAMBIO PASSWORD</div>

        <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
        <!-- form nascosto -->
        <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
            <input type="hidden" name="pageName" value="editProfile">
        </form>

        <div class="contenitore-modifica-inserimento">
            <form action="modifica-servlet-admin" id="form" method="post">
                <input type="hidden" name="pageName" value="cambioPasswordAdmin">

                <label>VECCHIA PASSWORD</label>
                <span id="vecchia-pass-feedback"></span>
                <input type="password" name="vecchia-pass" id="vecchia-pass" required>

                <label>NUOVA PASSWORD</label>
                <div class="info">
                    (1 carattere maiuscolo, uno minuscolo, un numero e un carattere speciale tra i seguenti: !?@_.,;:%$=' )
                </div>
                <input type="password" name="nuova-pass" id="nuova-pass" pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[!?@_.,;:%$=']).{8,}" title="Di lunghezza minima pari a 8, deve contenere una lettera maiuscola, minuscola, un numero e un carattere speciale tra  !?@_.,;:%$='" required>

                <label>RIPETI NUOVA PASSWORD</label>
                <span id="nuova-pass-feedback"></span>
                <input type="password" name="nuova-pass2" id="nuova-pass2" pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[!?@_.,;:%$=']).{8,}" title="Di lunghezza minima pari a 8, deve contenere una lettera maiuscola, minuscola, un numero e un carattere speciale tra  !?@_.,;:%$='" required>

                <input type="submit" value="CONFERMA">
            </form>
        </div>

    </div>
</div>

<script>
    function tornaIndietro(){
        document.getElementById('tornaIndietro').submit();
    }
</script>

<!-- include CryptoJS -->
<script src="https://cdnjs.cloudflare.com/ajax/libs/crypto-js/4.1.1/crypto-js.min.js"></script>

<script>
        /*controllo vecchia password*/
    document.getElementById('vecchia-pass').addEventListener('input', function() {
        var password = this.value.trim();
        var feedbackIcon = document.getElementById('vecchia-pass-feedback');

        if (password === '') {
            feedbackIcon.style.display = 'none'; // Nasconde l'icona quando il campo è vuoto
        } else {
            feedbackIcon.style.display = 'block'; // Mostra l'icona quando il campo non è vuoto
            // Calcola l'hash SHA1 della password inserita
            var sha1Password = CryptoJS.SHA1(password).toString(CryptoJS.enc.Hex);

            // Confronta con l'hash SHA1 della password memorizzata
            var storedHash = '${pass}'; // Sostituisci con l'hash memorizzato nel database

            if (sha1Password === storedHash) {
                feedbackIcon.innerHTML = '<div class="feedback-icon icon-correct"></div>';
            } else {
                feedbackIcon.innerHTML = '<div class="feedback-icon icon-incorrect"></div>';
            }
        }
    });

    document.getElementById('nuova-pass').addEventListener('input', checkPasswordMatch);
    document.getElementById('nuova-pass2').addEventListener('input', checkPasswordMatch);

        /*controllo delle due nuove password*/
    function checkPasswordMatch() {
        var newPassword = document.getElementById('nuova-pass').value.trim();
        var repeatPassword = document.getElementById('nuova-pass2').value.trim();
        var feedbackIcon = document.getElementById('nuova-pass-feedback');
        if (newPassword === '' || repeatPassword === '') {
            feedbackIcon.style.display = 'none'; // Nasconde l'icona quando i campi sono vuoti
        } else {
            feedbackIcon.style.display = 'block'; // Mostra l'icona quando i campi non sono vuoti
            if (newPassword === repeatPassword) {
                feedbackIcon.innerHTML = '<div class="feedback-icon icon-correct"></div>';
            } else {
                feedbackIcon.innerHTML = '<div class="feedback-icon icon-incorrect"></div>';
            }
        }
    }

    document.getElementById('form').addEventListener('submit', function(event) {
        var oldPassword = document.getElementById('vecchia-pass').value.trim();
        var sha1OldPassword = CryptoJS.SHA1(oldPassword).toString(CryptoJS.enc.Hex);
        var storedHash = '${pass}'; // Sostituisci con l'hash memorizzato nel database

        var newPassword = document.getElementById('nuova-pass').value.trim();
        var repeatPassword = document.getElementById('nuova-pass2').value.trim();

        if (sha1OldPassword !== storedHash) {
            alert('La vecchia password non è corretta.');
            event.preventDefault();
            return false;
        }

        if (newPassword !== repeatPassword) {
            alert('Le nuove password non coincidono.');
            event.preventDefault();
            return false;
        }

        if (!document.getElementById('nuova-pass').checkValidity() || !document.getElementById('nuova-pass2').checkValidity()) {
            alert('La nuova password non soddisfa i requisiti.');
            event.preventDefault();
            return false;
        }

        if (!confirm("E' tutto corretto. Confermi di voler cambiare password?")) {
            event.preventDefault();
            return false;
        }

        return true; // Permette l'invio del form se tutte le condizioni sono soddisfatte
    });
</script>

</body>
</html>
