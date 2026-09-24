public class prime1 {
       

	public static void main(String[] args) {
		
		/*
		 * PRIME  NUMBER AND NON-PRIME  RANGE  
		 */
		
		int sum=0;
		int counter =0;
		
		// THIS FOR LOOP FIND RANGE, COUNTER AND SUM
		
		for (int i=2;i<=110;i++) 
		{
            boolean flag= true;

            for (int j=2;j<i;j++)
            {
                if (i%j==0)
                {
                    flag = false; 
                      
                }
            }

            if (flag)
            {
            	sum=sum+i;
            	counter++;
                System.out.println(i);
            }
            
		}
		
            System.out.println("Total No :- "+counter);
            System.out.println("Total Sum :- "+sum);
		
    // NEXT FOR LOOP START(FIND THE SUM PRIME OR NOT)
           
            boolean flag2=true;
            for(int i=2;i<sum;i++)
            {
            	if(sum%i==0)
            	{
            		flag2=false;
            	}
            	
            }
            if(flag2)
            {
            	System.out.println(sum +"  :- Number Is Prime");
            }
            else
            {
            	System.out.println(sum +" :- Number Is Non-rime");
            }
            	
	}
}


        

