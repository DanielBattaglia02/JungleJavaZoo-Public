package model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class CarrelloDAO
{
    private Connessione connessione;

    public CarrelloDAO()
    {
        connessione = new Connessione();
    }

    public Carrello visualizzaTutto(int IDc)
    {
        Carrello carrello = new Carrello();

        String query = "SELECT c.*, u.username, u.nome, u.cognome FROM carrello c " +
                        "JOIN utente u ON u.ID=c.IDutente " +
                        "WHERE IDutente=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDc);
            ResultSet resultSet = statement.executeQuery();     //quando usi select, si usa executequery

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                double costo_Totale = resultSet.getDouble("costo_Totale");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                Timestamp dataUltimoAccesso = resultSet.getTimestamp("data_Ultimo_Accesso");
                int IDutente = resultSet.getInt("IDutente");
                String nome = resultSet.getString("nome");
                String cognome = resultSet.getString("cognome");
                String username = resultSet.getString("username");

                carrello = new Carrello(ID, costo_Totale, note, dataRegistrazione, dataUltimoAccesso, IDutente, nome, cognome, username);
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

        return carrello;
    }

    public void modificaDataUltimoAccesso(int IDc)
    {
        String query = "UPDATE carrello SET data_Ultimo_Accesso = CURRENT_TIMESTAMP() WHERE id = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDc);
            statement.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    public void modificaNote(String note, int IDc)
    {
        String query = "UPDATE carrello SET note= ? WHERE id = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, note);
            statement.setInt(2, IDc);
            statement.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    public void svuotaCarrello(int IDc)
    {
        String query = "DELETE FROM dettagli_carrello WHERE IDcarrello = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDc);
            statement.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

    }

        /*chiudo la connessione in questo modo perchè chiamo due volte nello stesso momento due metodi di una classe*/
    public void chiudiConnessione()
    {
        try {
            this.connessione.closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
