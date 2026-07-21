public class cal {

        public static void main(String[] args) {

                calulator first=new calulator();

                int sum=first.add(20, 40,20);

                calulator second=new calulator();

                int sum1=second.sub(50, 40);

                calulator third=new calulator();

               int sum2= third.mul(5,9);

               calulator forth=new calulator();

               int sum3=forth.div(9,3);



                System.out.println("Add is:"+sum);
                System.out.println("Sub is:"+sum1);
                System.out.println("Mul is:"+sum2);
                System.out.println("Div is:"+sum3);
                
        }
        
}

class calulator{

        public int add(int i,int j,int k){

                return i+j+k;

                
        }
        public int sub(int i,int j){

                        return i-j;
                }

                public int mul(int i,int j){

                        return i*j;
                }

                public int div(int i,int j){
                        return i/j;
                }
}
