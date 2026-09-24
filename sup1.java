public class sup1 {

        public static void main(String[] args) {

                school sc=new school();

                sc.stop();
                
        }
        
}

class college{

        public void start(){

                System.out.println("the car is starting...........");
        }


}

class school extends college{

        public void stop(){

                super.start();   //super method call

                System.out.println("the car is stoping..........");
        }


}
