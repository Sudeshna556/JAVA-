import java.sql.*;
import java.sql.Connection;
import java.util.Scanner;
import java.sql.Timestamp;

public class Student {

    public static final String URL = "jdbc:mysql://localhost:3306/student_management_system";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "sd@07121997";
    public static final String INSERT_DATA = "INSERT INTO student (id,name,email, department,address,dob,profile_photo) VALUES (?,?,?,?,?,?,?)";


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);

            PreparedStatement psmt = con.prepareStatement(INSERT_DATA);

            System.out.println("Enter your ID: ");
            int id = scan.nextInt();

            System.out.println("Enter your Name: ");
            String name = scan.next();

            System.out.println("Enter your Email: ");
            String email = scan.next();

            System.out.println("Enter your Department: ");
            String department = scan.next();

            System.out.println("Enter your Address: ");
            String address = scan.next();


            // to set the values use setters
            psmt.setInt(1,id);
            psmt.setString(2,name);
            psmt.setString(3,email);
            psmt.setString(4,department);
            psmt.setString(5,address);
            psmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));


            // execute the process
            int i = psmt.executeUpdate();
            System.out.println(i + " row effected");

        }catch(ClassNotFoundException e){
            System.out.println("Something went wrong..");
            e.printStackTrace();

        }catch(SQLException e){
            e.printStackTrace();
            System.out.println("connection not found!!");
        }
    }
}
