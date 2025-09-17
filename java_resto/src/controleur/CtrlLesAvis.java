package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.JOptionPane;
import modele.dao.DaoAvis;
import modele.metier.Avis;
import vue.VueLesAvis;
/**
 * @author nbourgeois
 * @version octobre 2014
 */
public class CtrlLesAvis  implements WindowListener, ActionListener {

    private VueLesAvis vue;         // LA VUE
    private CtrlPrincipal ctrlPrincipal;

    public CtrlLesAvis(VueLesAvis vue, CtrlPrincipal ctrl) {
        this.vue = vue;
        this.ctrlPrincipal = ctrl;
        // le contrôleur écoute la vue
        this.vue.addWindowListener(this);
        // préparer l'état iniitial de la vue
        afficherLesAvis();
    }

    // méthodes publiques
    public final void afficherLesAvis() {
         List<Avis> lesClients = null;
        try {
            lesClients = DaoAvis.selectAll();
            getVue().getModeleTableAvis().setRowCount(0);
            String[] titresColonnes = {"Commentaires"};
            getVue().getModeleTableAvis().setColumnIdentifiers(titresColonnes);
            String[] ligneDonnees = new String[3];
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            for (Avis unAvis : lesClients) {
                ligneDonnees[0] = unAvis.getCommentaire();
                getVue().getModeleTableAvis().addRow(ligneDonnees);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(getVue(), "CtrlLesClients - échec de sélection des Avis");
        }

    }


    // ACCESSEURS et MUTATEURS
    
    public VueLesAvis getVue() {
        return vue;
    }

    public void setVue(VueLesAvis vue) {
        this.vue = vue;
    }
    
    // REACTIONS EVENEMENTIELLES
    @Override
    public void windowOpened(WindowEvent e) {    }

    @Override
    public void windowClosing(WindowEvent e) { 
    }

    @Override
    public void windowClosed(WindowEvent e) {    }

    @Override
    public void windowIconified(WindowEvent e) {    }

    @Override
    public void windowDeiconified(WindowEvent e) {    }

    @Override
    public void windowActivated(WindowEvent e) {    }

    @Override
    public void windowDeactivated(WindowEvent e) {   }

    @Override
    public void actionPerformed(ActionEvent e) {
    }
    
    

}
