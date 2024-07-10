package controller.admin;

import com.google.gson.Gson;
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

@WebServlet(name="visualizza-servlet-admin", value="/visualizza-servlet-admin")
public class VisualizzaServletAdmin extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String pageName = request.getParameter("pageName");

        if(pageName.equals("newsletter"))
        {
            String message = (String) request.getAttribute("message");
            request.setAttribute("message", message);

            NewsletterDAO newsletterDAO = new NewsletterDAO();
            List<Newsletter> listaNewsletter = newsletterDAO.visualizzaTutto();
            request.setAttribute("listaNewsletter", listaNewsletter);
        }
        else if (pageName.equals("newsletterInoltrata"))
        {
            NewsletterInoltrataDAO newsletterInoltrataDAO = new NewsletterInoltrataDAO();
            List<NewsletterInoltrata> listaNewsletterInoltrate = newsletterInoltrataDAO.visualizzaTutto();
            request.setAttribute("listaNewsletterInoltrate", listaNewsletterInoltrate);
        }
        else if (pageName.equals("area"))
        {
            String message = (String) request.getAttribute("message");
            request.setAttribute("message", message);

            AreaDAO areaDAO = new AreaDAO();
            List<Area> aree = areaDAO.visualizzaTutto();
            request.setAttribute("listaAree", aree);
        }
        else if (pageName.equals("specie"))
        {
            SpecieDAO specieDAO = new SpecieDAO();
            List<Specie> listaSpecie = specieDAO.visualizzaTutto();
            request.setAttribute("listaSpecie", listaSpecie);
        }
        else if (pageName.equals("habitat"))
        {
            HabitatDAO habitatDAO = new HabitatDAO();
            List<Habitat> listaHabitat = habitatDAO.visualizzaTutto();
            request.setAttribute("listaHabitat", listaHabitat);
        }
        else if (pageName.equals("animale"))
        {
            String message = (String) request.getAttribute("message");
            request.setAttribute("message", message);

            AnimaleDAO animaleDAO = new AnimaleDAO();
            List<Animale> animali = animaleDAO.visualizzaTutto();
            request.setAttribute("listaAnimali", animali);
        }
        else if (pageName.equals("biglietto"))
        {
            String message = (String) request.getAttribute("message");
            request.setAttribute("message", message);

            BigliettoDAO bigliettoDAO = new BigliettoDAO();
            List<Biglietto> biglietti = bigliettoDAO.visualizzaTutto();
            request.setAttribute("listaBiglietti", biglietti);
        }
        else if (pageName.equals("utenteRegistrato"))
        {
            UtenteDAO utenteDAO = new UtenteDAO();
            List<Utente> utenti = utenteDAO.visualizzaTutto();
            request.setAttribute("listaUtenti", utenti);
        }
        else if (pageName.equals("carrello"))
        {
            String carrelloStringa = request.getParameter("carrello");
            int IDcarrello;

            if(carrelloStringa == null)
            {
                IDcarrello = Integer.parseInt((String) request.getAttribute("carrello"));   //quando arriva da modifica servlet
                request.setAttribute("scroll", true);
            }
            else
            {
                IDcarrello = Integer.parseInt(carrelloStringa);
                request.setAttribute("scroll", false);
            }

            DettagliCarrelloDAO dettagliCarrelloDAO = new DettagliCarrelloDAO();
            List<DettagliCarrello> dettagliCarrello = dettagliCarrelloDAO.visualizzaTutto(IDcarrello);
            request.setAttribute("dettagliCarrello", dettagliCarrello);

            CarrelloDAO carrelloDAO = new CarrelloDAO();
            Carrello carrello = carrelloDAO.visualizzaTutto(IDcarrello);
            carrelloDAO.modificaDataUltimoAccesso(IDcarrello);
            carrelloDAO.chiudiConnessione();
            request.setAttribute("carrello", carrello);

            request.setAttribute("listaBiglietti", getServletContext().getAttribute("biglietti"));
        }
        else if (pageName.equals("ordine"))
        {
            OrdineDAO ordineDAO = new OrdineDAO();
            List<Ordine> ordini = ordineDAO.visualizzaTutto();
            request.setAttribute("listaOrdini", ordini);
        }
        else if (pageName.equals("effettuaOrdine"))
        {
            int IDcarrello = Integer.parseInt(request.getParameter("IDcarrello"));
            OrdineDAO ordineDAO = new OrdineDAO();
            String message = ordineDAO.effettuaOrdine(IDcarrello);
            request.setAttribute("message", message);

            DettagliCarrelloDAO dettagliCarrelloDAO = new DettagliCarrelloDAO();
            List<DettagliCarrello> dettagliCarrello = dettagliCarrelloDAO.visualizzaTutto(IDcarrello);
            request.setAttribute("dettagliCarrello", dettagliCarrello);

            CarrelloDAO carrelloDAO = new CarrelloDAO();
            Carrello carrello = carrelloDAO.visualizzaTutto(IDcarrello);
            carrelloDAO.modificaDataUltimoAccesso(IDcarrello);
            carrelloDAO.chiudiConnessione();
            request.setAttribute("carrello", carrello);

            request.setAttribute("listaBiglietti", getServletContext().getAttribute("biglietti"));

            pageName = "carrello";
        }
        else if (pageName.equals("dettagliOrdine"))
        {
            int IDordine= Integer.parseInt(request.getParameter("IDordine"));

            DettagliOrdineDAO dettagliOrdineDAO = new DettagliOrdineDAO();
            List<DettagliOrdine> dettagli = dettagliOrdineDAO.visualizzaTutto(IDordine);
            request.setAttribute("listaDettagliOrdine", dettagli);
        }
        else if (pageName.equals("admin"))
        {
            AdminDAO adminDAO = new AdminDAO();
            List<Admin> listaAdmin = adminDAO.visualizzaTutto();
            request.setAttribute("listaAdmin", listaAdmin);
        }
        else if (pageName.equals("modificaBiglietto"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));

            BigliettoDAO bigliettoDAO = new BigliettoDAO();
            Biglietto biglietto = bigliettoDAO.cercaBiglietto(ID);
            request.setAttribute("biglietto", biglietto);
        }
        else if (pageName.equals("editProfile"))
        {
            String message = (String) request.getAttribute("message");
            request.setAttribute("message", message);

            HttpSession session = request.getSession();
            int ID = (int) session.getAttribute("ID");

            AdminDAO adminDAO = new AdminDAO();
            Admin admin = adminDAO.elencoInformazioni(ID);

            request.setAttribute("admin", admin);
        }
        else if (pageName.equals("cambioPasswordAdmin"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));

            AdminDAO adminDAO = new AdminDAO();
            String pass = adminDAO.restituisciPassword(ID);

            request.setAttribute("pass", pass);
        }
        else if (pageName.equals("modificaArea"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));

            AreaDAO areaDAO = new AreaDAO();
            Area area = areaDAO.elencoInformazioni(ID);

            request.setAttribute("area", area);
        }
        else if (pageName.equals("modificaSpecie"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));

            SpecieDAO specieDAO = new SpecieDAO();
            Specie specie = specieDAO.elencoInformazioni(ID);
            request.setAttribute("specie", specie);
        }
        else if (pageName.equals("inserisciAnimale"))
        {
            SpecieDAO specieDAO = new SpecieDAO();
            List<Specie> listaSpecie = specieDAO.visualizzaTutto();
            request.setAttribute("listaSpecie", listaSpecie);

            HabitatDAO habitatDAO = new HabitatDAO();
            List<Habitat> listaHabitat = habitatDAO.visualizzaTutto();
            request.setAttribute("listaHabitat", listaHabitat);
        }
        else if (pageName.equals("inserisciHabitat"))
        {
            SpecieDAO specieDAO = new SpecieDAO();
            List<Specie> listaSpecie = specieDAO.visualizzaTutto();
            request.setAttribute("listaSpecie", listaSpecie);

            AreaDAO areaDAO = new AreaDAO();
            List<Area> listaAree = areaDAO.visualizzaTutto();
            request.setAttribute("listaAree", listaAree);
        }
        else if (pageName.equals("modificaAnimale"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));

            AnimaleDAO animaleDAO = new AnimaleDAO();
            Animale animale = animaleDAO.elencoInformazioni(ID);
            request.setAttribute("animale", animale);

            SpecieDAO specieDAO = new SpecieDAO();
            List<Specie> listaSpecie = specieDAO.visualizzaTutto();
            request.setAttribute("listaSpecie", listaSpecie);

            HabitatDAO habitatDAO = new HabitatDAO();
            List<Habitat> listaHabitat = habitatDAO.visualizzaTutto();
            request.setAttribute("listaHabitat", listaHabitat);
        }
        else if (pageName.equals("modificaHabitat"))
        {
            int ID = Integer.parseInt(request.getParameter("ID"));

            HabitatDAO habitatDAO = new HabitatDAO();
            Habitat habitat = habitatDAO.elencoInformazioni(ID);
            request.setAttribute("habitat", habitat);
        }

        RequestDispatcher requestDispatcher = request.getRequestDispatcher("WEB-INF/results/admin/homepage.jsp?pageName=" + pageName);
        requestDispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }
}
