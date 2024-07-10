package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BigliettoDAO
{
    private Connessione connessione;

    public BigliettoDAO() {
        connessione = new Connessione();
    }

    public List<Biglietto> visualizzaTutto()
    {
        List<Biglietto> biglietti = new ArrayList<>();

        String query = "SELECT * FROM biglietto ORDER BY tariffa DESC";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int ID = resultSet.getInt("ID");
                double tariffa = resultSet.getDouble("tariffa");
                String tipo = resultSet.getString("tipo");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");

                Biglietto biglietto = new Biglietto(ID, tariffa, tipo, note, dataRegistrazione);
                biglietti.add(biglietto);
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

        return biglietti;
    }

    public Biglietto cercaBiglietto(int id)
    {
        Biglietto biglietto = null;

        String query = "SELECT * FROM biglietto where ID=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                double tariffa = resultSet.getDouble("tariffa");
                String tipo = resultSet.getString("tipo");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");

                biglietto = new Biglietto(ID, tariffa, tipo, note, dataRegistrazione);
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

        return biglietto;
    }

    public String eliminaSingolo(int id)
    {
        String result = null;

        String query1 = "SELECT 1 FROM dettagli_ordine WHERE IDbiglietto = ?";
        String query2 = "SELECT 1 FROM dettagli_carrello WHERE IDbiglietto = ?";

        try
        {
            PreparedStatement statement1 = connessione.getConnection().prepareStatement(query1);
            PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);

            statement1.setInt(1, id);
            statement2.setInt(1, id);

            ResultSet resultSet1 = statement1.executeQuery();
            ResultSet resultSet2 = statement2.executeQuery();

            if(!resultSet1.next() && !resultSet2.next())
            {
                try
                {
                    String query3 = "DELETE FROM biglietto WHERE ID=?";

                    PreparedStatement statement3 = connessione.getConnection().prepareStatement(query3);
                    statement3.setInt(1, id);
                    int rowsAffected = statement3.executeUpdate();

                    if (rowsAffected > 0)
                    {
                        result = "1";   //eliminazione avvenuta con successo
                    }
                    else
                    {
                        result = "2";   //problemi nell'eliminazione
                    }
                }
                catch (SQLException e)
                {
                    throw new RuntimeException(e);
                }
            }
            else
            {
                result = "3";   //biglietto presente in altre tabelle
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

    public String modificaSingolo(String tipo, double tariffa, String note, int ID)
    {
        String result = null;

        String query = "UPDATE biglietto SET tipo = ?, " +
                        "tariffa = ?, " +
                        "note = ? " +
                        "WHERE ID = ?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, tipo);
            statement.setDouble(2, tariffa);
            statement.setString(3, note);
            statement.setInt(4, ID);
            int rows = statement.executeUpdate();

            if(rows>0)
            {
                result = "4";
            }
            else
            {
                result = "5";
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

        return result;
    }

    public String inserisciNuovo(String tipo, double tariffa, String note)
    {
        String result = null;

        String query = "INSERT INTO biglietto(tipo, tariffa, note) VALUES (?, ?, ?)";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setString(1, tipo);
            statement.setDouble(2, tariffa);
            statement.setString(3, note);
            int rowsAffected2 = statement.executeUpdate();

            if (rowsAffected2 > 0)
            {
                result = "6";   //inserimento avvenuto con successo
            }
            else
            {
                    result = "7";   //problemi nell'inserimento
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
