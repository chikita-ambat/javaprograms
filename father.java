public class father {
        public static void main(String[]args){

                father1 fat=new grandfather();
                fat.farming();


        }
        
}

class father1{

        public void farming(){

                System.out.println("first method...");
        }
        public void son(){

                System.out.println("second method...");
        }

        
}
class grandfather extends father1{

        public void farming(){
                System.out.println("child class");
        }
}


// in overriding grandfather gf=new grandfather();
//in dmd father fat=new grandfather