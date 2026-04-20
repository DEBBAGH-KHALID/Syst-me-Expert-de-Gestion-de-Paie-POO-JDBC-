import java.time.LocalDate;

public class Employeehoraire extends Employe {

    private double tauxHorai;
    private int heuresTravail;

    public Employeehoraire(int id, String nom, String email, LocalDate dateEmbauche, String departement, double tauxHorai, int heuresTravail) {
        super( id,  nom,  email,  dateEmbauche,  departement);
        this.tauxHorai = tauxHorai;
        this.heuresTravail = heuresTravail;
    }

    public double calculerSalaireBrut() {
        int heuresNormales = Math.min(heuresTravail, 180);
        int heuresSup = Math.max(0, heuresTravail - 180);

        return (heuresNormales * tauxHorai)
                + (heuresSup * tauxHorai * 1.25);
    }

    public double calculerPrimeAnciennete() {
        double brut = calculerSalaireBrut();
        int anc = getAnciennete();

        if (anc < 2) return 0;
        if (anc <= 5) return brut * 0.05;
        return brut * 0.10;
    }
}