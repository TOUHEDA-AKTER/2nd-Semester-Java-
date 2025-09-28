
package oddeven;

import java.util.Scanner;
public class OddEven {

    
    public static void main(String[] args) {
      int num;
      System.out.println("Enter an Integer number:");
      Scanner input=new Scanner(System.in);
      num=input.nextInt();
      if(num%2==0)
      {
          System.out.println(num+" is an even number:");
      }
      else
      {
          System.out.println(num+" is an odd number:");
      }
              
              
    }
    
}

