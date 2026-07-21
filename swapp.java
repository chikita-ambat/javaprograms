import java.util.Scanner;

public class swapp {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("enter A value");
        
       int  a=sc.nextInt();

       System.out.println("enter b value");
       int b=sc.nextInt();
        
       
        int temp;

        temp=a;
        a=b;
        b=temp;

        System.out.println("a="+a+"b="+b);
    }
    
}
