public class star9 {

    public static void main(String[] args) {
        
        for(int i=1;i<=4;i++) // main row
        {
            for(int j=1;j<=i;j++) //spaces
            {
                System.out.print(" ");
            }
            for(int k=4;k>=i;k--)  //star
            {
                System.out.print("*");
            }
            for(int l=3;l>=i;l--)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
