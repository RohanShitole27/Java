import java.util.* ;
public class Strings {
    public static void main(String[] args) {
        String str1;
        Scanner sc = new Scanner(System.in);

        str1= sc.nextLine();
        char n = sc.n;
        int count =0;
        for(int i =0; i<str1.length();i++){
            do{
                count++;
            }while(str1.charAt(i)==n);
        }






    //     int count=0;
    //     int sum=0;
    //     String str2 = sc.nextLine();
    //     for (int i=0;i<str1.length();i++){
    //         for (int j = 0 ; j<str2.length();j++){
    //             if (str1.charAt(i)==str2.charAt(j)){
                    
    //                 sum=sum+1;
    //                 count=sum;
    //             }           
    //     } 
    // }System.out.println(count);
    }

    


    // public static void main(String[] args) {
    //     String str1 ;
    //     String str2 ;
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("String 1 : ");
    //     str1=sc.next();
    //     System.out.println(str1+" "+str1.length());
    //     System.out.println("String 2 : ");        
    //     str2=sc.next();
    //     System.out.println(str2+" "+str2.length());
    //     System.out.println(str1+" "+str2);
    }    
