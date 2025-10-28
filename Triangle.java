public class Triangle {
    public static void main(String[] args) {
        int n = 5;

    for(int i=1;i<=n;i++){
        for (int k=1;k<=n-i;k++){
            System.out.print(" ");
        }
        for (int j = 1 ; j<=i;j++){
            System.out.print("+");
        }
        for (int x = 1 ; x<=i;x++){
            System.out.print("+");
        }System.out.println();}

        for(int i=n;i>=1;i--){

        for (int k = 1 ;k<=n-i;k++){
            System.out.print(" ");
        }
        for(int j = 1 ;j<=i;j++){
            System.out.print("+");
        }
         for (int a =1 ; a<=i;a++){
            System.out.print("+");
        }
         System.out.println();}  
    }    
}