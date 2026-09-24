public class sco {

        public static void main(String[] args) {

                student stud=new student();

                stud.setmob("9021242034");

                System.out.println(stud.mob);
                
        }
        
}

class student{

        String name;
        String mob;

        public student(){

                


        }
        public void setmob(String b){
                if(b.length()==10){

                        this.mob=b;

                }else{
                        System.out.println("invalid number");
                }


                
        }
        public String getmob(){

               return this.mob;
        }

        
}
