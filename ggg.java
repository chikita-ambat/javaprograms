import java.util.Scanner;

public class ggg {
    public static void main(String[] args) {
        
        int a,b,c;

        Scanner sc=new Scanner(System.in);

        System.out.println("enter a value");
        a=sc.nextInt();

        System.out.println("enter b value");
        b=sc.nextInt();

        if(a>b){
            System.out.println("a is greater");
        }
        else{
            System.out.println("b is greater");
        }
    }
    
}
