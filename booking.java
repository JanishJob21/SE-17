package app;


import java.util.Scanner;

record ticketdata(String passname,String destination){}

abstract sealed class permission permits bus,train,flight{
    abstract void book();
}

final class bus extends permission{

    private ticketdata t;
    bus(ticketdata t){
        this.t = t;
    }
    public void book(){
        System.out.println("Name : " + t.passname());
        System.out.println("Destination : " + t.destination());
        System.out.println("Bus ticket booked");
    }
}

final class train extends permission{
    private ticketdata t1;
    train(ticketdata t1){
        this.t1 = t1;
    }
    public void book(){
        System.out.println("Name : " + t1.passname());
        System.out.println("Destination : " + t1.destination());
        System.out.println("Train ticket booked");
    }
}

final class flight extends permission{
    private ticketdata t2;
    flight(ticketdata t2){
        this.t2 = t2;
    }
    public void book(){
        System.out.println("Name : " + t2.passname());
        System.out.println("Destination : " + t2.destination());
        System.out.println("Flight ticket booked");
    }
}
class ticketfactory{
    public static permission booking(ticketdata t,String type){
        if(type.equalsIgnoreCase("bus")){
            return new bus(t);
        }
        else if(type.equalsIgnoreCase("train")){
            return new train(t);
        }
        else if(type.equalsIgnoreCase("flight")){
            return new flight(t);
        }
        else{
            throw new IllegalArgumentException("Invalid");
        }
    }
}
public class booking{
    public static void main(String []args){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();
        System.out.println("Enter your destination");
        String destination = sc.nextLine();
        System.out.println("Enter your type");
        String type = sc.nextLine();
        ticketdata t = new ticketdata(name,destination);
        permission p = ticketfactory.booking(t,type);
        p.book();

    }
}
