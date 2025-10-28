import java.util.*;

class Shape {
    public void print(){
        System.out.println("Shape");
    }
}
class Square extends Shape{
    public void Print(int s){
        System.out.println(s*s);
    }
}
class Size extends Square{
    public void Print(String s){
        System.out.println(s);
    }
}

public class Inherit {
    public static void main(String[] args) {
        Square s1= new Square();
        s1.Print(5);    
        Size x1 = new Size ();
        x1.Print("ten cm");   
    }
    
}
