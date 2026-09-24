public class forth12 {

        public static void main(String[] args) {

                Aeroplane aero=new Aeroplane(4);
                
        }
        
}
class Aeroplane{

        public Aeroplane(){

               // this(7,6,5); b

                //this(100);//d



 System.out.println("A");
        }
        public Aeroplane(int i){
                //this(200,300);//c

                //this();

                this(5,6);
                

                

                System.out.println("B");
        }

        public Aeroplane(int i,int j){
                //this(100,500,500);//b

                //this();d
                //this(8);

                this(9,8,7);
                

                System.out.println("C");
        }

        public Aeroplane(int i,int j,int k){  //a

                //this(5);c
                //this(5,7);
                this();
                

                System.out.println("D");
        }
}
