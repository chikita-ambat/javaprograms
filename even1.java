import java.util.Scanner;

public class even1 {

    public static void main(sss[] args) {
        int num;

        
        
        Scanner sc=new Scanner(System.in);
        

        System.out.println("enter number");
        num=sc.nextInt();

        if(num%2==0)
        {
            System.out.println("number is even");
        }
        else{
            System.out.println("number is odd");
        }
    }
    
}
