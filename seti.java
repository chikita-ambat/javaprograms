public class seti {
        public static void main(String[] args) {

                student sc=new student();

                sc.name="chikita";
                sc.mobile="9021242034";
                sc.address="solapur";

                System.out.println(sc.name);
                System.out.println(sc.mobile);
                System.out.println(sc.address);
                
        }
        
}

class student{

        //Intance variable

        String name;
        String mobile;
        String address;


             //constructor

        public student(){  //constructor assign class name

        }

        //SI=> Setter Injection

        public void setname(String s){

                this.name=s;
        }
        public void setmobile(String m){
                this.mobile=m;
        }
        public void setaddress(String i){

                this.address=i;
        }
}
