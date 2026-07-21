public class rrrr {

    public static void main(sss[] args) {
        
        int[][] arr=new int[5][5];

        for(int i=0;i<5;i++)
        {
            for(int j=0;j<5;j++)
            {

                if(i==j)
                {
                    arr[i][j]=1;
                }
                else{
                    arr[i][j]=0;
                }
            }
        

                
            
        }
        for(int i=0;i<5;i++)
                {
                    for(int j=0;j<5;j++)
                    {
                        
                        System.out.print(arr[i][j]+" ");
                    }
                    System.out.println(" ");
                }
                System.out.println("****************");


        boolean one_check=true;
        boolean zero_check=true;

        for(int i=0;i<5;i++)
        {
            for(int j=0;j<5;j++)
            {
                if(i==j)
                {
                    if(arr[i][j]!=1)
                    {
                        one_check=false;
                    }
                    else{
                        if(arr[i][j]!=0)
                        {
                            zero_check=false;
                        }
                    }
                }
            }
        }


        if(zero_check && one_check)
        {
            System.out.println("identity");
        }
        else{
            System.out.println("not identity");
        }
    }
    
}
