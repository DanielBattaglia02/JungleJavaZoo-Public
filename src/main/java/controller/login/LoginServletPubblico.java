package controller.login;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.*;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name="login-servlet-pubblico", value="/login-servlet-pubblico")
public class LoginServletPubblico extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String pass = request.getParameter("password");
        String username = request.getParameter("username");

        Connessione connessione = new Connessione();

        String query = "SELECT * FROM utente where username = ? AND password=SHA1(?)";

        try
        {
            PreparedStatement Statement = connessione.getConnection().prepareStatement(query);
            Statement.setString(1, username);
            Statement.setString(2, pass);
            ResultSet resultSet = Statement.executeQuery();

            String pageName;

            /*se trova una corrispondenza, crea ed assegna una sessione*/
            if (resultSet.next())
            {
                HttpSession session = request.getSession();

                synchronized (session)
                {
                    List<DettagliCarrello> carrelloSessione = (List<DettagliCarrello>) session.getAttribute("carrelloSessione");
                    int userId = resultSet.getInt("id");

                    if(carrelloSessione!=null)
                    {
                        CarrelloDAO carrelloDAO = new CarrelloDAO();
                        Carrello carrello = carrelloDAO.visualizzaTutto(userId);
                        carrelloDAO.chiudiConnessione();

                        DettagliCarrelloDAO dettagliCarrelloDAO = new DettagliCarrelloDAO();

                        for(DettagliCarrello dettaglio: carrelloSessione)
                        {
                            dettagliCarrelloDAO.aggiungiDettaglio(dettaglio.getIDbiglietto(), carrello.getID(), dettaglio.getQuantita());
                        }

                        session.removeAttribute("carrelloSessione");
                    }

                    UtenteDAO utenteDAO = new UtenteDAO();
                    utenteDAO.modificaDataUltimoAccesso(userId);

                    session.setAttribute("ID", userId);
                    session.setAttribute("username", username);
                    session.setAttribute("ruolo", "utente");

                    pageName = "home";
                }


            }
            else
            {
                pageName = "login";
                request.setAttribute("message", "1");
            }

            RequestDispatcher requestDispatcher = request.getRequestDispatcher("visualizza-servlet-pubblico?pageName=" + pageName);
            requestDispatcher.forward(request, response);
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
