package controller.admin;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.Part;
import model.*;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.Properties;

    /*librerie per l'inoltro delle email*/
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.internet.*;

@WebServlet(name="inserisci-servlet-admin", value="/inserisci-servlet-admin")
@MultipartConfig
public class InserisciServletAdmin extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pageName = request.getParameter("pageName");

            /*si vuole inserire una nuova email nella lista delle newsletter*/
        if (pageName.equals("newsletter"))
        {
            String email = request.getParameter("email");

            NewsletterDAO newsletterDAO = new NewsletterDAO();
            String result = newsletterDAO.inserisciNuovo(email);

            if(result.equals("2"))
            {
                EmailSender emailSender = new EmailSender();
                emailSender.emailDiBenveutoSingolo(email, request);
            }

            request.setAttribute("message", result);
        }

            /*si vuole inviare una newsletter a tutti*/
        else if (pageName.equals("newsletterInoltrata"))
        {
            String descrizione = request.getParameter("descrizione");
            String titolo = request.getParameter("titolo");
            Part filePart = request.getPart("img");

                //memorizzazione immagine
            GestioneImmagini gestioneImmagini = new GestioneImmagini();
            String fileName = gestioneImmagini.memorizzazioneImmagine(filePart, request);

                //inserimento della newsletter appena creata nella tabella newsletter_inoltrata
            NewsletterInoltrataDAO newsletterInoltrataDAO = new NewsletterInoltrataDAO();
            String result = newsletterInoltrataDAO.inserisciNuovo(titolo, fileName, descrizione);

                /*invio della newsletter a tutte le email presenti nella tabella newsletter*/
            if(result.equals("2"))
            {
                EmailSender emailSender = new EmailSender();
                emailSender.inviaEmailATutti(titolo, fileName, descrizione, request);
            }

            request.setAttribute("message", result);
        }

        RequestDispatcher requestDispatcher = request.getRequestDispatcher("visualizza-servlet-admin?pageName=" + pageName);
        requestDispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
