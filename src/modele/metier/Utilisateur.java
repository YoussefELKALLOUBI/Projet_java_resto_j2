/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modele.metier;

/**
 *
 * @author yanou
 */
public class Utilisateur {
    private int idU;
    private String mailU;
    private String mdpU;
    private String pseudoU;
    private int role;
    
    public Utilisateur(int idU, String mailU, String mdpU, String pseudoU,int role) {
        this.idU = idU;
        this.mailU = mailU;
        this.mdpU = mdpU;
        this.pseudoU = pseudoU;
        this.role= role ;
    }

    public int getIdU() {
        return idU;
    }

    public void setIdU(int idU) {
        this.idU = idU;
    }

    public String getMailU() {
        return mailU;
    }

    public void setMailU(String mailU) {
        this.mailU = mailU;
    }

    public String getMdpU() {
        return mdpU;
    }

    public void setMdpU(String mdpU) {
        this.mdpU = mdpU;
    }

    public String getPseudoU() {
        return pseudoU;
    }

    public void setPseudoU(String pseudoU) {
        this.pseudoU = pseudoU;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }
}
