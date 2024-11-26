<%@ page import="model.DettagliCarrello" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Biglietto" %>
<%@ page import="com.google.gson.Gson" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    List<DettagliCarrello> dettagliCarrello = (List<DettagliCarrello>) request.getAttribute("dettagliCarrello");
    List<Biglietto> listaBiglietti = (List<Biglietto>) request.getAttribute("listaBiglietti");

        /*conversione in json per usare gli array di oggetti in js*/
    Gson gson = new Gson();
    String dettagliCarrelloJson = gson.toJson(dettagliCarrello);
    String listaBigliettiJson = gson.toJson(listaBiglietti);

    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html lang="it">
<html>
<head>

    <meta charset="UTF-8" name="description" content="Questa pagina serve per la gestione del carrello degli utenti da parte degli admin, con possibilità di aggiungere elementi al carrello, salvare delle note all'ordine ed effettuare l'ordine">
    <title>Gestione Carrello</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin/components/carrello.css" type="text/css">

</head>
<body>

    <div class="main-container">
        <div class="main">

            <%
                if(message!=null)
                {
                    if(message.equals("1"))
                    {
            %>

            <div class="corretto">Ordine effettuato con successo</div>

            <%
                    }
                    else if (message.equals("2"))
                    {
            %>

            <div class="sbagliato">Ordine non effettuato</div>

            <%
                    }
                }
            %>

            <div class="titolo">GESTIONE CARRELLO</div>

            <div class="titolo2" onclick="tornaIndietro()">TORNA INDIETRO</div>
            <!-- form nascosto -->
            <form action="visualizza-servlet-admin" method="post" id="tornaIndietro" style="display:none;">
                <input type="hidden" name="pageName" value="utenteRegistrato">
            </form>

            <div class="titolo3">USERNAME: ${carrello.username}</div>
            <div class="titolo3">NOME: ${carrello.nome_Utente}</div>
            <div class="titolo3">COGNOME: ${carrello.cognome_Utente}</div>

            <table class="carrello1">
                <tr>
                    <th>Costo</th>
                    <th>Registrazione</th>
                    <th>UltimoAccesso</th>
                </tr>
                <tr>
                    <td>${carrello.costo_Totale}&euro;</td>
                    <td>${carrello.data_Registrazione}</td>
                    <td>${carrello.data_Ultimo_Accesso}</td>
                </tr>
            </table>

            <table class="carrello2">
                <tr>
                    <th>Note carrello/ordine</th>
                    <th>Azione</th>
                </tr>
                <tr>
                    <form id="noteForm" method="post">
                        <td style="width: 500px;">
                            <textarea id="note" style="width: 100%; box-sizing: border-box;">${carrello.note}</textarea>
                        <td>
                            <input type="hidden" name="ID" value="${carrello.ID}">
                            <input class="bottone" type="submit" value="Salva">
                        </td>
                    </form>
                </tr>
            </table>

            <div id="prova" style="padding:0; margin: auto; width: 80%; color: green;">

            </div>

            <div class="inserimento">
                <form action="inserisci-servlet-admin" method="post" onsubmit="confirmSubmission(event)">
                    <input type="hidden" name="IDcarrello" value="${carrello.ID}">
                    <input type="hidden" name="pageName" value="effettuaOrdine">
                    <input type="submit" value="Effettua ordine">
                </form>
            </div>

            <table>
                <tr>
                    <th colspan="6" style="font-size: 25px; text-align: center;">Dettagli carrello</th>
                </tr>
                <tr>
                    <th>ID</th>
                    <th>Costo</th>
                    <th>Quantità</th>
                    <th>Tipo biglietto</th>
                    <th>Registrazione</th>
                    <th>UltimaModifica</th>
                </tr>
                <% for(int i=0; i<dettagliCarrello.size() ; i++){ %>
                    <tr>
                        <td><%= dettagliCarrello.get(i).getID() %></td>
                        <td><%= dettagliCarrello.get(i).getCosto() %>&euro;</td>
                        <td><%= dettagliCarrello.get(i).getQuantita() %></td>
                        <td><%= dettagliCarrello.get(i).getTipo_Biglietto() %></td>
                        <td><%= dettagliCarrello.get(i).getData_Registrazione() %></td>
                        <td><%= dettagliCarrello.get(i).getData_Ultima_Modifica() %></td>
                    </tr>
                <% } %>
            </table>

            <div class="container-biglietti">
                <div class="container-biglietti2" id="container-biglietti2" tabindex="0">

                    <% for(int i=0; i<listaBiglietti.size() ; i++){ %>
                        <div class="biglietto">
                            <div class="titolo">
                                <%= listaBiglietti.get(i).getTipo() %>
                                <%= listaBiglietti.get(i).getTariffa() %>&euro;
                            </div>
                            <div class="container-gestione-quantita">
                                <form style="display: inline-block" action="modifica-servlet-admin" method="post">
                                    <input type="hidden" name="IDcarrello" value="${carrello.ID}">
                                    <input type="hidden" name="pageName" value="aggiornaQuantitaCarrello">
                                    <input type="hidden" name="stato" value="negativo">
                                    <input type="hidden" name="IDbiglietto" value="<%= listaBiglietti.get(i).getID() %>">
                                    <input type="submit" value="-">
                                </form>
                                <input type="text" id="quantita-<%= listaBiglietti.get(i).getTipo() %>" readonly>
                                <form style="display: inline-block" action="modifica-servlet-admin" method="post">
                                    <input type="hidden" name="IDcarrello" value="${carrello.ID}">
                                    <input type="hidden" name="pageName" value="aggiornaQuantitaCarrello">
                                    <input type="hidden" name="stato" value="positivo">
                                    <input type="hidden" name="IDbiglietto" value="<%= listaBiglietti.get(i).getID() %>">
                                    <input type="submit" value="+">
                                </form>
                            </div>
                        </div>
                    <% } %>

                </div>
            </div>

        </div>
    </div>

    <script>
        function tornaIndietro(){
            document.getElementById('tornaIndietro').submit();
        }
    </script>

    <script>
        var dettagliCarrello = <%= dettagliCarrelloJson %>;
        console.log("Dettagli Carrello:", dettagliCarrello.toString());

        var listaBiglietti = <%= listaBigliettiJson %>;
        console.log("Lista biglietti:", listaBiglietti.toString());

        if(dettagliCarrello.length === 0)
        {
            for (let i = 0; i < listaBiglietti.length; i++)
            {
                let input = document.getElementById("quantita-" + listaBiglietti[i].tipo);
                if (input)
                {
                    input.value = 0;
                }
            }
        }
        else
        {
            for (let i = 0; i < listaBiglietti.length; i++)
            {
                let biglietto = listaBiglietti[i];
                console.log("bigliettiTipo:", biglietto.tipo);
                for (let j = 0; j < dettagliCarrello.length; j++)
                {
                    let dettaglio = dettagliCarrello[j];
                    console.log("dettaglioTipo:", dettaglio.tipo_Biglietto);
                    if (biglietto.tipo === dettaglio.tipo_Biglietto)
                    {
                        let input = document.getElementById("quantita-" + biglietto.tipo);
                        if (input)
                        {
                            input.value = dettaglio.quantita;
                            break;  //non levarlo, altrimenti dettagli non funzionano
                        }
                    }
                    else
                    {
                        let input = document.getElementById("quantita-" + biglietto.tipo);
                        if (input)
                        {
                            input.value = 0;
                        }
                    }
                }
            }
        }
    </script>

    <%
        Boolean scrollToBottom = (Boolean) request.getAttribute("scroll");
    %>

    <script>
        window.onload = function()
        {
            <% if (scrollToBottom != null && scrollToBottom) { %>
            // Metti il focus sull'ultimo elemento
            document.getElementById('container-biglietti2').focus();
            <% } %>
        };
    </script>

    <div id style="padding:0; margin: auto; width: 80%; color: green;">

    </div>

    <script>
        document.getElementById('noteForm').addEventListener('submit', function(event)
        {
            event.preventDefault(); // Prevenire l'invio standard del modulo

            var xhr = new XMLHttpRequest();
            xhr.open('POST', 'chiamate-ajax', true);
            xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');

            xhr.onreadystatechange = function() {
                if (xhr.readyState === 4 && xhr.status === 200) {
                    // Gestisci la risposta
                    //alert('Note aggiornate con successo!');

                    let prova = document.getElementById('prova');
                    prova.style.color = 'green';
                    prova.innerHTML = "note aggiornate con successo";

                    window.setTimeout(function(){
                        let prova = document.getElementById('prova');
                        prova.style.display = "none";
                        }, 3000);
                }
            };

            var note = document.getElementById('note').value;
            var ID = document.querySelector('input[name="ID"]').value;
            var extraParam = 'note-carrello'; // Sostituisci con il valore che desideri inviare
            var params = 'note=' + encodeURIComponent(note) + '&IDcarrello=' + encodeURIComponent(ID) + '&extraParam=' + encodeURIComponent(extraParam);

            xhr.send(params);
        });
    </script>

    <script>
        function confirmSubmission(event)
        {
            if (dettagliCarrello.length === 0)
            {
                alert("Carrello vuoto!");
            }
            else
            {
                if (!confirm("Confermare ordine?"))
                {
                    event.preventDefault();
                }
            }
        }
    </script>

</body>
</html>