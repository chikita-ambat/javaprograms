public class ridding {

        public static void main(String[]args){

                overloading over=new overloading();

                int sum=over.add(6, 9);

                System.out.println("Add is:"+sum);

               

                overloading over1=new overloading();
               int sum1= over1.add(6, 3, 3);

                System.out.println("Add is:"+sum1);

               


        }   
        
}

class overloading{  //same method name different signature  

         
        static int add(int a,int b){

                return a+b;

                

        }

        

        static int add(int a, int b, int c){
                return a+b+c;
        }
}
