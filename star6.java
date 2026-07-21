public class star6 {

    public static void main(sss[] args) {
        int i,k,j;
        
        for(i = 1; i<= 4; i++) {
        

         for( j=3;j>=i;j--) {
            System.out.print(" ");
         }
         for(k=1;k<=i;k++)
         {
            System.out.print("*");
         }

         System.out.println(" ");
      }

      for( i=1;i<=4;i++)
      {

        for(j=1;j<=i;j++)
        {
            System.out.print("");
        }
        for( k=4;k>=i;k--)
        {
            System.out.print("*");
        }
        System.out.println("");
      }
       
    }
    
}
