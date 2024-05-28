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

        String query = "SELECT * FROM biglietto";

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
}
