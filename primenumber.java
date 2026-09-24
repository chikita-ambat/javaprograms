public class primenumber {
	public static void main(String[] args) {
		

		boolean flag=true;
		for(int i=2;i<=42;i++)
		{
			if(43%i==0)
			{
			flag =false;
			}
		}
		
		if(flag==true)
		{
			System.out.println("prime");
			
		}
		else
		{
			System.out.println("non prime");
		}

		 
		 
	}

}

        

