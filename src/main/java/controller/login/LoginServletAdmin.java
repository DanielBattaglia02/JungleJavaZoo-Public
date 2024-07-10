package controller.login;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.AdminDAO;
import model.Connessione;
import model.UtenteDAO;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet(name="login-servlet-admin", value="/login-servlet-admin")
public class LoginServletAdmin extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String pass = request.getParameter("pass");
        String username = request.getParameter("username");

        Connessione connessione = new Connessione();

        String query = "SELECT * FROM admin where username = ? AND password=SHA1(?)";

        try
        {
            PreparedStatement Statement = connessione.getConnection().prepareStatement(query);
            Statement.setString(1, username);
            Statement.setString(2, pass);
            ResultSet resultSet = Statement.executeQuery();

            /*se trova una corrispondenza, crea ed assegna una sessione*/
            if (resultSet.next())
            {
                HttpSession session = request.getSession();

                synchronized (session)
                {
                    int userId = resultSet.getInt("id");
                    AdminDAO adminDAO = new AdminDAO();
                    adminDAO.modificaDataUltimoAccesso(userId);

                    session.setAttribute("ID", userId);
                    session.setAttribute("username", username);
                    session.setAttribute("ruolo", "admin");

                    response.sendRedirect("visualizza-servlet-admin?pageName=dashboard");
                }
            }
            else
            {
                response.sendRedirect("admin00/index.jsp?error=1");
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
        finally
        {
            if (connessione != null)
            {
                try
                {
                    connessione.closeConnection();
                }
                catch (SQLException e)
                {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }
}
