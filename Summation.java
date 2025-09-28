
package summation;
import java.util.Scanner;
public class Summation {
    private int a,b;
    public Summation(){
        a=0;
        b=0;
    }
    public int sum(){
        return a+b;
    }
    public void set_A(int a){
        this.a=a;
    }
     public void set_B(int b){
        this.b=b;
    }
     public static void main(String[] args) {
         Summation obj=new Summation();
         System.out.println("withoud give input: " +obj.sum());
         obj.set_A(10);
         obj.set_B(20);
         System.out.println("Summation is: " +obj.sum());
        
    }
    
}
