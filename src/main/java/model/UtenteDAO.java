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

        String query = "SELECT u.*, C.ID FROM utente u " +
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
        String query = "UPDATE utente SET data_Ultimo_Accesso = CURRENT_TIMESTAMP() WHERE id = ?";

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
}
