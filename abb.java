public class abb {
        public static void main(String[] args) {

                calculator calc=new calculator();

                //int,int,

                calc.add(100,50);// fix the method call

                calc.add("chikita","abc");
                
        }
        
}
class calculator{

        //add(int ,int)

        public void add(int i, int j){

                System.out.println(i+j);
        }

        public void add(int i,int j,int k){
                System.out.println(i+j+k);
        }

        public void add(String s,String s1){

                System.out.println(s+s1);
        }
}
