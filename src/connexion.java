import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
class Connexion {

        public void connecter(){


            String url = "jdbc:mysql://localhost:3306/bddjava";
            String user = "root";
            String password = "";

            try {

                Connection conn = DriverManager.getConnection(url, user, password);

                System.out.println(" Connexion réussie !");


                conn.close();

            } catch (SQLException e) {
                System.out.println(" Erreur de connexion");
                e.printStackTrace();
            }
        }
    }

