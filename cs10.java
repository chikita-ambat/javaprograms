import javax.sound.sampled.SourceDataLine;

public class cs10 {
        public static void main(String[] args) {

               bus b=new bus();

                //b.name="redbus";
                //b.no=2345;

                //System.out.println(b.name);
                //System.out.println(b.no);
                
                //b.start();

                
                System.out.println(bus.name);
                System.out.println(bus.no);

                b.start();
               
        }
        
}

class bus{

         static String name="chikita";
       static int no=2321;

        public void start(){

                System.out.println("bus is started");
        }
        
}
