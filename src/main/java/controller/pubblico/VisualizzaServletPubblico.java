package controller.pubblico;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.*;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

@WebServlet(name="visualizza-servlet-pubblico", value="/visualizza-servlet-pubblico")
public class VisualizzaServletPubblico extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String pageName = request.getParameter("pageName");

        if(pageName.equals("verifica"))
        {
            HttpSession session = request.getSession();

            String email = request.getParameter("email");

            NewsletterDAO dao = new NewsletterDAO();

            if (dao.controllaEmail(email))
            {
                pageName = "emailgiautilizzata";
                request.setAttribute("title", "pagina notifica email già utilizzata");
            }
            else
            {
                String otp = GeneratoreOTP.generaOTP();

                session.setAttribute("otp", otp);
                session.setAttribute("email", email);

                EmailSender emailSender = new EmailSender();
                emailSender.InviaOtpEmail(email, otp, request);

                request.setAttribute("title", "verifica email registrazione");
            }
        }
        else if (pageName.equals("verificaOTP"))
        {
            HttpSession session = request.getSession();
            String expectedOtp = (String) session.getAttribute("otp");
            String email = (String) session.getAttribute("email");
            String otpUtente = request.getParameter("otp");

            if(session.getAttribute("data")!=null)
            {
                if (expectedOtp != null && expectedOtp.equals(otpUtente))
                {
                    String nome = (String) session.getAttribute("nome");
                    String cognome = (String) session.getAttribute("cognome");
                    String sesso = (String) session.getAttribute("sesso");
                    String username = (String) session.getAttribute("username");
                    String password = (String) session.getAttribute("password");

                    String data = (String) session.getAttribute("data");
                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

                    try
                    {
                        Date date = formatter.parse(data);
                        UtenteDAO utenteDAO3 = new UtenteDAO();
                        String result = utenteDAO3.inserisciNuovo(nome, cognome, sesso, email, username, password, date);

                        pageName = "login";
                        request.setAttribute("message", result);
                        request.setAttribute("title", "login");
                    }
                    catch (ParseException e)
                    {
                        e.printStackTrace();
                    }
                }
                else
                {
                    pageName = "login";
                    request.setAttribute("message", "5");
                    request.setAttribute("title", "verifica email registrazione");
                }

                session.removeAttribute("email");
                session.removeAttribute("nome");
                session.removeAttribute("cognome");
                session.removeAttribute("sesso");
                session.removeAttribute("username");
                session.removeAttribute("password");
                session.removeAttribute("data");
            }
            else
            {
                if (expectedOtp != null && expectedOtp.equals(otpUtente))
                {
                    NewsletterDAO emailDAO = new NewsletterDAO();
                    emailDAO.inserisciNuovo(email);

                    EmailSender emailSender = new EmailSender();
                    emailSender.emailDiBenveutoSingolo(email, request);

                    pageName = "verificaRiuscita";
                    request.setAttribute("title", "verifica riuscita");
                }
                else
                {
                    pageName = "verificaFallita";
                    request.setAttribute("title", "verifica fallita");
                }

                // Rimozione degli attributi dalla sessione
                session.removeAttribute("otp");
                session.removeAttribute("email");
            }
        }
        else if (pageName.equals("home"))
        {
            HttpSession session = request.getSession();
            String email = (String) session.getAttribute("email");

            if(email !=null)
            {
                // Rimozione degli attributi dalla sessione
                session.removeAttribute("otp");
                session.removeAttribute("email");
            }

            request.setAttribute("title", "Homepage");
        }
        else if (pageName.equals("invioContatto"))
        {
            String nome = request.getParameter("nome");
            String cognome = request.getParameter("cognome");
            String email = request.getParameter("email");
            String oggetto = request.getParameter("oggetto");
            String testo = request.getParameter("testo");

            EmailSender emailSender = new EmailSender();
            emailSender.inviaEmailContatto(nome, cognome, email, oggetto, testo);

            request.setAttribute("title", "Invio contatto");
        }
        else if (pageName.equals("login"))
        {
            String error = request.getParameter("error");

            if(error!=null)
            {
                request.setAttribute("error", error);
            }

            request.setAttribute("title", "Login");
        }
        else if (pageName.equals("registrazioneEffettuata"))
        {
            String email = request.getParameter("email");
            UtenteDAO utenteDAO = new UtenteDAO();

            if(!utenteDAO.controllaEmail(email))
            {
                String username = request.getParameter("username");
                UtenteDAO utenteDAO2 = new UtenteDAO();

                if(!utenteDAO2.controllaUsername(username))
                {
                    String nome = request.getParameter("nome");
                    String cognome = request.getParameter("cognome");
                    String sesso = request.getParameter("sesso");
                    String password = request.getParameter("password");
                    String data = request.getParameter("data");

                    HttpSession session = request.getSession();

                    String otp = GeneratoreOTP.generaOTP();
                    session.setAttribute("otp", otp);

                    session.setAttribute("nome", nome);
                    session.setAttribute("cognome", cognome);
                    session.setAttribute("username", username);
                    session.setAttribute("email", email);
                    session.setAttribute("sesso", sesso);
                    session.setAttribute("password", password);
                    session.setAttribute("data", data);

                    EmailSender emailSender = new EmailSender();
                    emailSender.InviaOtpEmail(email, otp, request);

                    pageName = "verifica";
                    request.setAttribute("title", "Verifica");
                }
                else
                {
                    pageName = "registrazione";
                    request.setAttribute("message", "2");
                    request.setAttribute("title", "Registrazione");
                }
            }
            else
            {
                pageName = "registrazione";
                request.setAttribute("message", "1");
                request.setAttribute("title", "Registrazione");
            }
        }
        else if (pageName.equals("habitat"))
        {
            HabitatDAO habitatDAO = new HabitatDAO();
            List<Habitat> listaHabitat = habitatDAO.visualizzaTutto();

            request.setAttribute("listaHabitat", listaHabitat);
            request.setAttribute("title", "Habitat");
        }
        else if (pageName.equals("animale"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));
            AnimaleDAO animaleDAO = new AnimaleDAO();
            List<Animale> listaAnimali = animaleDAO.visualizzaAnimaliHabitat(ID);

            request.setAttribute("listaAnimali", listaAnimali);
            request.setAttribute("title", "Animali");
        }
        else if (pageName.equals("shop"))
        {
            String parametro = request.getParameter("quantita");

            if(parametro!=null)
            {
                int quant = Integer.parseInt(request.getParameter("quantita"));
                int IDb = Integer.parseInt(request.getParameter("id"));

                HttpSession session = request.getSession();

                if(session!=null && session.getAttribute("ID")!=null && session.getAttribute("ruolo").equals("utente"))
                {
                    int IDu = (Integer) session.getAttribute("ID");

                    CarrelloDAO carrelloDAO = new CarrelloDAO();
                    Carrello carrello = carrelloDAO.visualizzaTutto(IDu);

                    DettagliCarrelloDAO dettagliCarrelloDAO = new DettagliCarrelloDAO();
                    dettagliCarrelloDAO.aggiungiDettaglio(IDb, carrello.getID(), quant);

                    carrelloDAO.modificaDataUltimoAccesso(IDu);

                    carrelloDAO.chiudiConnessione();
                }
                else
                {
                    // L'utente non è loggato, memorizza i dettagli del carrello in sessione
                    List<DettagliCarrello> carrelloSessione = (List<DettagliCarrello>) session.getAttribute("carrelloSessione");

                    if (carrelloSessione == null)
                    {
                        carrelloSessione = new ArrayList<>();
                    }

                    boolean itemExists = false;

                    for (DettagliCarrello dettaglio : carrelloSessione)
                    {
                        if (dettaglio.getIDbiglietto() == IDb)
                        {
                            // Se il prodotto esiste già nel carrello, aggiorna la quantità
                            dettaglio.setQuantita(dettaglio.getQuantita() + quant);
                            itemExists = true;
                            break;
                        }
                    }

                    if (!itemExists)
                    {
                        BigliettoDAO bigliettoDAO = new BigliettoDAO();
                        Biglietto biglietto = bigliettoDAO.cercaBiglietto(IDb);

                        // Se il prodotto non esiste nel carrello, aggiungilo
                        carrelloSessione.add(new DettagliCarrello(biglietto.getTariffa()*quant, quant, biglietto.getID(), biglietto.getTipo()));
                    }

                    session.setAttribute("carrelloSessione", carrelloSessione);
                }

                request.setAttribute("message", "1");
                request.setAttribute("title", "Shop");
            }
        }
        else if (pageName.equals("carrello"))
        {
            HttpSession session = request.getSession();

            if(session!=null && session.getAttribute("ID")!=null && session.getAttribute("ruolo").equals("utente"))
            {
                int IDu = (Integer) session.getAttribute("ID");

                CarrelloDAO carrelloDAO = new CarrelloDAO();
                Carrello carrello = carrelloDAO.visualizzaTutto(IDu);

                DettagliCarrelloDAO dettagliCarrelloDAO = new DettagliCarrelloDAO();
                List<DettagliCarrello> dettagliCarrelloList = dettagliCarrelloDAO.visualizzaTutto(carrello.getID());

                request.setAttribute("dettagli", dettagliCarrelloList);
                request.setAttribute("carrello", carrello);

                carrelloDAO.chiudiConnessione();
            }
            else
            {
                request.setAttribute("carrelloSessione", (List<DettagliCarrello>) session.getAttribute("carrelloSessione"));
            }

            request.setAttribute("title", "Carrello");
        }
        else if (pageName.equals("acquista"))
        {
            HttpSession session = request.getSession();

            if(session!=null && session.getAttribute("ID")!=null && session.getAttribute("ruolo").equals("utente"))
            {
                int IDu = (Integer) session.getAttribute("ID");

                CarrelloDAO carrelloDAO = new CarrelloDAO();
                Carrello carrello = carrelloDAO.visualizzaTutto(IDu);
                carrelloDAO.modificaDataUltimoAccesso(IDu);

                OrdineDAO ordineDAO = new OrdineDAO();
                String result = ordineDAO.effettuaOrdine(carrello.getID());

                request.setAttribute("message", result);

                carrelloDAO.chiudiConnessione();

                pageName = "carrello";
                request.setAttribute("title", "Carrello");
            }
            else
            {
                pageName = "login";
                request.setAttribute("title", "Login");
            }
        }
        else if (pageName.equals("rimuoviDettaglioCarrello"))
        {
            int IDd = Integer.parseInt(request.getParameter("ID"));

            HttpSession session = request.getSession();

            if(session != null && session.getAttribute("ID") != null && session.getAttribute("ruolo").equals("utente"))
            {
                    /*Utente loggato, elimina dal database*/
                DettagliCarrelloDAO dettagliCarrelloDAO = new DettagliCarrelloDAO();
                dettagliCarrelloDAO.eliminaDettaglio(IDd);

                CarrelloDAO carrelloDAO = new CarrelloDAO();

                int IDu = (Integer) session.getAttribute("ID");
                Carrello carrello = carrelloDAO.visualizzaTutto(IDu);
                carrelloDAO.modificaDataUltimoAccesso(IDu);
                carrelloDAO.chiudiConnessione();

                DettagliCarrelloDAO dettagliCarrelloDAO2 = new DettagliCarrelloDAO();
                List<DettagliCarrello> dettagliCarrelloList = dettagliCarrelloDAO2.visualizzaTutto(carrello.getID());

                request.setAttribute("dettagli", dettagliCarrelloList);
                request.setAttribute("carrello", carrello);
            }
            else
            {
                    //Utente non loggato, elimina dalla sessione
                List<DettagliCarrello> carrelloSessione = (List<DettagliCarrello>) session.getAttribute("carrelloSessione");

                if (carrelloSessione != null)
                {
                    for (Iterator<DettagliCarrello> iterator = carrelloSessione.iterator(); iterator.hasNext();)
                    {
                        DettagliCarrello dettaglio = iterator.next();

                        if (dettaglio.getID() == IDd)
                        {
                                iterator.remove();
                                break;
                        }
                    }

                    session.setAttribute("carrelloSessione", carrelloSessione);

                    request.setAttribute("carrelloSessione", carrelloSessione);

                }
            }

            pageName = "carrello";
            request.setAttribute("title", "Carrello");
        }
        else if (pageName.equals("modificaDettaglioCarrello"))
        {
            int IDd = Integer.parseInt(request.getParameter("IDd"));
            int quant = Integer.parseInt(request.getParameter("quantita"));

            HttpSession session = request.getSession();

            if(session != null && session.getAttribute("ID") != null && session.getAttribute("ruolo").equals("utente"))
            {
                DettagliCarrelloDAO dettagliCarrelloDAO = new DettagliCarrelloDAO();
                dettagliCarrelloDAO.modificaDettaglio(IDd, quant);

                CarrelloDAO carrelloDAO = new CarrelloDAO();

                int IDu = (Integer) session.getAttribute("ID");
                Carrello carrello = carrelloDAO.visualizzaTutto(IDu);
                carrelloDAO.modificaDataUltimoAccesso(IDu);
                carrelloDAO.chiudiConnessione();

                DettagliCarrelloDAO dettagliCarrelloDAO2 = new DettagliCarrelloDAO();
                List<DettagliCarrello> dettagliCarrelloList = dettagliCarrelloDAO2.visualizzaTutto(carrello.getID());

                request.setAttribute("dettagli", dettagliCarrelloList);
                request.setAttribute("carrello", carrello);
            }
            else
            {
                //Utente non loggato, elimina dalla sessione
                List<DettagliCarrello> carrelloSessione = (List<DettagliCarrello>) session.getAttribute("carrelloSessione");

                if (carrelloSessione != null)
                {
                    for (Iterator<DettagliCarrello> iterator = carrelloSessione.iterator(); iterator.hasNext();)
                    {
                        DettagliCarrello dettaglio = iterator.next();

                        if (dettaglio.getID() == IDd)
                        {
                            dettaglio.setQuantita(quant);
                            break;
                        }
                    }

                    session.setAttribute("carrelloSessione", carrelloSessione);
                    request.setAttribute("carrelloSessione", carrelloSessione);
                }
            }

            pageName = "carrello";
            request.setAttribute("title", "Carrello");
        }
        else if (pageName.equals("chiSiamo"))
        {
            request.setAttribute("title", "Chi siamo");
        }
        else if (pageName.equals("contattaci"))
        {
            request.setAttribute("title", "Contattaci");
        }
        else if (pageName.equals("tariffe"))
        {
            request.setAttribute("title", "Tariffe");
        }

        RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.jsp?pageName=" + pageName);
        requestDispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }
}
