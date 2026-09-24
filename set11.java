public class set11 {
        public static void main(String[] args) {

                student stud=new student();

                stud.setname("john");

                System.out.println(stud.name);
                
        }
        
}
class student{

        String name;
        String address;
        int rollno;

        public student(){

        }

        public void setname(String i){

                this.name=i;

        }
}
