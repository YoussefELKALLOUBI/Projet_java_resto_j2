/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import modele.dao.Jdbc;
import vue.VueAuthentification;
import modele.dao.Jdbc;
import modele.dao.LoginDao;
import modele.metier.LoginBean;
import vue.VueLesAvis;

/**
 *
 * @author yelkalloubi1@jolsio.net
 */
public class CtrlAuthentification implements WindowListener, ActionListener {

    private VueAuthentification vue; // LA VUE
    private CtrlPrincipal ctrlPrincipal;
    private VueLesAvis vueAvis; // LA VUE

    public CtrlAuthentification(VueAuthentification vue, CtrlPrincipal ctrl) throws SQLException, ClassNotFoundException {
        this.vue = vue;
        this.ctrlPrincipal = ctrl;
        // le contrôleur écoute la vue
        this.vue.addWindowListener(this);
        this.vue.getjTextFieldLogin().addActionListener(this);
        this.vue.getjPasswordFieldPWD().addActionListener(this);
        this.vue.getjButtonConnect().addActionListener(this);
//        String login="Ramesh";
//        String mdp="Ramesh";
        String login = vue.getjTextFieldLogin().getText();
        String mdp = vue.getjPasswordFieldPWD().getText();
        //loginForm(login, mdp);
        LoginBean loginB = new LoginBean();
        LoginDao loginDao = new LoginDao();
        if ((login.isEmpty()) && (mdp.isEmpty())) {
            System.out.println("Aucun mdp n'est inséré");
        }
    }

    /**
     * Quitter l'application, après demande de confirmation
     */
    private void quitter() {
        ctrlPrincipal.quitterApplication();
    }

    // ACCESSEURS et MUTATEURS
    public VueAuthentification getVue() {
        return vue;
    }

    public void setVue(VueAuthentification vue) {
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
        if (e.getSource().equals(vue.getjButtonConnect())) {
            LoginBean loginB = new LoginBean();
            LoginDao loginDao = new LoginDao();
            String login = vue.getjTextFieldLogin().getText();
            String mdp = vue.getjPasswordFieldPWD().getText();
            
            // Create MessageDigest instance for MD5
            MessageDigest md = null;
            try {
                md = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException ex) {
                Logger.getLogger(CtrlAuthentification.class.getName()).log(Level.SEVERE, null, ex);
            }
            // Add password bytes to digest
            md.update(mdp.getBytes());
            // Get the hash's bytes
            byte[] bytes = md.digest();
            // This bytes[] has bytes in decimal format. Convert it to hexadecimal format
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bytes.length; i++) {
                sb.append(Integer.toString((bytes[i] & 0xff) + 0x100, 16).substring(1));
            }
            // Get complete hashed password in hex format
            mdp = sb.toString();

            System.out.println("le chiffrement du mot de passe : " + mdp);
            loginB.setUsername(login);
            loginB.setPassword(mdp);

            boolean status = false;
            try {
                status = loginDao.validate(loginB);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(CtrlAuthentification.class.getName()).log(Level.SEVERE, null, ex);
            }
            if (status) {
                System.out.println("<h1>You have logined successfully</h1>");
                vue.getJLabelFailed().setText("");
                ctrlPrincipal.AfficherLesAvis();
            } else {
                vue.getJLabelFailed().setText("Mot de passe ou username invalide ");
                vue.getJLabelFailed().setSize(5, 5);
            }
        }
    }

    private void printSQLException(SQLException e) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
