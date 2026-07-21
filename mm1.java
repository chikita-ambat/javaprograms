public class mm1 {
    public static void main(String[] args) {
        
        int[] arr={4,6,7,8,13,14,20};


        for(int i=4;i<20;i++)
        {
            boolean flag=false;

            for(int j=0;j<arr.length;j++)
            {
                if(arr[j]==i)
                {
                    flag=true;
                    break;
                }
            }
            if(flag==true)
            {
                
            }
            else{
                System.out.println(i);
            }
        }
    }
    
}
