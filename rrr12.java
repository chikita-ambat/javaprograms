public class rrr12 {

        public static void main(String[] args) {

                School sc=new student();
                sc.student();

                
                
        }
        
}

class School{

        
        public void student(){

                System.out.println("student is first method");
        }

        public void student1(){
                System.out.println("student1 is second method...");

        }
}

class student extends School{

        public void student(){
                System.out.println("this is child class");
        }
}
