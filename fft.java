public class fft {
    public static void main(String args[])
    {

    

    int counter=0;
    int sum=0;
    for(int i=2;i<=10;i++)
    {
        boolean flag=true;
        for(int j=1;j<i;j++)
        {
            if(i%j==0)
                flag=false;
                break;
        }
        if(flag==true)
        {
            counter++;
            sum=sum+i;
            System.out.println("prime " +i);
        }
         else
      {
            System.out.println("composite" +i);
           System.out.println("sum is:"+sum);
    }

}

    }
}


     
    
        
    
    

