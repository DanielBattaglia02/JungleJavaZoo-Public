package model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class DettagliCarrelloDAO
{
    private Connessione connessione;

    public DettagliCarrelloDAO()
    {
        connessione = new Connessione();
    }

    public List<DettagliCarrello> visualizzaTutto(int IDc)
    {
        List<DettagliCarrello> carrello = new ArrayList<>();

        String query = "SELECT d.*, b.tipo FROM dettagli_carrello d " +
                        "JOIN biglietto b ON b.ID=d.IDbiglietto " +
                        "WHERE IDcarrello=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDc);
            ResultSet resultSet = statement.executeQuery();     //quando usi select, si usa executequery

            while (resultSet.next())
            {
                int ID = resultSet.getInt("ID");
                double costo= resultSet.getDouble("costo");
                int quantita = resultSet.getInt("quantita");
                Timestamp dataRegistrazione = resultSet.getTimestamp("data_Registrazione");
                Timestamp dataUltimaModifica = resultSet.getTimestamp("data_Ultima_Modifica");
                int IDcarrello = resultSet.getInt("IDcarrello");
                int IDbiglietto = resultSet.getInt("IDbiglietto");
                String tipo_Biglietto = resultSet.getString("tipo");

                DettagliCarrello dettaglio = new DettagliCarrello(ID, costo, quantita, dataRegistrazione, dataUltimaModifica, IDcarrello, IDbiglietto, tipo_Biglietto);
                carrello.add(dettaglio);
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

        return carrello;
    }



    public void incrementaQuantita(int IDb, int IDc)
    {
        String query = "SELECT quantita FROM dettagli_carrello " +
                        "WHERE IDcarrello=? and IDbiglietto=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDc);
            statement.setInt(2, IDb);
            ResultSet resultSet = statement.executeQuery();     //quando usi select, si usa executequery

            if(!resultSet.next())
            {
                String query2 = "INSERT INTO dettagli_carrello (quantita, IDbiglietto, IDcarrello) " +
                                "VALUES (1, ?, ?)";

                PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);
                statement2.setInt(1, IDb);
                statement2.setInt(2, IDc);
                statement2.executeUpdate();
            }
            else
            {
                int quantita = resultSet.getInt("quantita") + 1;

                String query3 = "UPDATE dettagli_carrello SET quantita=?, data_Ultima_Modifica=CURRENT_TIMESTAMP() WHERE IDcarrello=? and IDbiglietto=?";

                try
                {
                    PreparedStatement statement3 = connessione.getConnection().prepareStatement(query3);
                    statement3.setInt(1, quantita);
                    statement3.setInt(2, IDc);
                    statement3.setInt(3, IDb);
                    statement3.executeUpdate();
                }
                catch (SQLException e)
                {
                    throw new RuntimeException(e);
                }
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
    }

    public void decrementaQuantita(int IDb, int IDc)
    {
        String query = "SELECT quantita FROM dettagli_carrello " +
                        "WHERE IDcarrello=? and IDbiglietto=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDc);
            statement.setInt(2, IDb);
            ResultSet resultSet = statement.executeQuery();     //quando usi select, si usa executequery

            if(resultSet.next())
            {
                if(resultSet.getInt("quantita")==1)
                {
                    String query2 = "DELETE FROM dettagli_carrello " +
                                    "WHERE IDcarrello=? AND IDbiglietto=?";

                    PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);
                    statement2.setInt(1, IDc);
                    statement2.setInt(2, IDb);
                    statement2.executeUpdate();
                }
                else
                {
                    int quantita = resultSet.getInt("quantita") - 1;

                    String query3 = "UPDATE dettagli_carrello SET quantita=?, data_Ultima_Modifica=CURRENT_TIMESTAMP() WHERE IDcarrello=? and IDbiglietto=?";

                    try
                    {
                        PreparedStatement statement3 = connessione.getConnection().prepareStatement(query3);
                        statement3.setInt(1, quantita);
                        statement3.setInt(2, IDc);
                        statement3.setInt(3, IDb);
                        statement3.executeUpdate();
                    }
                    catch (SQLException e)
                    {
                        throw new RuntimeException(e);
                    }
                }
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
    }

    public void aggiungiDettaglio(int IDb, int IDc, int quant)
    {
        String query = "SELECT quantita FROM dettagli_carrello " +
                "WHERE IDcarrello=? and IDbiglietto=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, IDc);
            statement.setInt(2, IDb);
            ResultSet resultSet = statement.executeQuery();     //quando usi select, si usa executequery

            if(!resultSet.next())
            {
                String query2 = "INSERT INTO dettagli_carrello (quantita, IDbiglietto, IDcarrello) " +
                        "VALUES (?, ?, ?)";

                PreparedStatement statement2 = connessione.getConnection().prepareStatement(query2);
                statement2.setInt(1, quant);
                statement2.setInt(2, IDb);
                statement2.setInt(3, IDc);
                statement2.executeUpdate();
            }
            else
            {
                int quantita = resultSet.getInt("quantita") + quant;

                String query3 = "UPDATE dettagli_carrello SET quantita=?, data_Ultima_Modifica=CURRENT_TIMESTAMP() WHERE IDcarrello=? and IDbiglietto=?";

                try
                {
                    PreparedStatement statement3 = connessione.getConnection().prepareStatement(query3);
                    statement3.setInt(1, quantita);
                    statement3.setInt(2, IDc);
                    statement3.setInt(3, IDb);
                    statement3.executeUpdate();
                }
                catch (SQLException e)
                {
                    throw new RuntimeException(e);
                }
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
    }

    public void eliminaDettaglio(int ID)
    {
        String query = "DELETE FROM dettagli_carrello WHERE ID=?";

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

    public void modificaDettaglio(int IDd, int quantita)
    {
        String query = "UPDATE dettagli_carrello SET quantita=?, data_Ultima_Modifica=CURRENT_TIMESTAMP() WHERE ID=?";

        try
        {
            PreparedStatement statement = connessione.getConnection().prepareStatement(query);
            statement.setInt(1, quantita);
            statement.setInt(2, IDd);
            statement.executeUpdate();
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
