package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import model.Biglietto;
import model.BigliettoDAO;
import java.util.List;

/*la servlet verrà chiamata all'avvio dell'applicazione tramite loadOnStartup=0*/
@WebServlet(name="MyInit", urlPatterns="/MyInit", loadOnStartup=0)
public class InitServlet extends HttpServlet
{
    @Override
    public void init() throws ServletException
    {
        BigliettoDAO bigliettoDAO = new BigliettoDAO();
        List<Biglietto> biglietti = bigliettoDAO.visualizzaTutto();
        getServletContext().setAttribute("biglietti", biglietti);
        super.init();
    }
}

