package app;

import java.util.Scanner;
abstract class shape{
    abstract void draw();
}

class circle extends shape{
    @Override
    public void draw(){
        System.out.println("Circle");
    }
}
class Triangle extends shape{
    @Override
    public void draw(){
        System.out.println("Triangle");
    }
}
class Square extends shape{
    @Override
    public void draw(){
        System.out.println("Square");
    }
}
class Pentagon extends shape{
    @Override
    public void draw(){
        System.out.println("Pentagon");

    }
}

class msg{
    public static shape tell(int corners){
        switch(corners){
            case 0: return new circle();
            case 3: return new Triangle();
            case 4: return new Square();
            case 5: return new Pentagon();
            default: return null;

        }
    }
}
public class factory{
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter No of Corners");
        int corners = sc.nextInt();
        shape s = msg.tell(corners);
        s.draw();
    }
}