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

        RequestDispatcher requestDispatcher = request.getRequestDispatcher("visualizza-servlet-admin?pageName=" + pageName);
        requestDispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }
}
