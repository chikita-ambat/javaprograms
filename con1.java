public class con1 {

        public static void main(String[] args) {

                aeroplane a1=new aeroplane(178,"bbb");//constructor calling
                System.out.println(a1.strenth);
                System.out.println(a1.name);
                
        }
        
}

class aeroplane{

        int strenth;
        String name;

        public aeroplane(int s, String n){

                this.strenth=s;
                this.name=n;
        }

        
}
