public class Suspect {

    private String nom;
    private String[] dialogues;
    private boolean dejaInterroge=false;

    public Suspect(String nom, String[] dialogues) {
        this.nom=nom;
        this.dialogues=dialogues;

    }

    public String getNom() {
        return nom;
    }

    public String[] getDialogues() {
        return dialogues;
    }
    
    public boolean isInterroge() {
        return dejaInterroge;
    }

    public void setInterroge(boolean v_f) {
        this.dejaInterroge=v_f;
    }
}