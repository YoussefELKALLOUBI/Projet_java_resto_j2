package modele.metier;


public class Avis {
    private int idR;   
    private int note;
    private String commentaire;
    private int idU;   

    public Avis(int idR, int note, String commentaire, int idU) {
        this.idR = idR;
        this.note = note;
        this.commentaire = commentaire;
        this.idU = idU;
    }

    public int getIdR() {
        return idR;
    }

    public void setIdR(int idR) {
        this.idR = idR;
    }

    public int getNote() {
        return note;
    }

    public void setNote(int note) {
        this.note = note;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public int getIdU() {
        return idU;
    }

    public void setIdU(int idU) {
        this.idU = idU;
    }
    
}
