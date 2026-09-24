import javax.sound.sampled.SourceDataLine;

public class join {

        public static void main(String[] args) {

                String[]arr=new String[3];
                
                 arr[0]="HIII";
                 arr[1]="GOOD";
                 arr[2]="EVENING";

                String s2= String.join("-",arr[0],arr[1],arr[2]);

                 System.out.println(s2);

        }
        
        
}
