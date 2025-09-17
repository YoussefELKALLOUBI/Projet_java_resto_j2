/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modele.dao;

import java.sql.*;
import java.util.*;
import modele.metier.Restaurant;

/**
 *
 * @author tassador
 */
public class DaoRestaurant {

    public static Restaurant selectOneById(int IdR) throws SQLException {

        Restaurant unResto = null;
        ResultSet rs;
        PreparedStatement pstmt;
        Jdbc jdbc = Jdbc.getInstance();
        String requete = "SELECT * FROM resto r WHERE idR=?";
        pstmt = jdbc.getConnexion().prepareStatement(requete);
        pstmt.setInt(1, IdR);

        rs = pstmt.executeQuery();
        while (rs.next()) {
            unResto = DaoRestaurant.restoFromResultSet(rs);
        }
        return unResto;
    }

    static Restaurant restoFromResultSet(ResultSet rs) throws SQLException {
        Restaurant rst = null;
        int idR = rs.getInt("idR");
        String nom = rs.getString("nomR");
        int num = rs.getInt("numAdrR");
        String voie = rs.getString("voieAdrR");
        int cp = rs.getInt("cpR");
        String ville = rs.getString("villeR");
        float lat = rs.getFloat("latitudeDegR");
        float longi = rs.getFloat("longitudeDegR");
        String desc = rs.getString("descR");
        String hor = rs.getString("horairesR");
        rst = new Restaurant(idR, nom, num, voie, cp, ville, lat, longi, desc, hor);
        return rst;
    }

}
