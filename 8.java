import java.sql.*;

public class MySQLDatabase3 {

    public static void main(String[] args) {

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.jdbc.Driver");

            // Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost/gjcdatabase",
                    "root",
                    "amulath"
            );

            // Create Statement
            Statement s = con.createStatement();

            // Create Table
            s.execute(
                    "create table student (" +
                    "stud_id integer, " +
                    "stud_name varchar(20), " +
                    "stud_address varchar(30))"
            );

            // Insert Records
            s.execute("insert into student values(001,'Rama','Delhi')");
            s.execute("insert into student values(002,'Robert','Canada')");
            s.execute("insert into student values(003,'Anuja','Karnal')");

            // Fetch Data
            ResultSet rs = s.executeQuery("select * from student");

            // Display Records
            if (rs != null) {

                while (rs.next()) {

                    System.out.println("---------------------------");
                    System.out.println("Id of the student: " + rs.getString(1));
                    System.out.println("Name of student: " + rs.getString(2));
                    System.out.println("Address of student: " + rs.getString(3));
                    System.out.println("---------------------------");
                }
            }

            // Close Resources
            s.close();
            con.close();

        } catch (SQLException err) {

            System.out.println("ERROR: " + err);

        } catch (Exception err) {

            System.out.println("ERROR: " + err);
        }
    }
}
