public class f {

    public static void main(String[] args) {
        
        int [][]arr= new int[2][4];

        arr[0][0]=20;
        arr[0][1]=30;
        arr[0][2]=40;
        arr[0][3]=50;

        arr[1][0]=60;
        arr[1][1]=70;
        arr[1][2]=80;
        arr[1][3]=90;


        for(int i=0;i<2;i++)
        {

            for(int j=0;j<4;j++)
            {
                 System.out.print(arr[i][j]+" ");
            }
            System.out.println(" ");
        }

    }
    
}
