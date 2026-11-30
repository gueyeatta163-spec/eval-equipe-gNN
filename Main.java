public class Main {

    public static void main(String[] args) {

        // 1. Création de la plateforme
        Plateforme p = new Plateforme();

        // 2. Création des comptes
        p.ajouter(new CompteStandard("771234567", "Awa Diop"));

        p.ajouter(new ComptePremium("781112233", "Moussa Fall"));

        p.ajouter(new CompteMarchand(
                "701234500",
                "Fatou Sarr",
                "Boutique Keur Fatou"
        ));

        p.ajouter(new CompteStandard(
                "761010101",
                "Ibrahima Ndiaye"
        ));

        // 3. Effectuer les dépôts
        p.rechercher("771234567").deposer(200000);

        p.rechercher("781112233").deposer(300000);

        p.rechercher("761010101").deposer(15000);

        // 4. Afficher les comptes
        for (Compte c : p.comptes()) {
            System.out.println(c);
        }

        // 5. Afficher le nombre de comptes
        System.out.println("Nombre de comptes : " + p.getNombre());

        // 6. Afficher les frais collectés
        System.out.println(
                "Frais collectes : "
                + Ussd.formaterMontant(p.getTotalFrais())
                + " FCFA"
        );
    }
}