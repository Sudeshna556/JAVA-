import java.sql.*;
import java.util.Scanner;

public class BLOB {
    public static final String URL = "jdbc:mysql://localhost:3306/student_management_system";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "sd@07121997";

    //insert profile pic
    public static final String UPDATE_PROFILE_PIC = "UPDATE student SET profile_pic = ? WHERE id = ? ";


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);

            PreparedStatement psmt = con.prepareStatement(UPDATE_PROFILE_PIC);






            // to set the values use setters
            psmt.setInt(2,1);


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
