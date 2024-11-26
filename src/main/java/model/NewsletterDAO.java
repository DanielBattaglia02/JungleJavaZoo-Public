package model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class NewsletterDAO
{
    private Connessione connessione;
    public NewsletterDAO()
    {
        connessione = new Connessione();
    }

    public List<Newsletter> visualizzaTutto()
    {
        List<Newsletter> listaNews = new ArrayList<>();

        String query = "SELECT ID, email, data_Registrazione FROM newsletter";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int id = resultSet.getInt("ID");
                String email = resultSet.getString("email");
                Timestamp data_Registrazione = resultSet.getTimestamp("data_Registrazione");

                Newsletter newsletter = new Newsletter(id, email, data_Registrazione);
                listaNews.add(newsletter);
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

        return listaNews;
    }

    public List<String> visualizzaTutteEmail()
    {
        List<String> listaNews = new ArrayList<>();

        String query = "SELECT email FROM newsletter";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                String email = resultSet.getString("email");

                listaNews.add(email);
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

        return listaNews;
    }

    public String inserisciNuovo(String email)
    {
        String result = null;

        try
        {
            String query = "SELECT * FROM newsletter WHERE email=?";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();     //quando usi select, si usa executequery

            if (!resultSet.next())
            {
                String query2 = "INSERT INTO newsletter(email) VALUES (?)";

                PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);
                statement2.setString(1, email);
                int rowsAffected2 = statement2.executeUpdate();

                if (rowsAffected2 > 0)
                {
                    result = "2";   //inserimento avvenuto con successo
                }
                else
                {
                    result = "1";   //problemi nell'inserimento
                }
            }
            else
            {
                result = "0";   //l'inserimento non può avvenire perchè e-mail già presente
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

        return result;
    }

    public String eliminaSingolo(int id)
    {
        String result = null;

        try
        {
            String query = "DELETE FROM newsletter WHERE ID=?";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, id);
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0)
            {
                    result = "4";   //eliminazione avvenuta con successo
            }
            else
            {
                    result = "3";   //problemi nell'eliminazione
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

        return result;
    }

    public boolean controllaEmail(String email)
    {
        boolean flag = false;

        String query = "SELECT * FROM newsletter WHERE email = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1,email);
            ResultSet rs = statement.executeQuery();

            if(rs.next())
            {
                flag = true;
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
        finally
        {
            if(connessione != null)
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

        return flag;
    }
}
