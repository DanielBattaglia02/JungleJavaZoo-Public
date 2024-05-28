package controller.admin;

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
        else if (pageName.equals("tipologia_habitat"))
        {
            TipologiaHabitatDAO tipologiaHabitatDAO = new TipologiaHabitatDAO();
            List<TipologiaHabitat> listaTipologiaHabitat = tipologiaHabitatDAO.visualizzaTutto();
            request.setAttribute("listaTipologiaHabitat", listaTipologiaHabitat);
        }
        else if (pageName.equals("habitat"))
        {
            HabitatDAO habitatDAO = new HabitatDAO();
            List<Habitat> listaHabitat = habitatDAO.visualizzaTutto();
            request.setAttribute("listaHabitat", listaHabitat);
        }
        else if (pageName.equals("bar_ristorante"))
        {
            BarRistoranteDAO barRistoranteDAO = new BarRistoranteDAO();
            List<BarRistorante> listaBarRistorante = barRistoranteDAO.visualizzaTutto();
            request.setAttribute("listaBarRistorante", listaBarRistorante);
        }
        else if (pageName.equals("animale"))
        {
            AnimaleDAO animaleDAO = new AnimaleDAO();
            List<Animale> animali = animaleDAO.visualizzaTutto();
            request.setAttribute("listaAnimali", animali);
        }
        else if (pageName.equals("biglietto"))
        {
            BigliettoDAO bigliettoDAO = new BigliettoDAO();
            List<Biglietto> biglietti = bigliettoDAO.visualizzaTutto();
            request.setAttribute("listaBiglietti", biglietti);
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
