public class Oop{
    String color ;
    String brand;
    public void write(){
        System.out.println("The pen is "+color);
    }
        
    }

    

class Pen {
    public static void main(String[] args) {
        Oop pen1 = new Oop();
        pen1.color ="blue";
        pen1.write();
    }

    
}