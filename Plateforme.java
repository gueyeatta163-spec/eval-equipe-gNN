public class Plateforme {

    private Compte[] comptes;
    private int nombre;

    private String[] journal;
    private int nombreJournal;

    private long totalFrais;

    public Plateforme() {
        comptes = new Compte[Parametres.CAPACITE];
        nombre = 0;

        journal = new String[100];
        nombreJournal = 0;

        totalFrais = 0;
    }

    public void ajouter(Compte compte) {
        if (compte != null && nombre < comptes.length) {
            comptes[nombre] = compte;
            nombre++;
            enregistrer("Ajout du compte : " + compte.getNumero());
        }
    }

    public Compte rechercher(String numero) {
        for (int i = 0; i < nombre; i++) {
            if (comptes[i].getNumero().equals(numero)) {
                return comptes[i];
            }
        }
        return null;
    }

    public Compte[] comptes() {
        Compte[] resultat = new Compte[nombre];

        for (int i = 0; i < nombre; i++) {
            resultat[i] = comptes[i];
        }

        return resultat;
    }

    public int getNombre() {
        return nombre;
    }

    public long getTotalFrais() {
        return totalFrais;
    }

    private void enregistrer(String operation) {
        if (nombreJournal < journal.length) {
            journal[nombreJournal] = operation;
            nombreJournal++;
        }
    }
}