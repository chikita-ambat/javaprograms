class c1{
    public static void main(String[] args) {
        
        int counter=0;

        int[][] arr=new int[3][3];

        for(int i=0;i<3;i++)   //0<3 true 0<3  0,0=0;  1 <3
        {
            for(int j=0;j<3;j++){


                 arr[i][j]=counter;
                counter++;

            }

               
        }

        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
       
    }
}