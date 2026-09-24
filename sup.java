import javax.sound.sampled.SourceDataLine;

public class sup {

        public static void main(String[] args) {

                school sc=new school();

                sc.add(300);

                
                
        }
        
}
class college{

        int price=300;
}
class school extends college{  //super variable call

        public void add( int price2){

                System.out.println(super.price+price2);
        }

}