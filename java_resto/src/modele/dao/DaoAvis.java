/*
 * DaoAvis
 * @author btssio
 * @version 15/04/2014
 */
package modele.dao;

import java.sql.*;
import java.util.*;
import modele.metier.Avis;

/**
 *
 * @author nicolas
 */
public class DaoAvis {
     public static List<Avis> selectAll() throws SQLException {
        List<Avis> lesAvis= new ArrayList<Avis>();
        Avis unAvis = null;
        ResultSet rs;
        PreparedStatement pstmt;
        Jdbc jdbc = Jdbc.getInstance();
        // préparer la requête
        String requete = "SELECT * FROM CLIENT";
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        rs = pstmt.executeQuery();
        while (rs.next()) {
            unAvis = DaoAvis.avisFromResultSet(rs);
            lesAvis.add(unAvis);
        }
        return lesAvis;
    }
 private static Avis avisFromResultSet(ResultSet rs) throws SQLException {
        Avis clt = null;
        String Avis = rs.getString("commentaire");
        return clt;
    }
}
