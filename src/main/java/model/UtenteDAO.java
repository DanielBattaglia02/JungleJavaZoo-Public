package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtenteDAO
{

    private Connessione connessione;

    public UtenteDAO() {
        connessione = new Connessione();
    }

    public List<Utente> visualizzaTutto()
    {
        List<Utente> utenti = new ArrayList<>();

        String query = "SELECT u.*, c.ID FROM utente u " +
                        "JOIN carrello c on c.IDutente=u.ID";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int ID = resultSet.getInt("u.ID");
                String nome = resultSet.getString("nome");
                String cognome = resultSet.getString("cognome");
                String sesso = resultSet.getString("sesso");
                String email = resultSet.getString("email");
                String username = resultSet.getString("username");
                Date dataDiNascita = resultSet.getDate("data_Di_Nascita");
                int IDcarrello = resultSet.getInt("c.ID");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                Timestamp dataUltimoAccesso = resultSet.getTimestamp("data_Ultimo_Accesso");

                Utente utente = new Utente(ID, nome, cognome, sesso, email, username, dataDiNascita, IDcarrello, dataRegistrazione, dataUltimoAccesso);
                utenti.add(utente);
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

        return utenti;
    }

    public void modificaDataUltimoAccesso(int ID)
    {
        String query = "UPDATE utente SET data_Ultimo_Accesso = CURRENT_TIMESTAMP() WHERE ID = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, ID);
            statement.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    public String inserisciNuovo(String nome, String cognome, String sesso, String email, String username, String password, java.util.Date data)
    {
        String result = null;

        try
        {
            String query = "INSERT INTO utente(nome, cognome, sesso, email, username, password, data_Di_Nascita) VALUES (?, ?, ?, ?, ?, SHA1(?), ?)";

            PreparedStatement statement = connessione.getConnection().prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, nome);
            statement.setString(2, cognome);
            statement.setString(3, sesso);
            statement.setString(4, email);
            statement.setString(5, username);
            statement.setString(6, password);

            java.sql.Date sqlDate = new java.sql.Date(data.getTime());
            statement.setDate(7, sqlDate);
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0)
            {
                ResultSet generatedKeys = statement.getGeneratedKeys();
                if (generatedKeys.next())
                {
                    int idUtente = generatedKeys.getInt(1);

                    String queryCarrello = "INSERT INTO carrello(costo_Totale, IDutente) VALUES (?, ?)";
                    PreparedStatement statementCarrello = connessione.getConnection().prepareStatement(queryCarrello);
                    statementCarrello.setDouble(1, 0.0);
                    statementCarrello.setInt(2, idUtente);
                    int rowsCarrello = statementCarrello.executeUpdate();

                    if(rowsCarrello>0)
                    {
                        result = "3";   //inserimento avvenuto con successo
                    }
                    else
                    {
                        result = "4";   //problemi nell'inserimento
                    }
                }
            }
            else
            {
                result = "4";   //problemi nell'inserimento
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

        String query = "SELECT * FROM utente WHERE email = ?";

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

    public boolean controllaUsername(String username)
    {
        boolean flag = false;

        String query = "SELECT * FROM utente WHERE username = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, username);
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
