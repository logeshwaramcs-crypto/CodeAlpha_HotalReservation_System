package service;
import java.sql.*;
public class HotalService{

    public static void searchRoomBycategory(String Category){

      try{
          Connection con = DBConnection.getConnection();

        String query ="SELECT * FORM rooms WHERE is_available=true AND category = ?";

        PrepareStatement ps = con.PrepareStatement(query);
        ps.setString(1,Category);

        ResultSet rs =ps.executeQuery();

        System.out.println("\n Available Rooms"+Category)
        boolean found = false;

        while(rs.next()){
         
          found=true;
          System.out.println(
            "Room" + rs.getInt(room_id)+
            "| Price  ₹:"+rs.getDouble(price);

          );
        }
        if(!found){
            System.out.println("No rooms available in this category");
        }
        ps.close();
        rs.close();
        con.close();

      }catch(Excepton e){
        System.out.println(e)
      }
        
    }

    public static void displayAvaiableRooms(){

     try{
           Connection con = DBConnection.getConnection();

        if(con==null){
            System.out.println("Connection faild");
        }
        String query = "SELECT * FROM room WHERE is_avaible=true";

        Statement st = con.createStatement(query);

        ResultSet rs =st.executeQuery();

        System.out.println("Available Rooms");
          System.out.println("---------------------");

          while(rs.next()){

            System.out.println("Room ID:"+rs.getInt("room_id"),"Category:"+rs.getString("category")+"Price: "+rs.getDouble("price"));
          }
          st.close();
          rs.close();
          con.close();

     }catch(Excepton e){
        System.out.println(e);
     }


    }

}