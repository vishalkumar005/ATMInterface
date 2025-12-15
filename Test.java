package AtmInterface;

import javax.sql.ConnectionPoolDataSource;
import java.net.ConnectException;
import java.sql.*;

class ConnectDB{
    private static String user = "root";
    static String password = "kamalesh@2005";
    static String url = "jdbc:mysql://localhost:3306/realestatelisting";
    static String driver = "com.mysql.cj.jdbc.Driver";
    public static  Connection connect(){
        Connection con = null;
        try{
            Class.forName(driver);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        try{
            con = DriverManager.getConnection(url, user, password);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return con;
    }
}

public class Test {
    public static void main(String[] args) {
        Connection con = ConnectDB.connect();

        PreparedStatement ps;
        ResultSet rs;

        String query = "Select * From ";
    }

}
