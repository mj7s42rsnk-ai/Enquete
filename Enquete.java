public class Enquete {

    private Suspect[] suspects;
    private int phase=1;
    private String contexte="Simon (46 ans 1m75) est mort. On croirait à une mort naturelle. La police indique que le corps est chaud mais que la maison est bien chauffée, ce qui invalide les calculs. \nLes suspects sont: Simone (43 ans, 1m60) sa femme, Daniel (46 ans, 1m85) l'homme de ménage et le couple voisin Amélie et Guillaume (65 et 74 ans)";
    private String indices="Rapport du médecin légiste:\nLa mort est due à un coup fatal sur le haut de la tête. \n\nBadge entreprise:\nEntrées: Margaux (9h34), Simone (9h56), Adrien (9h58).\nSorties: Margaux(16h45), Adrien (16h53)\n\nNote retrouvée chez le couple:\n\"Je détruirai tout ce qui t’empêche de m’aimer publiquement !\"";
    private String victoire="Bravo, tu as gagné Daniel était obsédé par Simone et pensait qu'en tuant son mari elle allait l'aimer.";
    private String defaite="Non, raisonnes encore un peu";


    public Enquete(Suspect[] suspects) {
        this.suspects=suspects;
    }

    public String getContexte(){
        return contexte;
    }

    public String getIndices(){
        return indices;
    }

    public String getVictoire(){
        return victoire;
    }

    public String getDefaite(){
        return defaite;
    }

    public Suspect[] getSuspects() {
        return suspects;
    }

    public int getPhase() {
        return phase;
    }
    
    public void setPhase(int ph) {
        phase=ph;
        for (Suspect suspect : suspects) {
            suspect.setInterroge(false);
        }
    }

    public boolean tousInterroges() {
        for (Suspect suspect : suspects) {
            if (suspect.isInterroge()) {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }

    public boolean verifierCoupable(String nom) {
        if (nom.equals("Daniel")) {
            return true;
        } else {
            return false;
        }
    }
}