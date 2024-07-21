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
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

/*librerie per l'inoltro delle email*/
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.internet.*;

@WebServlet(name="modifica-servlet-admin", value="/modifica-servlet-admin")
@MultipartConfig
public class ModificaServletAdmin extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String pageName = request.getParameter("pageName");

        /*si vuole inserire una nuova email nella lista delle newsletter*/
        if (pageName.equals("aggiornaQuantitaCarrello"))
        {
            DettagliCarrelloDAO dettagliCarrelloDAO = new DettagliCarrelloDAO();

            int IDcarrello = Integer.parseInt(request.getParameter("IDcarrello"));
            int IDbiglietto = Integer.parseInt(request.getParameter("IDbiglietto"));

            String stato = request.getParameter("stato");
            if(stato.equals("positivo"))
            {
                dettagliCarrelloDAO.incrementaQuantita(IDbiglietto, IDcarrello);
            }
            else
            {
                dettagliCarrelloDAO.decrementaQuantita(IDbiglietto, IDcarrello);
            }

            pageName = "carrello";
            request.setAttribute("carrello", request.getParameter("IDcarrello"));
        }
        else if (pageName.equals("biglietto"))
        {
            String tipo = request.getParameter("tipo");
            String note = request.getParameter("note");
            int ID = Integer.parseInt(request.getParameter("ID"));
            double tariffa = Double.parseDouble(request.getParameter("tariffa"));

            BigliettoDAO bigliettoDAO = new BigliettoDAO();
            String result = bigliettoDAO.modificaSingolo(tipo, tariffa, note, ID);

            if (result.equals("4")) {
                // Recupera la lista dei biglietti dal ServletContext
                List<Biglietto> biglietti = (List<Biglietto>) getServletContext().getAttribute("biglietti");

                // Trova e rimuovi il biglietto dalla lista
                if (biglietti != null)
                {
                    /*usiamo questo per non avere problemi con il remove. Ciò che invece provocava il for each*/
                    Iterator<Biglietto> iterator = biglietti.iterator();
                    while (iterator.hasNext())
                    {
                        Biglietto biglietto = iterator.next();
                        if (biglietto.getID() == ID) { // Supponiamo che Biglietto abbia un metodo getID() per ottenere l'ID
                            iterator.remove(); // Rimuove l'elemento dalla lista in modo sicuro
                        }
                    }

                    /*Aggiorna la lista nel ServletContext*/
                    BigliettoDAO bigliettoDAO2 = new BigliettoDAO();
                    List<Biglietto> biglietti2 = bigliettoDAO2.visualizzaTutto();
                    getServletContext().setAttribute("biglietti", biglietti2);
                }
            }

            request.setAttribute("message", result);
        }
        else if (pageName.equals("editProfile"))
        {
            String user = request.getParameter("username");
            int ID = Integer.parseInt(request.getParameter("ID"));
            AdminDAO adminDAO = new AdminDAO();
            String result = adminDAO.modificaUsername(user, ID);

            if(result.equals("1"))
            {
                HttpSession session = request.getSession();
                session.setAttribute("username", user);
            }

            request.setAttribute("message", result);
        }
        else if (pageName.equals("cambioPasswordAdmin"))
        {
            pageName= "editProfile";
            String pass = request.getParameter("nuova-pass");

            HttpSession session = request.getSession();
            int ID = (int) session.getAttribute("ID");

            AdminDAO adminDAO = new AdminDAO();
            String result = adminDAO.modificaPassword(pass, ID);

            request.setAttribute("message", result);
        }
        else if (pageName.equals("area"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));
            String nome = request.getParameter("nome");
            String note = request.getParameter("note");

            AreaDAO areaDAO = new AreaDAO();
            String result = areaDAO.modificaArea(ID, nome, note);

            request.setAttribute("message", result);
        }
        else if (pageName.equals("specie"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));
            String nome = request.getParameter("nome");

            SpecieDAO specieDAO = new SpecieDAO();
            String result = specieDAO.modificaSpecie(ID, nome);

            request.setAttribute("message", result);
        }
        else if (pageName.equals("animale"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));

            String note = request.getParameter("note");
            String nome = request.getParameter("nome");
            int IDhabitat = Integer.parseInt(request.getParameter("IDhabitat"));
            Part filePart = request.getPart("img");

            String fileName = null;
            if(filePart!=null && filePart.getSize() > 0)
            {
                //memorizzazione immagine
                GestioneImmagini gestioneImmagini = new GestioneImmagini();
                fileName = gestioneImmagini.memorizzazioneImmagine(filePart, request, "/img/animali");
            }
            else
            {
                fileName = request.getParameter("imgCorrente");
            }

            AnimaleDAO animaleDAO = new AnimaleDAO();
            String result = animaleDAO.modificaAnimale(ID, nome, fileName, note, IDhabitat);

            request.setAttribute("message", result);
        }
        else if (pageName.equals("habitat"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));

            String note = request.getParameter("note");
            String nome = request.getParameter("nome");
            String descrizione = request.getParameter("descrizione");
            int numMaxAnimali = Integer.parseInt(request.getParameter("numMaxAnimali"));
            Part filePart = request.getPart("img");

            String fileName = null;
            if(filePart!=null && filePart.getSize() > 0)
            {
                //memorizzazione immagine
                GestioneImmagini gestioneImmagini = new GestioneImmagini();
                fileName = gestioneImmagini.memorizzazioneImmagine(filePart, request, "/img/habitatAnimali");
            }
            else
            {
                fileName = request.getParameter("imgCorrente");
            }

            HabitatDAO habitatDAO = new HabitatDAO();
            String result = habitatDAO.modificaHabitat(ID, nome, fileName, descrizione, note, numMaxAnimali);

            request.setAttribute("message", result);
        }
        else if (pageName.equals("modificaUsabile"))
        {
            int IDo = Integer.parseInt(request.getParameter("IDordine"));

            String usabile = request.getParameter("usabile");

            if(usabile.equals("utilizzabile"))
            {
                usabile = "usato";
                OrdineDAO ordineDAO = new OrdineDAO();
                ordineDAO.modificaUsabile(IDo, usabile);
            }

            pageName = "ordine";
        }

        RequestDispatcher requestDispatcher = request.getRequestDispatcher("visualizza-servlet-admin?pageName=" + pageName);
        requestDispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}

