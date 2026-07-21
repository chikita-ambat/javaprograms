public class star2 {

    public static void main(String[] args) {
        
        int i,j;

        //****       i  j
                  // 1   4
                   //2   3
                   //3   2
                   //4   1
                   // 
                   
        //*** 
        //** 
        //* 

        for(i=1;i<=4;i++)  // i=1 1<=4 true j=4 4>=1 true print * j-- 3>=1 print * j-- 2>=1 true print * 1>=1 true print *
        {                 //  i=2 2<=4 true j=4 4>=2 true print * j-- 3>=2 2>=2
            for(j=4;j>=i;j--)
                {
                    System.out.print("*");
                }
            System.out.println(" ");
        }
    }
    
}
