public class CompteMarchand extends Compte {

    private String enseigne;

    // Constructeur
    public CompteMarchand(String numero, String titulaire, String enseigne) {
        super(numero, titulaire);
        this.enseigne = enseigne;
    }

    // Accesseur
    public String getEnseigne() {
        return enseigne;
    }

    // Calcul des frais
    @Override
    public long frais(long montant) {
        return montant * Parametres.TAUX_FRAIS / 2000;
    }

    // Plafond de retrait
    @Override
    public long plafond() {
        return super.plafond() * 5;
    }

    // Type de compte
    @Override
    public String type() {
        return "MAR";
    }

    // Affichage du compte
    @Override
    public String toString() {
        return super.toString() + " (" + enseigne + ")";
    }
}