public class over1 {

        public static void main(String[] args) {

                school co=new school();
               co.teaching();
               
        }
        
}

class school{

        public void teaching(){

                System.out.println("teacher has teaching...");
        }

        public void study(){

                System.out.println("student has studying...");
        }
}

class college extends school{

        

        public void teaching(){

                
                System.out.println("teacher has studying...");
        }
}
