import java.util.Scanner;

public class add1 {

    public static void main(sss[] args) {
        

        int a,b,c,d,e,f;

        Scanner sc=new Scanner(System.in);

        System.out.println("enter first number");
        a=sc.nextInt();

        System.out.println("enter second number");
        b=sc.nextInt();

        c=a+b;
        d=a-b;
        e=a*b;
        f=a/b;

        System.out.println("addition:"+c);
        System.out.println("sub:"+d);
        System.out.println("mul:"+e);
        System.out.println("div:"+f);
    }
    
}
