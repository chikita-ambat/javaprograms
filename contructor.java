public class contructor {
        public static void main(String[] args) {

                third th=new third();
                
        }
        
}

class third{

        public third(){

                this(100);

                System.out.println("A");


        }
        public third(int i){

                this(200,300);

                System.out.println("B");
        }

        public third(int i,int j){

                System.out.println("C");
        }

        
}
