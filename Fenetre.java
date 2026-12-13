import javax.swing.*;
import java.awt.*;

public class Fenetre extends JFrame {
    private Enquete enquete;
    private JTextArea zoneTexte;
    private JButton[] boutons = new JButton[3];
    private String etape= "DEBUT";

    public Fenetre(Enquete enquete) {
        this.enquete=enquete;
        setTitle("Qui est coupable ?");
        setSize(800,600);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        zoneTexte= new JTextArea();
        zoneTexte.setEditable(false);
        zoneTexte.setLineWrap(true);
        zoneTexte.setWrapStyleWord(true);
        add(zoneTexte, BorderLayout.CENTER);

        JPanel panneauBoutons = new JPanel(new GridLayout(1,3));
        for (int i=0 ; i<3 ; i++) {
            final int index=i;
            boutons[i]= new JButton();
            boutons[i].addActionListener(e -> clic(index));
            panneauBoutons.add(boutons[i]);
        }
        add(panneauBoutons, BorderLayout.SOUTH);

        debut();
        setVisible(true);
    }

    public void debut() {
        zoneTexte.setText(enquete.getContexte());
        boutons[0].setVisible(true);
        boutons[0].setText("OK");
        boutons[1].setVisible(false);
        boutons[2].setVisible(false);
    }

    public void afficherChoixSuspect() {
        etape="CHOIX";
        zoneTexte.setText("Interroger les suspects");
        
        for (int i=0; i<3; i++) {
            boutons[i].setVisible(true);
            boutons[i].setText(enquete.getSuspects()[i].getNom());
            boutons[i].setEnabled(!enquete.getSuspects()[i].isInterroge());
        }
    }

    public void afficherDialogue(Suspect s) {
        zoneTexte.setText(s.getDialogues()[enquete.getPhase()-1]);

        etape="DIALOGUE";

        boutons[0].setEnabled(true);
        boutons[0].setText("OK");
        boutons[1].setVisible(false);
        boutons[2].setVisible(false);

    }

    public void afficherIndices() {
        etape="INDICES";

        zoneTexte.setText(enquete.getIndices());

        boutons[0].setText("OK");
        boutons[1].setVisible(false);
        boutons[2].setVisible(false);
    }

    public void afficherAccuse() {
        etape="ACCUSATION";
        zoneTexte.setText("Qui est le coupable ?");

        for (int i =0;i<3;i++){boutons[i].setEnabled(true); boutons[i].setVisible(true);}
        boutons[0].setText("Simone");
        boutons[1].setText("Daniel");
        boutons[2].setText("Daniel et Simone");

    }

    public void fin(boolean trouve) {

        if (trouve) {
            zoneTexte.setText(enquete.getVictoire());

            for (int i=0; i<3;i++) {boutons[i].setVisible(false);}
        } else {
            zoneTexte.setText(enquete.getDefaite());
            etape="FIN";
            boutons[0].setVisible(true);
            boutons[0].setText("Réessayer");
            boutons[1].setVisible(false);
            boutons[2].setVisible(false);
        }
    }

    public void clic(int index) {

        if (etape.equals("DEBUT")) {
            afficherChoixSuspect();
        } else if (etape.equals("CHOIX")) {
            Suspect s = enquete.getSuspects()[index];
            s.setInterroge(true);
            afficherDialogue(s);
        } else if (etape.equals("DIALOGUE")) {

            if (enquete.tousInterroges()) {

                if (enquete.getPhase() == 1) {

                    enquete.setPhase(2);
                    for (int i = 0; i < 3; i++) {
                        enquete.getSuspects()[i].setInterroge(false);
                    }
                    afficherIndices();

                } else {
                    afficherAccuse();
                }
            } else {
                afficherChoixSuspect();
            }
        } else if (etape.equals("INDICES")) {
            afficherChoixSuspect();
        } else if (etape.equals("ACCUSATION")) {
            String choix = boutons[index].getText();
            boolean gagne = enquete.verifierCoupable(choix);
            fin(gagne);
        } else if (etape.equals("FIN")) {
            afficherAccuse();
        }
    }

}
