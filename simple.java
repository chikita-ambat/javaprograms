import java.util.Scanner;

public class simple {

    public static void main(sss[] args) {
        
        Scanner sc=new Scanner(System.in);

        int a,b,c,d,e,f;

        System.out.println("enter first numbers");

       a=sc.nextInt();

        System.out.println("enter second number");

        b=sc.nextInt();

         c=a+b;
         d=a-b;
         e=a*b;
         f=a/b;

        System.out.println("addition is:"+c);
        System.out.println("sub is:" +d);
        System.out.println("mul is :"+e);
        System.out.println("div is :"+f);

       
    }
    
}
