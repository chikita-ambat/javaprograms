public class arrray {

public static void main(String[] args) {
    
    int [][] arr=new int[3][4];//  3 by 4 

    arr[0][0]=30;
    arr[0][1]=40;
    arr[0][2]=50;
    arr[0][3]=60;

    arr[1][0]=70;
    arr[1][1]=80;
    arr[1][2]=90;
    arr[1][3]=100;


    arr[2][0]=70;
    arr[2][1]=80;
    arr[2][2]=90;
    arr[2][3]=100;

    for(int i=0;i<3;i++)      //outer for = i row
    {
        for(int j=0;j<4;j++) //inner for = j column
        {
            System.out.print(arr[i][j]+" ");
        }
        System.out.println(" ");


        
    }

    



}
    
}
