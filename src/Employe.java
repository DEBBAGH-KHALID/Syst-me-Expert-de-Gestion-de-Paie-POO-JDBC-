import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Employe implements Ipaye {

    protected int ID;
    protected String Nom;
    protected String Email;
    protected String Departement;
    protected LocalDate DateEmbauche;

    public Employe(int id, String nom, String email, LocalDate dateEmbauche, String departement) {
        this.ID = id;
        this.Nom = nom;
        this.Email = email;
        this.Departement = departement;
        this.DateEmbauche = dateEmbauche;
    }

    public int getAnciennete() {
        return (int) ChronoUnit.YEARS.between(DateEmbauche, LocalDate.now());
    }

    public String getDepartement() {
        return Departement;
    }
}