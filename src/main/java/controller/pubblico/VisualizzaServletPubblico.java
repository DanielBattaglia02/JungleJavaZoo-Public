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
import java.util.Date;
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
            }
            else
            {
                String otp = GeneratoreOTP.generaOTP();

                session.setAttribute("otp", otp);
                session.setAttribute("email", email);

                EmailSender emailSender = new EmailSender();
                emailSender.InviaOtpEmail(email, otp, request);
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
                }
                else
                {
                    pageName = "verificaFallita";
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
        }
        else if (pageName.equals("login"))
        {
            String error = request.getParameter("error");

            if(error!=null)
            {
                request.setAttribute("error", error);
            }
        }
        else if (pageName.equals("areaPersonale"))
        {
            HttpSession session = request.getSession();

            if(session==null || session.getAttribute("ID")!=null)
            {
                pageName = "login";
            }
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
                }
                else
                {
                    pageName = "registrazione";
                    request.setAttribute("message", "2");
                }
            }
            else
            {
                pageName = "registrazione";
                request.setAttribute("message", "1");
            }
        }
        else if (pageName.equals("habitat"))
        {
            HabitatDAO habitatDAO = new HabitatDAO();
            List<Habitat> listaHabitat = habitatDAO.visualizzaTutto();

            request.setAttribute("listaHabitat", listaHabitat);
        }
        else if (pageName.equals("animale"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));
            AnimaleDAO animaleDAO = new AnimaleDAO();
            List<Animale> listaAnimali = animaleDAO.visualizzaAnimaliHabitat(ID);

            request.setAttribute("listaAnimali", listaAnimali);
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
