public class ComptePremium extends CompteStandard {

    // Constructeur
    public ComptePremium(String numero, String titulaire) {
        super(numero, titulaire);
    }

    // Calcul des frais
    @Override
    public long frais(long montant) {
        if (montant <= Parametres.SEUIL_PREMIUM) {
            return 0;
        }

        return super.frais(montant) / 2;
    }

    // Plafond de retrait
    @Override
    public long plafond() {
        return super.plafond() * 2;
    }

    // Type de compte
    @Override
    public String type() {
        return "PRM";
    }
}