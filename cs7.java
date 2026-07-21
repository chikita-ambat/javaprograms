public class cs7 {
    public static void main(String[] args) {

        int[][] arr=new int[3][3];

        for(int i=0;i<3;i++){

            for(int j=0;j<3;j++){

                if(i==j){
                    arr[i][j]=1;
                }
                else{
                    arr[i][j]=0;
                }
            }
        }

        for(int i=0;i<3;i++){

            for(int j=0;j<3;j++){

                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        boolean one_check=true;
        boolean zero_check=true;

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){

                if(arr[i][j]!=1){
                    one_check=false;
                }else{
                    if(arr[i][j]!=0){
                        zero_check=false;
                    }
                }
            }
        }

        if(one_check && zero_check){

            System.out.println("identity");
        }else{
            System.out.println("non identity");
        }
        

    }
    
}
