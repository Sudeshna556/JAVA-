import java.sql.*;
import java.util.Scanner;


public class storedProcedure {
    public static final String URL = "jdbc:mysql://localhost:3306/student_management_system";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "sd@07121997";

    //insert profile pic
    public static final String UPDATE_PROFILE_PIC = "UPDATE student SET profile_pic = ? WHERE id = ? ";

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USERNAME,PASSWORD);
            CallableStatement stmt = con.prepareCall("{call count_emp(?,?)}");
            stmt.setString(1,"sales"); //IN - for input values
            stmt.registerOutParameter(2, Types.INTEGER); // out - for output values
            stmt.execute();
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
