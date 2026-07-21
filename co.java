public class co {
    public static void main(String[] args) {
        
        int[][] arr=new int[3][3];

        arr [0][0]=3;     //3 0 0
        arr [0][1]=0;     //0 2 0
        arr [0][2]=0;     //0 0 1

        arr [1][0]=0;
        arr [1][1]=2;
        arr [1][2]=0;

        arr [2][0]=0;
        arr [2][1]=0;
        arr [2][2]=1;


        



        boolean non_zero_check=true;
        boolean  zero_check=true;

        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                if(i==j)
                {
                    if(arr[i][j]==0)
                    {
                     non_zero_check=false;
                    }
                    else{
                        if(arr[i][j]!=0)

                            zero_check=false;
                    }
                }
            }
        }

        if(non_zero_check && zero_check)
        {
            System.out.println("diagonal");
        }
        else{
            System.out.println("non diagonal");
        }
    }
    
}
