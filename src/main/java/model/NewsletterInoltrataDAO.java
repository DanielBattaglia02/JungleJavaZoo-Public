package model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class NewsletterInoltrataDAO
{
    private Connessione connessione;
    public NewsletterInoltrataDAO()
    {
        connessione = new Connessione();
    }

    public List<NewsletterInoltrata> visualizzaTutto()
    {
        List<NewsletterInoltrata> listaNews = new ArrayList<>();

        String query = "SELECT * FROM newsletter_inoltrata";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int id = resultSet.getInt("ID");
                String titolo = resultSet.getString("titolo");
                String img = resultSet.getString("img");
                String descrizione = resultSet.getString("descrizione");
                Timestamp data_Registrazione = resultSet.getTimestamp("data_Registrazione");

                NewsletterInoltrata newsletterInoltrata = new NewsletterInoltrata(id, titolo, img, descrizione, data_Registrazione);
                listaNews.add(newsletterInoltrata);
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

    public String inserisciNuovo(String titolo, String img, String descrizione)
    {
        String result = null;

        try
        {
            String query = "INSERT INTO newsletter_inoltrata (titolo, img, descrizione) VALUES (?, ?, ?)";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, titolo);
            statement.setString(2, img);
            statement.setString(3, descrizione);
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0)
            {
                result = "2";   //Newsletter creata ed inviata
            }
            else
            {
                result = "1";   //Errore nella creazione della newsletter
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
            String query = "DELETE FROM newsletter_inoltrata WHERE ID=?";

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
}
