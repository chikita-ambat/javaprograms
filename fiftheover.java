public class fiftheover {

        public static void main(String[] args) {

                Laptop lp=new Hp();
                lp.version();
                
        }
        
}

class Laptop{

        public void version(){
                System.out.println("version is....");
        }

        public void model(){
                System.out.println("model is...");
        }
}

class Hp extends Laptop{

        public void version(){
                System.out.println("version is 11");
        }
}
