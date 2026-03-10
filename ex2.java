package app;

sealed interface payment permits CardPayment,UPI{
    void pay();
}

non-sealed class CardPayment implements payment{
    public void pay(){
        System.out.println("Only card payment");
    }
}

class Debitcard extends CardPayment{
    public void pay(){
        System.out.println("Only debit card payment");
    }
}

class Creditcard extends CardPayment{
    public void pay(){
        System.out.println("Only credit card payment"); 
    }
}

final class UPI implements payment{
    public void pay(){
        System.out.println("Payment from UPI");
    }
}

public class ex2{
    public static void main(String [] args){
       payment p = new CardPayment();
       p.pay();
       payment p1 = new Debitcard();
       p1.pay();
       payment p2 = new Creditcard();
       p2.pay();
       payment p3 = new UPI();
       p3.pay();


    }
}