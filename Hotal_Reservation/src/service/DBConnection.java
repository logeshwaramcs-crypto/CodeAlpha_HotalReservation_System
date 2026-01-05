import java.sql.*;

class DBConnection{

    private static final String User ="root";
    private static final String password ="logesh200";
    private static final String url ="jdbc:mysql://localhost:3306/hotal_db";

    public static Connection getConnection(){
      try{
          return DriverManager.getConnection(url,user,password);
      }catch(Excepton e){
        System.out.println("Connection faild");
        return null;
      }
    }
}