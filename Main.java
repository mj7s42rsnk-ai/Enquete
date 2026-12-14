public class Main {
    
    public static void main(String[] args) {

        Suspect simone= new Suspect("Simone", new String[] {
            "- Expliquez-moi votre version car vous êtes la suspecte numéro 1 \n\n- Ce n’est pas moi j’étais au travail jusque 16h30 lorsque Daniel m’a appelé.",
            "- Vous n’avez pas badgé en sortant du travail aujourd’hui c’est étrange. \n\n- Mon mari est mort, j’étais simplement sous le choc."
        });

        Suspect daniel= new Suspect("Daniel", new String[] {
            "- Expliquez-moi comment vous l’avez retrouvé. \n- Quand je suis arrivé à 16h20 je l’ai retrouvé comme ça et il n’y avait personne.",
            "- Vous étiez déjà présent bien avant 16h20 étant donné que tout était rangé! \n\n- Euh… non… je n’ai rien à voir. Honnêtement, Simone est obsédée par moi. Je ne serais pas surpris que ce soit elle."
        });

        Suspect couple= new Suspect("Couple voisin", new String[] {
            "- Quand avez-vous vu Simon pour la dernière fois? Avez-vous remarqué un comportement étrange? \n\n- Nous l’avons visité entre 14h30 et 15h30 tout allait bien, tout était rangé.\n\n- Exactement il avait un comportement habituel.",
            "- Est-ce que Daniel était présent lors de votre visite? \n\n- On ne l’a pas vu mais tout était rangé.\n\n- Il avait l’habitude d’arriver vers 15h et de repartir vers 16h mais les horaires n’étaient pas fixes car il avait un double des clés."
        });

        Suspect[] suspects= {simone, daniel, couple};

        Enquete jeu = new Enquete(suspects);
        new Fenetre(jeu);
    }

}