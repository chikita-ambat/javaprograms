public class con11 {

        public static void main(String[] args) {

                school sc=new school("shashi","solapur",101);

                System.out.println(sc.name);
                System.out.println(sc.address);
                System.out.println(sc.rollno);
                
        }
        
}
class school{

        String name;
        String address;
        int rollno;

        public school(String n,String i,int j){

                this.name=n;
                this.address=i;
                this.rollno=j;

        }
}

