public class lo {
    public static void main(String[] args) {
        
        int[] arr={5,7,8,90,14,65};

        int highest=0;

       
            
        for(int i=0;i<arr.length;i++){

            if(arr[i]>highest){
                highest=arr[i];
            }
        }
        System.out.println(highest);

        
    }
    
}
