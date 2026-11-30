public class Parametres {

    public static final int GROUPE = 0;

    public static final int TAUX_FRAIS = 10 + GROUPE % 6;

    public static final long PLAFOND_RETRAIT =
            150000 + 10000 * (GROUPE % 8);

    public static final long SEUIL_PREMIUM = 50000;

    public static final int CAPACITE = 20;
}