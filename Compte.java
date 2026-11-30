public class Compte {

    private String numero;
    private String titulaire;
    private long solde;
    private static int nombreCrees;

    public Compte(String numero, String titulaire) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = 0;
        nombreCrees++;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public long getSolde() {
        return solde;
    }

    public void deposer(long montant) {
        if (montant > 0) {
            solde += montant;
        }
    }

    public boolean retirer(long montant) {
        if (montant > 0 && montant <= solde) {
            solde -= montant;
            return true;
        }
        return false;
    }

    public long frais(long montant) {
        return 0;
    }

    public long plafond() {
        return Long.MAX_VALUE;
    }

    public String type() {
        return "Standard";
    }

    @Override
    public String toString() {
        return "Compte : " + numero
                + ", Titulaire : " + titulaire
                + ", Solde : " + solde;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Compte autre = (Compte) obj;
        return numero.equals(autre.numero);
    }

    @Override
    public int hashCode() {
        return numero.hashCode();
    }

    public static int getNombreCrees() {
        return nombreCrees;
    }
}