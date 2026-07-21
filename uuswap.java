import java.util.Scanner;

public class uuswap {

    public static void main(sss[] args) {
        
        Scanner sc=new Scanner(System.in);

        int a,b,temp;

        System.out.println("enter a value");

        a=sc.nextInt();

        System.out.println("enter b value");
        b=sc.nextInt();


        temp=a;
        a=b;
        b=temp;

        System.out.println("a="+a+",b="+b);  




    }
    
}
