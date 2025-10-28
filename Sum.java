import java.util.*;
public class Sum {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int n = sc.nextInt();

        int prd = 1;
        for (int i = 1 ; i<=10 ; i++){
            
            prd=i*n;
            System.out.println(prd );

        }
        

    }
    
}
