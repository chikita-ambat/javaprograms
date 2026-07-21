public class missing12 {
    public static void main(String[] args) {

        int[] arr={3,4,5,7,9,10};

        for(int i=3;i<10;i++){

            boolean flag=false;

            for(int j=0;j<arr.length;j++){

                if(arr[j]==i){

                    flag=true;
                    break;
                }
                
            }
            if(flag==true){

                }else{
                    System.out.println(i);
                }
        }
        
    
    }
}
   
