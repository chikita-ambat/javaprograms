public class main {

        public static void main(String[] args) {

                son s=new son(1,5,8);  //we assign the son value
                
        }
        
}

class Father{

        public Father(){  //super constructor call
                

                System.out.println("the first parrent constructor...");
        }

        public Father(int i){
                System.out.println("the second parrent constructor..");
        }

        public Father(int i,int j){
                System.out.println("the third parrent constuctor...");
        }
}

class son extends Father{

        public son(){

                //super(100,90);

                System.out.println("the first child constructor...");
        }

        public son(int i){
                
                System.out.println("the second child constructor...");
        }

        public son(int i,int j){

                

                System.out.println("the third child constructor...");
        }

        public son(int i,int j,int k){
                super(34,6);

                System.out.println("this is forth child constructor...");
        }


}
