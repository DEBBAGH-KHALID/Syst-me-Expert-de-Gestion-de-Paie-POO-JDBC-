import java.sql.Connection;
import java.time.LocalDate;
class Main{


            public static void main(String[] args) {

                Employe e = new EmployeFixe(
                        1, "khalid", "khalid.debbagh20@mail.com", "IT",
                        LocalDate.of(2004, 1, 10),
                        5000, 1000
                );

                System.out.println(e.calculerNetAPayer());
            }
        }



