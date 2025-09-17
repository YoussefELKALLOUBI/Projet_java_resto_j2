/*
 * DaoAvis
 * @author btssio
 * @version 15/04/2014
 */
package modele.dao;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import modele.metier.Avis;
import modele.metier.Restaurant;
import modele.metier.Utilisateur;
import java.util.Date;

/**
 *
 * @author nicolas
 */
public class DaoAvis {

    public static List<Avis> selectAll() throws SQLException {
        List<Avis> lesAvis = new ArrayList<Avis>();
        Avis unAvis = null;
        ResultSet rs;
        PreparedStatement pstmt;
        Jdbc jdbc = Jdbc.getInstance();
        // préparer la requête
        String requete = "SELECT * FROM critiquer C INNER JOIN resto R ON R.idR = C.idR INNER JOIN utilisateur U ON U.idU = C.idU Order BY date DESC";
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        rs = pstmt.executeQuery();
        while (rs.next()) {
            unAvis = DaoAvis.avisFromResultSet(rs);
            lesAvis.add(unAvis);
        }
        return lesAvis;
    }
    
    public static List<Avis> selectAllForUser() throws SQLException {
        List<Avis> lesAvis = new ArrayList<Avis>();
        Avis unAvis = null;
        ResultSet rs;
        PreparedStatement pstmt;
        Jdbc jdbc = Jdbc.getInstance();
        // préparer la requête
        String requete = "SELECT * FROM critiquer C INNER JOIN resto R ON R.idR = C.idR INNER JOIN utilisateur U ON U.idU = C.idU WHERE masque = false Order BY date DESC";
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        rs = pstmt.executeQuery();
        while (rs.next()) {
            unAvis = DaoAvis.avisFromResultSet(rs);
            lesAvis.add(unAvis);
        }
        return lesAvis;
    }

    private static Avis avisFromResultSet(ResultSet rs) throws SQLException {
        Avis av = null;
        int idR = rs.getInt("idR");
        int note = rs.getInt("note");
        String com = rs.getString("commentaire");
        int idU = rs.getInt("idU");
        int sem = rs.getInt("semaine");
        java.sql.Date date = rs.getDate("date");
        boolean masque = rs.getBoolean("masque");
        av = new Avis(note, com, sem, DaoAvis.toUtilDate(date),masque);
        Utilisateur utl = DaoUtilisateur.selectOneById(idU);
        av.setUtil(utl);
        Restaurant resto = DaoRestaurant.selectOneById(idR);
        av.setResto(resto);
        return av;
    }

    public static java.util.Date toUtilDate(java.sql.Date uneDate) {
        return new java.util.Date(uneDate.getTime());
    }


    public static List<Avis> selectAllByWeek(int saisie) throws SQLException {
        List<Avis> lesAvis = new ArrayList<Avis>();
        Avis unAvis = null;
        ResultSet rs;
        PreparedStatement pstmt;
        Jdbc jdbc = Jdbc.getInstance();
        // préparer la requête
        String requete = "SELECT * FROM critiquer C INNER JOIN resto R ON R.idR = C.idR INNER JOIN utilisateur U ON U.idU = C.idU where semaine =? Order BY date DESC";
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        pstmt.setInt(1, saisie);
        rs = pstmt.executeQuery();
        while (rs.next()) {
            unAvis = DaoAvis.avisFromResultSet(rs);
            lesAvis.add(unAvis);
        }
        return lesAvis;
    }

    public static List<Avis> selectAllByDate(Date date) throws SQLException {
        List<Avis> lesAvis = new ArrayList<Avis>();
        Avis unAvis = null;
        ResultSet rs;
        PreparedStatement pstmt;
        Jdbc jdbc = Jdbc.getInstance();
        // préparer la requête
        String requete = "SELECT * FROM critiquer C INNER JOIN resto R ON R.idR = C.idR INNER JOIN utilisateur U ON U.idU = C.idU where date =? Order BY date DESC";
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        java.sql.Date sqlDate = new java.sql.Date(date.getTime());
        pstmt.setDate(1, sqlDate);
        rs = pstmt.executeQuery();
        while (rs.next()) {
            unAvis = DaoAvis.avisFromResultSet(rs);
            lesAvis.add(unAvis);
        }
        return lesAvis;
    }
    public static List<Avis> selectNonMasqueByWeek(int saisie) throws SQLException {
        List<Avis> lesAvis = new ArrayList<Avis>();
        Avis unAvis = null;
        ResultSet rs;
        PreparedStatement pstmt;
        Jdbc jdbc = Jdbc.getInstance();
        // préparer la requête
        String requete = "SELECT * FROM critiquer C INNER JOIN resto R ON R.idR = C.idR INNER JOIN utilisateur U ON U.idU = C.idU where semaine =? AND masque= false Order BY date DESC";
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        pstmt.setInt(1, saisie);
        rs = pstmt.executeQuery();
        while (rs.next()) {
            unAvis = DaoAvis.avisFromResultSet(rs);
            lesAvis.add(unAvis);
        }
        return lesAvis;
    }

    public static List<Avis> selectNonMasqueByDate(Date date) throws SQLException {
        List<Avis> lesAvis = new ArrayList<Avis>();
        Avis unAvis = null;
        ResultSet rs;
        PreparedStatement pstmt;
        Jdbc jdbc = Jdbc.getInstance();
        // préparer la requête
        String requete = "SELECT * FROM critiquer C INNER JOIN resto R ON R.idR = C.idR INNER JOIN utilisateur U ON U.idU = C.idU where date =? AND masque= false  Order BY date DESC";
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        java.sql.Date sqlDate = new java.sql.Date(date.getTime());
        pstmt.setDate(1, sqlDate);
        rs = pstmt.executeQuery();
        while (rs.next()) {
            unAvis = DaoAvis.avisFromResultSet(rs);
            lesAvis.add(unAvis);
        }
        return lesAvis;
    }
     public static Avis Delete(Object pseudoU, Object nomR) throws SQLException{
        Avis unAvis= null;
        PreparedStatement pstmt;
        ResultSet rs;
        Jdbc jdbc= Jdbc.getInstance();
        String requete ="DELETE C.* FROM critiquer C INNER JOIN resto R ON R.idR = C.idR INNER JOIN utilisateur U ON U.idU = C.idU WHERE U.pseudoU = "+"'"+pseudoU+"'"+" AND R.nomR = "+'"'+nomR+'"';
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        pstmt.executeUpdate();
        return unAvis;
     }
     public static Avis Masquer(Object pseudoU,Object nomR) throws SQLException {
        Avis unAvis= null;
        PreparedStatement pstmt;
        ResultSet rs;
        Jdbc jdbc = Jdbc.getInstance();
        String requete = "UPDATE critiquer C  INNER JOIN resto R ON R.idR = C.idR INNER JOIN utilisateur U ON U.idU = C.idU SET masque=true WHERE U.pseudoU = "+"'"+pseudoU+"'"+" AND R.nomR = "+'"'+nomR+'"';
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        pstmt.executeUpdate();
        return unAvis;
    }
}
