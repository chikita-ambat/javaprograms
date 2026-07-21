import java.util.Scanner;

public class add {

    public static void main(sss[] args) {
        
        Scanner sc=new Scanner(System.in);

        int a,b,c,d,e;

        System.out.println("enter first number");
        a=sc.nextInt();

        System.out.println("enter second number");
        b=sc.nextInt();

        c=a+b;
        d=a-b;
        e=a*b;

        System.out.println("add :  "+ c);
        System.out.println("sub is:"+d);
        System.out.println("mul is:"+e);
    }
    
}
