package controller.login;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name="logout-servlet-admin", value="/logout-servlet-admin")
public class LogoutServletAdmin extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        HttpSession session = request.getSession(false);        //Ottiene la sessione corrente, se esiste

        if (session != null)
        {
            session.removeAttribute("id");      //rimuove l'attributo id dalla sessione corrente
            session.invalidate();      //Invalida la sessione corrente
        }

        response.sendRedirect("admin00/login.jsp");     //Reindirizza l'utente alla pagina di login
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        doGet(req, resp);
    }
}
