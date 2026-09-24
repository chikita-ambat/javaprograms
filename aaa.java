public class aaa {

        public static void main(String[] args) {

                Truck t=new Bharatbenz();
               t.start("chikita");
               
                
        }
        
}

abstract class Truck{

         abstract public void start(String i);


        
}

class Bharatbenz extends Truck{

         public void start(String i){

                System.out.println("dhyfgehbn");
                System.out.println(i);
                System.out.println(i.toUpperCase());
        }

        


}
