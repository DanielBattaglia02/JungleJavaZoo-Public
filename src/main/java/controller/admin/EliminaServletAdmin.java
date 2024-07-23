package controller.admin;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.*;

import java.io.IOException;
import java.util.List;

@WebServlet(name="elimina-servlet-admin", value="/elimina-servlet-admin")
public class EliminaServletAdmin extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String pageName = request.getParameter("pageName");
        int id = Integer.parseInt(request.getParameter("ID"));

        if(pageName.equals("newsletter"))
        {
            NewsletterDAO newsletterDAO = new NewsletterDAO();
            String result = newsletterDAO.eliminaSingolo(id);

            request.setAttribute("message", result);
        }
        else if(pageName.equals("newsletterInoltrata"))
        {
            NewsletterInoltrataDAO newsletterInoltrataDAO = new NewsletterInoltrataDAO();
            String result = newsletterInoltrataDAO.eliminaSingolo(id);

            request.setAttribute("message", result);
        }
        else if(pageName.equals("biglietto"))
        {
            BigliettoDAO bigliettoDAO = new BigliettoDAO();
            String result = bigliettoDAO.eliminaSingolo(id);

            if(result.equals("1"))
            {
                // Recupera la lista dei biglietti dal ServletContext
                List<Biglietto> biglietti = (List<Biglietto>) getServletContext().getAttribute("biglietti");

                // Trova e rimuovi il biglietto dalla lista
                if(biglietti != null)
                {
                    Biglietto bigliettoDaRimuovere = null;
                    for (Biglietto biglietto : biglietti)
                    {
                        if (biglietto.getID() == id)
                        {
                            bigliettoDaRimuovere = biglietto;
                            break;
                        }
                    }

                    if (bigliettoDaRimuovere != null)
                    {
                        biglietti.remove(bigliettoDaRimuovere);
                    }

                    // Aggiorna la lista nel ServletContext
                    getServletContext().setAttribute("biglietti", biglietti);
                }
            }

            request.setAttribute("message", result);
        }
        else if(pageName.equals("area"))
        {
            AreaDAO areaDAO = new AreaDAO();
            String result = areaDAO.eliminaSingolo(id);

            request.setAttribute("message", result);
        }
        else if(pageName.equals("specie"))
        {
            SpecieDAO specieDAO = new SpecieDAO();
            String result = specieDAO.eliminaSingolo(id);

            request.setAttribute("message", result);
        }
        else if(pageName.equals("habitat"))
        {
            HabitatDAO habitatDAO = new HabitatDAO();
            String result = habitatDAO.eliminaSingolo(id);

            request.setAttribute("message", result);
        }
        else if(pageName.equals("animale"))
        {
            AnimaleDAO animaleDAO = new AnimaleDAO();
            String result = animaleDAO.eliminaSingolo(id);

            request.setAttribute("message", result);
        }

        RequestDispatcher requestDispatcher = request.getRequestDispatcher("visualizza-servlet-admin?pageName=" + pageName);
        requestDispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }
}
