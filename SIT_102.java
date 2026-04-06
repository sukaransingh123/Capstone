

import java.util.*;

interface UPIPayment 
{
    default void processPayment()
    {
        System.out.println("Payment done using UPI\n");
    }
}

interface CardPayment 
{
    default void processPayment()
    {
        System.out.println("Payment done using Card\n");
    }
}

class HybridPaymentSystem implements UPIPayment,CardPayment
{
    Scanner sc=new Scanner(System.in);
    public void processPayment()
    {
        System.out.println("choose payment mode : ");
        System.out.println("\nChoice 1: UPI Payment ");
        System.out.println("\nchoice 2: CARD Payment ");
        System.out.println("\nChoice : ");
        
        int ch=sc.nextInt();

        if(ch==1)
            {
                UPIPayment.super.processPayment();
            }
            else if(ch==2)
            {
                CardPayment.super.processPayment();
            }
            else 
            {
                System.err.println("invalid choice");
            }
    }

}


public class SIT_102 
{
    public static void main(String[] args) 
    {
        HybridPaymentSystem op=new HybridPaymentSystem();
        
        while (true)
        {
            op.processPayment();
        }

    }

}
