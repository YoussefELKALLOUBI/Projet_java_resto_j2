package controleur;

import javax.swing.JOptionPane;
import vue.*;

public class CtrlPrincipal {


    CtrlAuthentification ctrlAuthentification;
    private CtrlLesAvis leCtrlLesAvis;
    private VueLesAvis laVueLesAvis;
    
    public CtrlLesAvis getLeCtrlLesAvis(){
        return leCtrlLesAvis;
    }
    
    public void setLeCtrlLesAvis(CtrlLesAvis leCtrlLesAvis){
        this.leCtrlLesAvis = leCtrlLesAvis;
    }
    
    public VueLesAvis getLaVueLesAvis(){
        return laVueLesAvis;
    }
    
    public void setLaVueLesAvis (VueLesAvis laVueLesAvis){
        this.laVueLesAvis = laVueLesAvis;
    }
    
    public void AfficherLesAvis(){
        this.leCtrlLesAvis.getVue().setVisible(true);
        this.ctrlAuthentification.getVue().setVisible(false);
    }

    
    public void quitterApplication() {
        // Confirmer avant de quitter
        int rep = JOptionPane.showConfirmDialog(null, "Quitter l'application\nEtes-vous sûr(e) ?", "AGENCEB", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (rep == JOptionPane.YES_OPTION) {
            // mettre fin à l'application
            System.exit(0);
        }
    }    
    
    public CtrlAuthentification getCtrlAuthentification() {
        return ctrlAuthentification;
    }

    public void setCtrlAuthentification(CtrlAuthentification ctrlAuthentification) {
        this.ctrlAuthentification = ctrlAuthentification;
    }    
    
}
