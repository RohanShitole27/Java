import java.util.*;
public class Array {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int m = sc.nextInt();

        int mat [][]= new int[r][m];
        int mat2[][]=new int[r][m];
        System.out.println("Enter " + (r * m) + " elements row-wise:");

        for (int i = 0 ; i<r ; i ++){
            for (int j = 0 ; j< m ; j++){
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println("2nd : ");
        for (int i = 0 ; i<r ; i ++){
            for (int j = 0 ; j< m ; j++){
                mat2[i][j] = sc.nextInt();
            }
            
        }
        System.out.println("Matrix");

        for (int i=0 ; i< r;i++){
            for (int j = 0 ; j<m;j++){
                System.out.print(mat[i][j]+mat2[i][j]+" ");
            }
            System.out.println();
        }

    }
    
}
