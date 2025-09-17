package controleur;

import java.awt.event.*;
import static java.lang.Integer.parseInt;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import modele.dao.DaoAvis;
import modele.dao.DaoRestaurant;
import modele.dao.DaoUtilisateur;
import modele.metier.Avis;
import modele.metier.Utilisateur;
import modele.metier.Restaurant;
import vue.VueLesAvis;

public class CtrlLesAvis implements WindowListener, ActionListener {

    private VueLesAvis vue;         // LA VUE
    private CtrlPrincipal ctrlPrincipal;
    private List<Avis> lesAvis;  //la liste
    private Utilisateur leUtil;
    private Restaurant leResto;

    public CtrlLesAvis(VueLesAvis vue, CtrlPrincipal ctrl) {
        this.vue = vue;
        // le contrôleur écoute la vue
        this.ctrlPrincipal = ctrl;
        this.vue.addWindowListener(this);
        this.vue.getJButtonSearchByWeek().addActionListener(this);
        this.vue.getJButtonSearchByDate().addActionListener(this);
        this.vue.getJTextFieldSearchByWeek().addActionListener(this);
        this.vue.getJButtonAfficherTout().addActionListener(this);
        this.vue.getJButtonMasque().addActionListener(this);
        // préparer l'état iniitial de la vue
          try {
                    lesAvis = DaoAvis.selectAllForUser();
                } catch (SQLException ex) {
                    Logger.getLogger(CtrlLesAvis.class.getName()).log(Level.SEVERE, null, ex);
                }
        afficherLesAvis(lesAvis);
    }

    // méthodes publiques
    public final void afficherLesAvis() {
        Utilisateur leUtil = null;
        Restaurant leResto = null;
        List<Avis> lesAvis = null;
        try {
            lesAvis = DaoAvis.selectAll();
            getVue().getModeleTableAvis().setRowCount(0);
            String[] titresColonnes = {"PseudoU", "NomR", "Note", "Commentaires", "Semaine", "Date"};
            getVue().getModeleTableAvis().setColumnIdentifiers(titresColonnes);
            String[] ligneDonnees = new String[255];
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            for (Avis unAvis : lesAvis) {
                leResto = unAvis.getResto();
                leUtil = unAvis.getUtil();
                ligneDonnees[0] = leUtil.getPseudoU();
                ligneDonnees[1] = leResto.getNom();
                ligneDonnees[2] = String.valueOf(unAvis.getNote());
                ligneDonnees[3] = unAvis.getCommentaire();
                ligneDonnees[4] = String.valueOf(unAvis.getSemaine());
                ligneDonnees[5] = sdf.format(unAvis.getDate());

                getVue().getModeleTableAvis().addRow(ligneDonnees);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vue, "CtrlLesAvis - échec de sélection des Avis: " + ex);

        }
    }

    private final void afficherLesAvis(List<Avis> lesAvis) {
         Utilisateur leUtil = null;
        Restaurant leResto = null;
        getVue().getModeleTableAvis().setRowCount(0);
        String[] titresColonnes = {"PseudoU", "NomR", "Note", "Commentaires", "Semaine","Date"};
        getVue().getModeleTableAvis().setColumnIdentifiers(titresColonnes);
        String[] ligneDonnees = new String[255];
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (Avis unAvis : lesAvis) {
            leResto = unAvis.getResto();
            leUtil = unAvis.getUtil();
            ligneDonnees[0] = leUtil.getPseudoU();
            ligneDonnees[1] = leResto.getNom();
            ligneDonnees[2] = String.valueOf(unAvis.getNote());
            ligneDonnees[3] = unAvis.getCommentaire();
            ligneDonnees[4] = String.valueOf(unAvis.getSemaine());
            ligneDonnees[5] = sdf.format(unAvis.getDate());
            getVue().getModeleTableAvis().addRow(ligneDonnees);
        }
    }

    private void quitter() {
        // Confirmer avant de quitter
        int rep = JOptionPane.showConfirmDialog(null, "Quitter l'application\nEtes-vous sûr(e) ?", "Quitter !", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (rep == JOptionPane.YES_OPTION) {
            // mettre fin à l'application
            System.exit(0);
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
    public void windowOpened(WindowEvent e) {
    }

    @Override
    public void windowClosing(WindowEvent e) {
        quitter();
    }

    @Override
    public void windowClosed(WindowEvent e) {
    }

    @Override
    public void windowIconified(WindowEvent e) {
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    @Override
    public void windowActivated(WindowEvent e) {
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource().equals(vue.getJButtonSearchByWeek()) || e.getSource().equals(vue.getJTextFieldSearchByWeek())) {
            int saisie = parseInt(vue.getJTextFieldSearchByWeek().getText());
            List<Avis> lesAvis = null;
            try {
                lesAvis = DaoAvis.selectAllByWeek(saisie);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(getVue(), "CtrlLesAdresses - échec de sélection des avis");
            }
            afficherLesAvis(lesAvis);
        } else {
            if (e.getSource().equals(vue.getJButtonSearchByDate()) || e.getSource().equals(vue.getJDateChooser())) {
                Date date = new Date();
                date = vue.getJDateChooser().getDate();
                //SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                List<Avis> lesAvis = null;
                try {
                    lesAvis = DaoAvis.selectAllByDate(date);
                } catch (SQLException ex) {
                    Logger.getLogger(CtrlLesAvis.class.getName()).log(Level.SEVERE, null, ex);
                }
                afficherLesAvis(lesAvis);
            }
             if (e.getSource().equals(vue.getJButtonAfficherTout())) {
                  afficherLesAvis();
             }
               if (e.getSource().equals(vue.getJButtonMasque())) {
                try {
                    lesAvis = DaoAvis.selectAllForUser();
                } catch (SQLException ex) {
                    Logger.getLogger(CtrlLesAvis.class.getName()).log(Level.SEVERE, null, ex);
                }
                  afficherLesAvis(lesAvis);
             }
                 

        }
    }
    }
