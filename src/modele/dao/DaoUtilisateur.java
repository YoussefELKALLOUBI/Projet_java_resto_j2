/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modele.dao;

import java.sql.*;
import java.util.*;
import modele.metier.Utilisateur;

/**
 *
 * @author tassador
 */
public class DaoUtilisateur {

    public static Utilisateur selectOneById(int idU) throws SQLException {

        Utilisateur unUser = null;
        ResultSet rs;
        PreparedStatement pstmt;
        Jdbc jdbc = Jdbc.getInstance();
        String requete = "SELECT * FROM utilisateur u WHERE idU=?";
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        pstmt.setInt(1, idU);

        rs = pstmt.executeQuery();
        while (rs.next()) {
            unUser = DaoUtilisateur.userFromResultSet(rs);

        }

        return unUser;

    }

    static Utilisateur userFromResultSet(ResultSet rs) throws SQLException {
        Utilisateur util = null;
        int idU = rs.getInt("idU");
        String mailU = rs.getString("mailU");
        String mdpU = rs.getString("mdpU");
        String pseudoU = rs.getString("pseudoU");
        int admin = rs.getInt("admin");
        util = new Utilisateur(idU, mailU, mdpU, pseudoU, admin);
        return util;
    }
}
