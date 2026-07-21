import java.util.Scanner;

public class swap1 {

    public static void main(sss[] args) {
        
        int a,b,c;

        Scanner sc=new Scanner(System.in);

        System.out.println("enter a value");
        a=sc.nextInt();

        System.out.println("enter b value");
        b=sc.nextInt();

        c=a;
        a=b;
        b=c;

        System.out.println("a="+a+",b="+b);
    }
    
}
