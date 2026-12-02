
package testjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
public class testjdbc {

    public static void main(String[] args) {


        String url = "jdbc:mysql://localhost:3306/isimm_lab2";
        String user = "root";
        String password = "ayoub229";

        String sql = "SELECT * FROM students WHERE section = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            PreparedStatement pst = con.prepareStatement(sql);

            // Remplacer le premier ?
            pst.setString(1, "GL");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("section") + " " +
                                rs.getDouble("grade")
                );
            }
            rs.close();

        //ajoute

             sql = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";

             pst = con.prepareStatement(sql);

            pst.setString(1, "Ahmed");
            pst.setString(2, "GL");
            pst.setDouble(3, 13.5);

            int rows = pst.executeUpdate();

            System.out.println(rows + " étudiant ajouté !");

            //mis ajour
             sql = "UPDATE students SET grade = ? WHERE name = ?";

             pst = con.prepareStatement(sql);

            pst.setDouble(1, 16.0);
            pst.setString(2, "Ahmed");

             rows = pst.executeUpdate();

            System.out.println(rows + " étudiant modifié !");

            //delete ahmed
             sql = "DELETE FROM students WHERE name = ?";

             pst = con.prepareStatement(sql);

            pst.setString(1, "Ahmed");

             rows = pst.executeUpdate();

            System.out.println(rows + " étudiant supprimé !");

            pst.close();
            con.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }


    }
}
