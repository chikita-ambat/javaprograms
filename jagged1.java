import java.util.Scanner;

public class jagged1 {


    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);

        System.out.println("enter rows");
        int rows=sc.nextInt();

        int[][] arr=new int[rows][];

        for(int i=0;i<rows;i++)
        {
            System.out.println("plese enter te column for row:"+i);
            int columns=sc.nextInt();
            arr[i]=new int[columns];

    }
    for(int i=0;i<arr.length;i++)
    {
        for(int j=0;j<arr[i].length;j++)
        {
            System.out.println("row:"+ i+"column:"+j);
            arr[i][j]=sc.nextInt();
        }
    }

    //int sum=0;

    for(int i=0;i<arr.length;i++)
    {
        for(int j=0;j<arr[i].length;j++)
        {
            System.out.print(arr[i][j]+" ");


            
        }
        System.out.println();
    }
    
    

    
    
    }
}
