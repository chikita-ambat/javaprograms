public class sup12 {

        public static void main(String[] args) {

                father fa=new father();


                fa.display();
        }
        
}

class grandfather{

        String s;

        public grandfather(){   //default constructor


        }
        public grandfather( String s){     // parameterized constructor

                System.out.println("new String...");

        }

        public void display(){

                System.out.println("display parrent class...");
        }

       


}

class father extends grandfather{

        public father(){

                super("abc");

                System.out.println("display child class...");
        }


}
