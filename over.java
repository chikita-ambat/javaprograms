public class over {
        public static void main(String[] args) {

                son s=new son();
                s.farming();
                
        }
        
}

class father{

        public void farming(){

                System.out.println("use traditional livestock...");
        }

        public void irrigation(){

                System.out.println("traditional approach...");
        }
}
class son extends father{

        public void farming(){

                System.out.println("mechanisation:: tractors...");
        }
}
