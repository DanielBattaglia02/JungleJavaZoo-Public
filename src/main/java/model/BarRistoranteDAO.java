package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class BarRistoranteDAO
{
    private Connessione connessione;

    public BarRistoranteDAO() {
        connessione = new Connessione();
    }

    public List<BarRistorante> visualizzaTutto()
    {
        List<BarRistorante> barRistoranti = new ArrayList<>();

        String query = "SELECT br.ID, br.stato, br.nome, br.descrizione, br.num_Tavoli, br.note, br.data_Registrazione, br.IDarea, a.nome AS nomeArea " +
                "FROM bar_ristorante br " +
                "JOIN area a ON br.IDarea = a.ID";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int ID = resultSet.getInt("ID");
                String stato = resultSet.getString("stato");
                String nome = resultSet.getString("nome");
                String descrizione = resultSet.getString("descrizione");
                int numTavoli = resultSet.getInt("num_Tavoli");
                String note = resultSet.getString("note");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                int IDarea = resultSet.getInt("IDarea");
                String nomeArea = resultSet.getString("nomeArea");

                BarRistorante barRistorante = new BarRistorante(ID, stato, nome, descrizione, numTavoli, note, dataRegistrazione, IDarea, nomeArea);
                barRistoranti.add(barRistorante);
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

        return barRistoranti;
    }
}
