public class forthover {

        public static void main(String[] args) {

                Pen p=new Ballpen();

                p.name();
                
        }
        
}

class Pen{

        public void name(){

                System.out.println("Pen name is.....");
        }

        public void colour(){

                System.out.println("pen colour is...");
        }
}

class Ballpen extends Pen{

        public void name(){

                System.out.println("name is gel...");
        }
}
