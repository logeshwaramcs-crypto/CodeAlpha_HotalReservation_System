import java.util.Scanner;
import service.ReservationService;
import service.HotalService;
class mainapp{
    public static void main(String args []){
          Scanner sc = new Scanner(System.in);

        System.out.println("1. View Available Rooms");
        System.out.println("2. Search Room by Category");
        System.out.println("3. View My Bookings");
        System.out.println("4. Cancel Booking");
        System.out.println("5. View Booking Summary");
        System.out.print("Choose option: ");

        int choice = sc.nextInt();
        sc.nextLine(); 

        switch(Choice){
            case 1 :
                HotalService.displayAvaiableRooms();
                break;
            case 2:
                System.out.print("Enter room category (Standard/Deluxe/Suite): ");
                String category = sc.nextLine();
                HotalService.searchRoomByCategory(category);
                break;

              
            case 3:
                  System.out.println("Enter the customer name:")
                String name = sc.nextLine();
                ReservationService. viewBookings(name);

                break;
              
            case 4:
                  System.out.println("Enter the booking ID :");
                int id = sc.nextInt();
                ReservationService.cancelBooking(id);
                break;
              
            case 5:
                  System.out.println("Enter the Bookig Id :");
                int id = sc.nextInt();
                ReservationService.showBookingSummary(id);
              
                break;                
        }

    }
}