public class missing {

    public static void main(String[] args) {
        
        int[] arr={3,5,7,8,15};// direct intialization

        for(int i=3;i<15;i++)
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
