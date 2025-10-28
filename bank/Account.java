package bank;

class details{
    public String Name ;
    int Age ;
    private String Password;

    public String getPass(){
        return this.Password;
    }
    public void setPass(String Pass){
        this.Password=Pass;
    }
    public void print(){
        System.out.println(Name);
    }

}


public class Account {
    public static void main(String[] args) {
        details d1 =new details();
        d1.setPass("Abcd");
        d1.Name="yz";
        d1.print();
        System.out.println( d1.getPass()); 
    }
    
    
}
