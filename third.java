public class third {

    //1 0 0
    //0 1 0
    //0 0 1     all 1 is digonal and   all 0 is non digonal  identity matrix

    public static void main(String[] args) {
        
        int[][] arr=new int[3][3];

        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++){

                if(i==j)
                {
                    arr[i][j]=1;
                }
                else{
                    arr[i][j]=0;

                }
            }
        }

                for(int i=0;i<3;i++)
                {
                    for(int j=0;j<3;j++)
                    {
                        System.out.print(arr[i][j] +" ");
                    }
                 System.out.println();
                      }      
                    }

    }
    

