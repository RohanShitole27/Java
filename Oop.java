// public class Oop{
//     String color ;
//     String brand;
//     public void write(){
//         System.out.println("The pen is "+color);
//     }
        
//     }

    

// class Pen {
//     public static void main(String[] args) {
//         Oop pen1 = new Oop();
//         pen1.color ="blue";
//         pen1.write();
//     }

    
// }

import java.util.Scanner;

class Person{
    String name ;
    int Age;    
    public void Prnt(){
        System.out.println(this.name +"  "+ this.Age);
    }
}

public class Oop {
    public static void main(String[] args) {
        Person p1=new Person();
        Scanner sc = new Scanner(System.in);
        System.out.println("Details : ");
        p1.name=sc.next();
//        p1.Age=25;
        p1.Prnt();
    }
}