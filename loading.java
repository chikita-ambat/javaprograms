public class loading {

        public static void main(String[] args) {

                overloading over=new overloading();

                over.run("chikita", "abc");
                over.run(5, 9, 10);
                
        }
        
}

class overloading{

        public void run(String a,String b){

                System.out.println(a + b);
        }

        public void run(int a,int b,int c){

                System.out.println(a+b+c);
        }
}
