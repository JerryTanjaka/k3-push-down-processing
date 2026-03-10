package hei.DAO;

import hei.modele.Marque;
import hei.modele.PieceVendus;
import hei.modele.PieceVendusParMarque;
import hei.modele.PourcentageVente;
import hei.modele.Modele;

import hei.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    public List<PieceVendus> getPieceVendus() {
        DBConnection dbConnection = new DBConnection();
        List<PieceVendus> vendu = new ArrayList<>();
        String sql = """
                SELECT mv.marque,mv.modele,SUM(v.quantite) as nbrePiece
                FROM vente v
                JOIN piece_auto p ON p.id = v.id_piece_auto
                JOIN modele_voiture mv on p.id_modele_voiture = mv.id
                GROUP BY mv.marque,mv.modele
                """;
        try (Connection connection = dbConnection.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Marque marque = Marque.valueOf(resultSet.getString("marque"));
                Modele modele = Modele.valueOf(resultSet.getString("modele"));
                int nbrePiece = resultSet.getInt("nbrePiece");
                vendu.add(new PieceVendus(marque, modele, nbrePiece));
            }
            return vendu;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public PieceVendusParMarque getPieceVendusParMarque() {
        DBConnection dbConnection = new DBConnection();
        String sql = """
                SELECT
                    SUM(CASE WHEN mv.marque = 'KIA' THEN v.quantite ELSE 0 END) AS KIA,
                    SUM(CASE WHEN mv.marque = 'HYUNDAI' THEN v.quantite ELSE 0 END) AS HYUNDAI,
                    SUM(CASE WHEN mv.marque = 'DAEWOO' THEN v.quantite ELSE 0 END) AS DAEWOO
                FROM vente v
                JOIN piece_auto p ON p.id = v.id_piece_auto
                JOIN modele_voiture mv on p.id_modele_voiture = mv.id;
                """;
        try (Connection connection = dbConnection.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                int KIA = resultSet.getInt("KIA");
                int HYUNDAI = resultSet.getInt("HYUNDAI");
                int DAEWOO = resultSet.getInt("DAEWOO");
                return new PieceVendusParMarque(KIA, HYUNDAI, DAEWOO);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<PourcentageVente> getPourcentageParMarque() {
        List<PourcentageVente> result = new ArrayList<>();
        String sql = """
                SELECT
                    mv.marque,
                    (SUM(v.quantite) * 100.0 / (SELECT SUM(quantite) FROM Vente WHERE date < '2026-01-01')) AS pourcentage
                FROM vente v
                JOIN piece_auto pa ON v.id_piece_auto = pa.id [cite: 71, 72]
                JOIN modele_voiture mv ON pa.id_modele_voiture = mv.id
                WHERE v.date < '2026-01-01'
                GROUP BY mv.marque;
                """;
        DBConnection dbConnection = new DBConnection();
        try (Connection connection = dbConnection.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Marque marque = Marque.valueOf(resultSet.getString("marque"));
                double pourcentage = resultSet.getDouble("pourcentage");
                result.add(new PourcentageVente(marque, pourcentage));
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}