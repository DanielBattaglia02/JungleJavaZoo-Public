package model;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.internet.*;

/*Durante l'invio delle immagini, quest'utlime vengono viste come allegati e non solamente
come componente della pagina*/
public class EmailSender
{
    /*credenziali dell'email da cui si vuole inoltrare*/
    final String username = "jokerbatt37@gmail.com";
    final String password = "hwgp fvdk bglo ouxt";

    /*Invia newsletter a tutti le email presenti nel database*/
    public void inviaEmailATutti(String titolo, String fileName, String descrizione, HttpServletRequest request) throws UnsupportedEncodingException
    {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        /*verifica le credenziali di autenticazione dell'email mittente*/
        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        //lista delle email destinatarie
        NewsletterDAO newsletterDAO = new NewsletterDAO();
        List<String> listaEmail = newsletterDAO.visualizzaTutteEmail();

        try
        {
            for (String email : listaEmail)
            {
                // Creazione del messaggio email per ogni destinatario
                Message message = new MimeMessage(session);
                message.setFrom(new InternetAddress(username, "JungleJavaZoo")); // Mittente
                message.setRecipient(Message.RecipientType.TO, new InternetAddress(email)); // Destinatario
                message.setSubject(titolo); // Oggetto

                /*Leggi il contenuto del file CSS*/
                ServletContext servletContext = request.getServletContext();
                String cssPath = servletContext.getRealPath("/css/admin/components/newsletterStyle.css");
                String cssContent = new String(Files.readAllBytes(Paths.get(cssPath)));

                /*Allegare l'immagine del logo*/
                MimeBodyPart imagePart = new MimeBodyPart();
                String imagePath = servletContext.getRealPath("/img/aziendale/logo.png");
                DataSource fds = new FileDataSource(imagePath);
                imagePart.setDataHandler(new DataHandler(fds));
                imagePart.setFileName("Logo");
                imagePart.setHeader("Content-ID", "<image1>");

                /*Allegare l'immagine specifica*/
                MimeBodyPart imagePart2 = new MimeBodyPart();
                String imagePath2 = servletContext.getRealPath("/img/newsletter/" + fileName);
                DataSource fds2 = new FileDataSource(imagePath2);
                imagePart2.setDataHandler(new DataHandler(fds2));
                imagePart2.setFileName("Newsletter");
                imagePart2.setHeader("Content-ID", "<image2>");

                /*Creazione del corpo del messaggio in formato HTML con il CSS incorporato*/
                MimeBodyPart messageBodyPart = new MimeBodyPart();
                String htmlText = "<html><head><style>" + cssContent + "</style></head><body>" +
                        "<div class=\"main-container\">" +
                        "<img class=\"img1\" src=\"cid:image1\">" +
                        "<div class=\"main\">" +
                        "<h1>" + titolo + "</h1>" +
                        "<img class=\"img2\" src=\"cid:image2\">" +
                        "<p>" + descrizione + "</p>" +
                        "<hr>" +
                        "<form action=\"\" method=\"post\" target=\"_blank\">" +
                        "<input type=\"hidden\" name=\"email\" value=\"email\">" +
                        "<input type=\"submit\" value=\"Annulla iscrizione\">" +
                        "<form>" +
                        "</div>" +
                        "</div>" +
                        "</body></html>";

                messageBodyPart.setContent(htmlText, "text/html");

                /*assegnazione delle due immaggini e del testo html al corpo del messaggio*/
                Multipart multipart = new MimeMultipart();
                multipart.addBodyPart(messageBodyPart);
                multipart.addBodyPart(imagePart);
                multipart.addBodyPart(imagePart2);

                //Impostare il contenuto del messaggio
                message.setContent(multipart);

                //Inoltro dell'email per il destinatario corrente
                Transport.send(message);
            }
        }
        catch (IOException | MessagingException e)
        {
            throw new RuntimeException(e);
        }
    }

