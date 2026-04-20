import java.time.LocalDate;

public class EmployeFixe extends Employe {

    private double salairBase;
    private double primePer;

    public EmployeFixe(int id, String nom, String email,LocalDate dateEmbauche,  String departement, double salairBase, double primePer) {
        super( id,  nom, email, dateEmbauche,departement);
        this.salairBase = salairBase;
        this.primePer = primePer;
    }


    public double calculerSalaireBrut() {
        return salairBase + primePer;
    }

    public double calculerPrimeAnciennete() {
        double brut = calculerSalaireBrut();
        int anc = getAnciennete();

        if (anc < 2) return 0;
        if (anc <= 5) return brut * 0.05;
        return brut * 0.10;
    }
}