import java.util.*;

public class Loop {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);
        System.out.println("Enter the numbers ");
        int x = sr.nextInt();
        int y = sr.nextInt();
        int z = sr.nextInt();

        if (x>=y && x>=z ){
            System.out.println(x + " is greatest number ");
        }
        else if (y>=x && y>=z ){
            System.out.println(y + " is the Greatest Number ");
        }
        else if (y==x || y == z ){
            System.out.println("Error : Enter diffrent numbers ");
        }
        
        else{
            System.out.println(z +" is Greatest number ");
        }
    }
}