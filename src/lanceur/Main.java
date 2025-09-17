package lanceur;

import modele.dao.Jdbc;
import vue.*;
import controleur.*;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Lancement de l'application
 * @author nbourgeois
 * @version 2020
 * Initialisations : connexion à la base de données, instanciation des contrôleurs et des vues
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws ClassNotFoundException {
//        Jdbc.creer("oracle.jdbc.driver.OracleDriver", "jdbc:oracle:thin:", "@localhost:1521:XE", "", "btssio", "btssio");
        Jdbc.creer("jdbc:mysql://91.160.18.96:3306/", "lblatz_resto", "lblatz", "a85ick");
        try {
            Jdbc.getInstance().connecter();
            CtrlPrincipal leControleurPrincipal = new CtrlPrincipal();

            // instanciation contrôleur et vue sur la liste des adresses
            VueAuthentification vueAuthentification = new VueAuthentification();
            CtrlAuthentification ctrlAuthentification = new CtrlAuthentification (vueAuthentification, leControleurPrincipal);
            leControleurPrincipal.setCtrlAuthentification(ctrlAuthentification);
            
            // instanciation contrôleur et vue sur la liste des avis
            VueLesAvis laVueLesAvis = new VueLesAvis();
            CtrlLesAvis leControleurLesAvis = new CtrlLesAvis(laVueLesAvis, leControleurPrincipal);
            leControleurPrincipal.setLeCtrlLesAvis(leControleurLesAvis);
            // afficher la vue initiale
            vueAuthentification.setVisible(true);
            //laVueLesAvis.setVisible(true);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Main - échec de connexion :"+ ex.getMessage());
        }
    }

}