    public void emailDiBenveutoSingolo(String email, HttpServletRequest request)
    {
        String titolo = "Benveuto nella Community di JungleJavaZoo";
        String descrizione = "Grazie alla tua iscrizione avrai accesso a tutte le principali notizie del nostro zoo," +
                "che comprendono particolari eventi, scontistiche periodiche, news del giorno e molto altro." +
                "Ti auguriamo una buona navigazione.";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        /*verifica le credenziali di autenticazione dell'email mittente*/
        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try
        {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username, "JungleJavaZoo")); // Mittente
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(email)); // Destinatario
            message.setSubject("Benveuto nella nostra community"); // Oggetto

            /*Leggi il contenuto del file CSS*/
            ServletContext servletContext = request.getServletContext();
            String cssPath = servletContext.getRealPath("/css/admin/components/newsletterStyle.css");
            String cssContent = new String(Files.readAllBytes(Paths.get(cssPath)));

            /*Allegare l'immagine del logo*/
            MimeBodyPart imagePart = new MimeBodyPart();
            String imagePath = servletContext.getRealPath("/img/aziendale/logo.png");
            DataSource fds = new FileDataSource(imagePath);
            imagePart.setDataHandler(new DataHandler(fds));
            imagePart.setFileName("Logo");
            imagePart.setHeader("Content-ID", "<image1>");

            /*Allegare l'immagine specifica*/
            MimeBodyPart imagePart2 = new MimeBodyPart();
            String imagePath2 = servletContext.getRealPath("/img/aziendale/newsBenvenuto.jpg");
            DataSource fds2 = new FileDataSource(imagePath2);
            imagePart2.setDataHandler(new DataHandler(fds2));
            imagePart2.setFileName("Newsletter");
            imagePart2.setHeader("Content-ID", "<image2>");

            /*Creazione del corpo del messaggio in formato HTML con il CSS incorporato*/
            MimeBodyPart messageBodyPart = new MimeBodyPart();
            String htmlText = "<html><head><style>" + cssContent + "</style></head><body>" +
                    "<div class=\"main-container\">" +
                    "<img class=\"img1\" src=\"cid:image1\">" +
                    "<div class=\"main\">" +
                    "<h1>" + titolo + "</h1>" +
                    "<img class=\"img2\" src=\"cid:image2\">" +
                    "<p>" + descrizione + "</p>" +
                    "<hr>" +
                    "<form action=\"\" method=\"post\" target=\"_blank\">" +
                    "<input type=\"hidden\" name=\"email\" value=\"email\">" +
                    "<input type=\"submit\" value=\"Annulla iscrizione\">" +
                    "<form>" +
                    "</div>" +
                    "</div>" +
                    "</body></html>";

            messageBodyPart.setContent(htmlText, "text/html");

            /*assegnazione delle due immaggini e del testo html al corpo del messaggio*/
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);
            multipart.addBodyPart(imagePart);
            multipart.addBodyPart(imagePart2);

            //Impostare il contenuto del messaggio
            message.setContent(multipart);

            //Inoltro dell'email per il destinatario corrente
            Transport.send(message);
        }
        catch (IOException | MessagingException e)
        {
            throw new RuntimeException(e);
        }
    }


    public void InviaOtpEmail(String email, String otp, HttpServletRequest request)
    {
        String subject = "Il tuo codice OTP";
        String title = "Il tuo codice OTP";
        String description = "Il tuo codice OTP è: " + otp;

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try
        {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username, "JungleJavaZoo")); // Sender
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(email)); // Recipient
            message.setSubject(subject); // Subject

            /* Contenuto file css */
            ServletContext servletContext = request.getServletContext();
            String cssPath = servletContext.getRealPath("/css/admin/components/newsletterStyle.css");
            String cssContent = new String(Files.readAllBytes(Paths.get(cssPath)));

            /* Allegare il logo*/
            MimeBodyPart imagePart = new MimeBodyPart();
            String imagePath = servletContext.getRealPath("/img/aziendale/logo.png");
            DataSource fds = new FileDataSource(imagePath);
            imagePart.setDataHandler(new DataHandler(fds));
            imagePart.setFileName("Logo");
            imagePart.setHeader("Content-ID", "<image1>");

            /* Creazione del messaggio in HTML*/
            MimeBodyPart messageBodyPart = new MimeBodyPart();
            String htmlText = "<html><head><style>" + cssContent + "</style></head><body>" +
                    "<div class=\"main-container\">" +
                    "<img class=\"img1\" src=\"cid:image1\">" +
                    "<div class=\"main\">" +
                    "<h1>" + title + "</h1>" +
                    "<p>" + description + "</p>" +
                    "<hr>" +
                    "<a href=\"\">Unsubscribe</a>" +
                    "</div>" +
                    "</div>" +
                    "</body></html>";

            messageBodyPart.setContent(htmlText, "text/html");

            /* Assegnazione immagine e messaggio */
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);
            multipart.addBodyPart(imagePart);

            message.setContent(multipart);

            Transport.send(message);
        }
        catch (IOException | MessagingException e)
        {
            throw new RuntimeException(e);
        }
    }

    public void inviaEmailContatto(String nome, String cognome, String email, String oggetto, String testo)
    {
        List<String> destinatari = Arrays.asList("jokerbatt37@gmail.com", "francescovaiano04@gmail.com");

        String subject = "Nuovo richiesta informazione";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username)); // Mittente

            for (String to : destinatari) {
                message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            }

            message.setSubject(subject); // Oggetto

            // Corpo del messaggio
            String msgContent = "Nome: " + nome + "\nCognome: " + cognome + "\nEmail: " + email + "\nOggetto: " + oggetto + "\nMessaggio: " + testo;

            // Imposta il contenuto del messaggio
            message.setText(msgContent);

            // Invia l'email
            Transport.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

}