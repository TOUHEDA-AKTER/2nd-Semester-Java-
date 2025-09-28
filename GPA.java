
package gpa;

import java.util.Scanner;
public class GPA {

    public static void main(String[] args) {
       Scanner input =new Scanner(System.in);
       System.out.println("Enter a:");
       int  a = input.nextInt();
       System.out.println("Enter b:");
       int  b = input.nextInt();
       System.out.println("Enter  c:");
       int  c = input.nextInt();
       double gpa;
       if( a!=0 &&  b!=0 &&  c!=0)
       {
        gpa=(a+b+c)/3.0;
       }
       else
       {
       gpa=0.0;
       }
       System.out.println("GPA is:" + gpa);
    }
}
