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
                // Rimozione degli attributi dalla sessione
                session.removeAttribute("otp");
                session.removeAttribute("email");

                pageName = "verificaFallita";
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

        RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.jsp?pageName=" + pageName);
        requestDispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }
}
