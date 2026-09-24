public class thh {
        public static void main(String[] args) {

                school sc=new school();

                sc.display();

                
        }
        
}

class school{

        String name;
        int id;


        public void display(){

              

                System.out.println("this is display method......");

        }

        public void run(String i,int j){

                this.name=i;
                this.id=j;
        }
        
}

