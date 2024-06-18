package model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class DettagliOrdineDAO
{
    private Connessione connessione;

    public DettagliOrdineDAO()
    {
        connessione = new Connessione();
    }

    public List<DettagliOrdine> visualizzaTutto(int IDo)
    {
        List<DettagliOrdine> dettagliOrdineList = new ArrayList<>();

        String query = "SELECT d.*, b.tipo FROM dettagli_ordine d " +
                    "JOIN biglietto b ON b.ID=d.IDbiglietto " +
                    "WHERE IDordine=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDo);
            ResultSet resultSet = statement.executeQuery();     //quando usi select, si usa executequery

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                double costo= resultSet.getDouble("costo");
                int quantita = resultSet.getInt("quantita");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                int IDordine = resultSet.getInt("IDordine");
                int IDbiglietto = resultSet.getInt("IDbiglietto");
                String tipo_Biglietto = resultSet.getString("tipo");

                DettagliOrdine dettaglio = new DettagliOrdine(ID, costo, quantita, dataRegistrazione, IDordine, IDbiglietto, tipo_Biglietto);
                dettagliOrdineList.add(dettaglio);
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

        return dettagliOrdineList;
    }

    public void inserisciDettaglioOrdine(int IDo, DettagliCarrello dettagliCarrello)
    {
        String query = "INSERT INTO dettagli_Ordine (costo, quantita, IDordine, IDbiglietto) VALUES (?, ?, ?, ?)";

        try
        {
            PreparedStatement preparedStatement = connessione.getConnection().prepareStatement(query);
            preparedStatement.setDouble(1, dettagliCarrello.getCosto());
            preparedStatement.setInt(2, dettagliCarrello.getQuantita());
            preparedStatement.setInt(3, IDo);
            preparedStatement.setInt(4, dettagliCarrello.getIDbiglietto());
            preparedStatement.executeUpdate();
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
}
