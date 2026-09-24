public class poly {

        public static void main(String[] args) {

                student sc=new student();
                //sc.id=101;
                //sc.name="chikita";

                System.out.println(sc.name);
                System.out.println(sc.id);

                sc.teaching();
                sc.working("sona");
                
        }
        
}

class school{

        int id;
        String name="chikita ";

        
}

class student  extends school{

        public void teaching(){

                System.out.println("teacher has teaching...");
        }

        public void working(String name2){

                System.out.println("teacher has working...");

                System.out.println(super.name+name2);

        }
}
