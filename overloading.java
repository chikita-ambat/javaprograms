public class overloading {

        public static void main(String[] args) {

                School sc=new School();
                sc.stud("chikita");
                sc.stud(24);
                sc.stud("sona", 24);
                
        }
        
}

class School{

        public void stud(String name){

                System.out.println("Name is:"+name);
        }

        public void stud(int age){
                System.out.println("Age is:"+age);
        }

        public void stud(String name,int age){
                System.out.println("Name is:"+ name + "  Age is: "+ age);
        }
}
