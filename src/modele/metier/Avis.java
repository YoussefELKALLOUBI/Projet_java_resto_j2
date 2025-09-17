package modele.metier;


public class Avis {
    private Restaurant Resto;  
    private int note;
    private String commentaire;
    private Utilisateur Util;   
    private int semaine;
    private java.util.Date date;
    private boolean masque;

    public Avis(int note, String commentaire, int semaine,java.util.Date date, boolean masque) {

        this.note = note;
        this.commentaire = commentaire;
        this.Resto=null;
        this.semaine = semaine;
        this.date = date;
        this.masque=masque;
        this.Util=null;

    }

    public int getSemaine() {
        return semaine;
    }

    public void setSemaine(int semaine) {
        this.semaine = semaine;
    }

    public java.util.Date getDate() {
        return date;
    }

    public void setDate(java.util.Date date) {
        this.date = date;
    }

      public Restaurant getResto() {
        return Resto;
    }


    public void setResto(Restaurant Resto) {
        this.Resto = Resto;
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

    public Utilisateur getUtil() {
        return Util;
    }


 public void setUtil(Utilisateur Util) {
        this.Util = Util;
    }

    public boolean isMasque() {
        return masque;
    }

    public void setMasque(boolean masque) {
        this.masque = masque;
    }


    @Override
    public String toString() {
          return "Avis{" + "IdR=" + Resto.getIdR() + ", note=" + note + ", commentaire=" + commentaire + ", IdU=" + Util.getIdU() + ", semaine=" + semaine + ", date=" + date + "masque="+masque+'}';
    }
    
}
