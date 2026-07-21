public class star3 {

    
    public static void main(String[] args) {
        int i,j;
        

        for(i=1;i<=4;i++)         //i=1 1<=4 true j=1 1<=1 true print * same again i=2 2<=4 true j=1 1<=2 true print * 2<=2 true print * same all condions
        {
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println(" ");
        }

        for(i=1;i<=3;i++)  // i=1 1<=4 true j=4 4>=1 true print * j-- 3>=1 print * j-- 2>=1 true print * 1>=1 true print *
        {                 //  i=2 2<=4 true j=4 4>=2 true print * j-- 3>=2 2>=2
            for(j=3;j>=i;j--)
                {
                    System.out.print("*");
                }
            System.out.println(" ");
        }
    }
    
}
