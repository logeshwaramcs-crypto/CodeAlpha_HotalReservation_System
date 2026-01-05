package service;
import java.util.Random;

class PaymentService{

    public static boolean processPayment(double amount){
        System.out.println("Process payment amount :"+amount);
        Random rand = new Random();
        boolean success =rand.nextBoolean();

        if(success){
            System.out.println("Payment is successfull")
        }else{
            System.out.println("Payment is Faild!");
        }
        
        return success;
    }

}