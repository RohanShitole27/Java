import java.util.*;
class Factorial{
    public static void printfactorial(int n ){
        int Fac=1;
        for (int i = n ; i >=1;i--){
            
            Fac=Fac*i;
        }
        System.out.println("The Factorial for "+n+" is "+Fac);
        return;
    }
}

public class Function {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int n = sc.nextInt();
        
        Factorial f = new Factorial();
        f.printfactorial(n);
    }
    
}
