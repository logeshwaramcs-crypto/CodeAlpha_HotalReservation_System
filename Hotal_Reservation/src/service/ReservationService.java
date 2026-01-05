package service;

class ReservationService{
    public static void bookRoom(String name ,int roomid ,String checkin,String checkout){
        Connection con = null;
        try{
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            PrepareStatement ps = con.PrepareStatement("INSERT INTO reservatons(cusotmer_name,room_id,check_in,check_out,payment_status) VALUES (?,?,?,?,?)Statement.RETURN_GENERATED_KEYS");
            ps.setString(1,name);
            ps.setInt(2,roomid);
            ps.setStrig(3,check_in);
            ps.setString(4,check_out);
            ps.setString(5,"PENDING");

            ps.executeUpdate();

            ResultSet rs = ps.GeneratedKeys();
            rs.next();
            int bookingid = rs.getInt(1);

            PrepareStatement ps2 = con.PrepareStatement("SELECT price FROM rooms WHERE room_id =? AND is_available= true");
            ps2.setInt(1,bookingid);
            ResultSet rs2 =ps2.executeQuery();
            if(!rs2.next()){
                System.out.println("Room is not Available");
                con.roolback();
            }
            double amount = rs2.getInt("price");

            boolean paid = PaymentService.processPayment(amount);
            String status = paid? "Sucess":"Faild";

            PrepareStatement ps3 =con.prepareStatement("UPDATE reservations  SET payment_status =? WHERE room_id =?");
            ps3.setString(1,status);
            ps3.setInt(2,roomid);
            ps3.executeUpdate();

            if(!paid){
                con.rollback();
                  System.out.println("Payment failed. Booking cancelled.");
	            return;
            }


        }catch (Exception e) {
	        try {
	            if (con != null) con.rollback();
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	        e.printStackTrace();

	    } finally {
	        try {
	            if (con != null) con.setAutoCommit(true);
	            if (con != null) con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
    }

    public static void  viewBookings(String customername){
        
        try{
            Connection con = DBConnection.getConnection();

            PrepareStatement ps = con.prepareStatement("SELECT * FROM reservatons where customer_name=?");
            ps.setString(1,customername);
              ResultSet rs= ps.executeQuery();
               boolean found = false;
               while(rs.next()){
                found=true;

                System.out.println(
                    "Booking Id :"+rs.getInt("room_id")+
                    "Customer Name "+rs.getString("customer_name")+
                    "| check- in :"+rs.getDate("check-in")+
                    "| check- out :"+rs.getDate("check-out")+
                    "| Payment :" +rs.getString("payment_status")


                );
               }
               if(!found){
                System.out.println("Customer details not available");
               }
               con.close()
               



        }catch(Execption e){
           e.printStackTrace();
        }
    }

    public static void cancelBooking(int bookingid){
        try{
            Connection con = DBConnection.getConnection();

            prepareStatement ps1 = con.prepareStatement("SELECT * FROM reservations WHERE booking_id =?");
           ResultSet rs = ps1.setInt(1,roomid);

           if(!rs.next()){
            System.out.println("invalid Room Id");

           }
           int roomId = getInt("bookigid");
           prepareStatement ps2 = con.prepareStatement("DELETE FROM reservations WHERE room_id = ?");
           ps2.setInt(1,roomId);
           ps2.executeUpdate();

           prepareStatement ps3 = con.prepareStatement("UPDATE rooms SET is_available =true WHERE room_id =?");
           ps3.setInt(1,roomId);
           ps3.executeUpdate();

           System.out.println("Book Cancel successfull");

           con.close();

         }catch(Exception e){
              e.printStackTrace();

        }
    }
    public static void showBookingSummary(int bookingid){

        try{
            Connection con = DBConnection.getConnection();

            Strint query ="
            SELECT r.booking_id,r.customer_name,r.room_id,r.check_in,r.check_out,r.payment_status+rm.price
            FROM reservations r JOIN rooms rm  ON  rm.booking_id =r.booking_id WHERE booking_id =?
            
            ";
            prepareStatement ps = con.prepareStatement(query);
            ps.setInt(1,bookingid);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                System.out.println("\n BOOKING SUMMARY");
                System.out.println("_________________________");
                System.out.println("BookingID :"+rs.getInt("booking_id"));
                System.out.println("Customer Name :"+rs.getString("customer_name"));
                System.out.println("Room ID :"+rs.getInt("room_id"));
                System.out.println("Check In :"+rs.getDate("check_in"));
                System.out.println("Check Out"+rs.getDate("check_out"));
                System.out.println("Payment :"+rs.getString("payment_status"));
                System.out.println("Price :"+rs.getString("price"));
                System.out.println("_____________________________________________");

            }else{
                System.out.println("Booking is not found ");
            }
            con.close();

        

        }catch(Exception e){
              e.printStackTrace();

        }
    }


}