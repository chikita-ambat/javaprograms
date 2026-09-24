public class cco {
        public static void main(String[] args) {
                
                student stud=new student("chikita");
                System.out.println(stud.name.toUpperCase());

        }
        
}

class student{
        String name;

        public student(){

                System.out.println("object creat");

        }
          //CI=> Constructor Injection   
        public student(String i){
                this.name=i;

        }
}
