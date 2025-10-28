import bank.*;
import java.util.Scanner;

public class Start {
    String Name;
    int Age;
    String Color;
    int Salary;

    public void Print() {
        System.out.println("Name is " + this.Name+" and " + this.Age+" years old");
    }
    public void Printteacher(){
        System.out.println("Teacher "+this.Name+" earns "+ this.Salary);

    }
    public void PrintInfo(String Name){
        System.out.println(this.Name);
    }
    public void PrintInfo(int Age){
        System.out.println(this.Age);
    }
    
}
class Input{
    String Word;

}

class Student {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = s.nextLine();
        int age = s.nextInt();
        Start S1 = new Start();
        S1.Name = "abd ";
        S1.Age=10;
        System.out.println("Name: " + name+ age);
        // bank.Account A1 = new Account();
        // A1.Name="eed";
        // A1.print();
        // S1.PrintInfo(S1.Name);
    }
}
// class Teacher {
//     public static void main(String[] args) {
//         Start T1 = new Start();
//         T1.Name="xyz";
//         T1.Salary=1000;
//         T1.Printteacher();

//     }
// }
